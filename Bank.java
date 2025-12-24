public class Bank {

    // Shared variable (same as Python class variable)
    static int balance = 0;

    // Lock for synchronization (commented, same idea as Python)
    static final Object lock = new Object();

    // Deposit method
    public void deposit() {
        // Simulates delay
         try { Thread.sleep(1000); } catch (InterruptedException e) {}
        balance += 100;
    }

    // Withdraw method
    public void withdraw() {
        balance -= 100;
    }

    // Get balance value
    public int getValue() {
        return balance;
    }

    // Method executed by each thread
    public void run() {

        // Lock block (commented, same as "with Bank.lock:" in Python)
         synchronized (lock) {

            deposit();
            System.out.println(
                "Value for Thread after deposit "
                + Thread.currentThread().getName()
                + " " + getValue()
            );

            withdraw();
            System.out.println(
                "Value for Thread after withdraw "
                + Thread.currentThread().getName()
                + " " + getValue()
            );

         }
    }
}
