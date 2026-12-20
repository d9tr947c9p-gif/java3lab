public class Account {
    private final int id;
    private int balance;

    public Account(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public synchronized int getBalance() {
        return balance;
    }

    public synchronized void deposit(int sum) {
        balance += sum;
    }

    public synchronized boolean withdraw(int sum) {
        if (balance < sum) {
            return false;
        }
        balance -= sum;
        return true;
    }
}
