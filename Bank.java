import java.util.ArrayList;
import java.util.List;

public class Bank {
    private final List<Account> accounts = new ArrayList<>();
    private final List<String> journal = new ArrayList<>();

    public Account open(int balance) {
        Account a = new Account(accounts.size(), balance);
        accounts.add(a);
        log("OPEN #" + a.getId() + " " + balance);
        return a;
    }

    public Account get(int id) {
        return accounts.get(id);
    }

    public int size() {
        return accounts.size();
    }

    public boolean deposit(Account a, int sum) {
        if (sum <= 0) {
            return false;
        }
        synchronized (a) {
            a.deposit(sum);
            log("DEPOSIT #" + a.getId() + " " + sum);
        }
        return true;
    }

    public boolean withdraw(Account a, int sum) {
        if (sum <= 0) {
            return false;
        }
        synchronized (a) {
            boolean ok = a.withdraw(sum);
            log((ok ? "WITHDRAW #" : "FAIL WITHDRAW #") + a.getId() + " " + sum);
            return ok;
        }
    }

    public boolean transfer(Account from, Account to, int sum) {
        if (from == to || sum <= 0) {
            return false;
        }
        Account first = from.getId() < to.getId() ? from : to;
        Account second = first == from ? to : from;
        synchronized (first) {
            synchronized (second) {
                boolean ok = from.withdraw(sum);
                if (ok) {
                    to.deposit(sum);
                }
                log((ok ? "TRANSFER #" : "FAIL TRANSFER #") + from.getId() + " -> #" + to.getId() + " " + sum);
                return ok;
            }
        }
    }

    public int total() {
        int sum = 0;
        for (Account a : accounts) {
            sum += a.getBalance();
        }
        return sum;
    }

    public List<String> getJournal() {
        synchronized (journal) {
            return new ArrayList<>(journal);
        }
    }

    private void log(String line) {
        synchronized (journal) {
            journal.add(line);
        }
    }
}
