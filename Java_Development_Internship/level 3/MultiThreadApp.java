import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Shared bank account class
class BankAccount {

    private int balance = 1000;        // Shared resource
    private final Lock lock = new ReentrantLock();

    // Synchronized deposit
    public synchronized void deposit(int amount, String threadName) {
        System.out.println(threadName + " trying to deposit...");
        balance += amount;
        System.out.println(threadName + " deposited " + amount + " | New Balance = " + balance);
    }

    // Withdraw using lock
    public void withdraw(int amount, String threadName) {
        lock.lock(); // locking for thread-safe withdrawal
        try {
            System.out.println(threadName + " trying to withdraw...");
            if (balance >= amount) {
                balance -= amount;
                System.out.println(threadName + " withdrew " + amount + " | New Balance = " + balance);
            } else {
                System.out.println(threadName + " FAILED to withdraw | Insufficient Balance!");
            }
        } finally {
            lock.unlock(); // Always unlock
        }
    }
}

// Thread class
class TransactionThread extends Thread {

    BankAccount account;
    boolean isDeposit;

    public TransactionThread(BankAccount account, boolean isDeposit, String name) {
        super(name);
        this.account = account;
        this.isDeposit = isDeposit;
    }

    @Override
    public void run() {
        if (isDeposit) {
            account.deposit(500, getName());
        } else {
            account.withdraw(700, getName());
        }
    }
}

public class MultiThreadApp {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        // Creating multiple threads
        TransactionThread t1 = new TransactionThread(account, true, "Thread-1");   // deposit
        TransactionThread t2 = new TransactionThread(account, false, "Thread-2"); // withdraw
        TransactionThread t3 = new TransactionThread(account, false, "Thread-3"); // withdraw
        TransactionThread t4 = new TransactionThread(account, true, "Thread-4");  // deposit

        // Start threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
