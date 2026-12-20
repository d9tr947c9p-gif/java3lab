import java.util.Random;

public class Worker implements Runnable {
    private final Bank bank;
    private final int count;
    private final Random rnd = new Random();

    public Worker(Bank bank, int count) {
        this.bank = bank;
        this.count = count;
    }

    @Override
    public void run() {
        for (int i = 0; i < count; i++) {
            Account from = bank.get(rnd.nextInt(bank.size()));
            Account to = bank.get(rnd.nextInt(bank.size()));
            bank.transfer(from, to, 1 + rnd.nextInt(800));
        }
    }
}
