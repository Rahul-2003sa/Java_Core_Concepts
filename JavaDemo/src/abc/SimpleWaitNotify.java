package abc;

class Cars implements Runnable {
    private boolean paused = false;   // control flag
    private boolean stopped = false;  // control flag

    @Override
    public void run() {
        for (int i = 0; i <= 25; i++) {
            synchronized (this) {
                while (paused) {   // if paused, wait
                    try {
                        wait();
                    } catch (InterruptedException e) {}
                }
                if (stopped) break; // if stopped, exit loop
            }

            try {
                if (Thread.currentThread().getName().equals("Bmw")) {
                    System.out.println(Thread.currentThread().getName() + " : " + i);
                }
                if (Thread.currentThread().getName().equals("Benz")) {
                    System.out.println("\t" + Thread.currentThread().getName() + " : " + i);
                }
                Thread.sleep(500);
            } catch (Exception e) {}
        }
    }

    // pause the thread
    public synchronized void pauseThread() {
        paused = true;
    }

    // resume the thread
    public synchronized void resumeThread() {
        paused = false;
        notify();
    }

    // stop the thread
    public synchronized void stopThread() {
        stopped = true;
        notify(); // wake up if waiting
    }
}

public class SimpleWaitNotify {
    public static void main(String[] args) {
        Cars car1 = new Cars();
        Cars car2 = new Cars();

        Thread t1 = new Thread(car1);
        Thread t2 = new Thread(car2);

        t1.setName("Bmw");
        t2.setName("Benz");

        t1.start();
        t2.start();

        for (int k = 0; k <= 25; k++) {
            try {
                System.out.println("\t\t\tK " + k);
                Thread.sleep(500);

                if (k == 10) car1.pauseThread();
                if (k == 15) car1.resumeThread();
                if (k == 17) car2.pauseThread();
                if (k == 20) System.out.println("Is Alive : " + t2.isAlive());
                if (k == 21) car2.stopThread();
                if (k == 22) System.out.println("Is Alive : " + t2.isAlive());
            } catch (Exception e) {}
        }
    }
}
