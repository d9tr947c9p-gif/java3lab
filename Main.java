import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        Bank bank = new Bank();
        for (int i = 0; i < 10; i++) {
            bank.open(1000);
        }

        bank.deposit(bank.get(0), 500);
        bank.withdraw(bank.get(1), 200);
        bank.withdraw(bank.get(2), 5000);

        int before = bank.total();
        System.out.println("Всего денег до: " + before);

        Thread[] threads = new Thread[8];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new Worker(bank, 5000));
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }

        int after = bank.total();
        System.out.println("Всего денег после: " + after);
        System.out.println(before == after ? "Сумма сохранилась" : "Сумма изменилась!");

        boolean negative = false;
        for (int i = 0; i < bank.size(); i++) {
            int b = bank.get(i).getBalance();
            System.out.println("Счет #" + i + ": " + b);
            if (b < 0) {
                negative = true;
            }
        }
        System.out.println(negative ? "Есть отрицательный баланс!" : "Отрицательных балансов нет");

        long failed = bank.getJournal().stream().filter(s -> s.startsWith("FAIL")).count();
        System.out.println("Записей в журнале: " + bank.getJournal().size());
        System.out.println("Неудачных операций: " + failed);

        Files.write(Path.of("journal.txt"), bank.getJournal());
    }
}
