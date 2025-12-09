package abc;

class Chrome extends Thread {
    private final Object lock;   // shared lock
    private boolean paused = false;

    Chrome(Object lock) {
        this.lock = lock;
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            synchronized (lock) {
                while (paused) {
                    try {
                        lock.wait(); // pause until resume() is called
                    } catch (InterruptedException e) {}
                }
            }

            // actual work
            System.out.println(" " + Thread.currentThread().getName() + " :: " + i);

            try { Thread.sleep(1000); } catch (Exception e) {}
        }
    }

    public void pauseThread() {
        synchronized (lock) {
            paused = true;
        }
    }

    public void resumeThread() {
        synchronized (lock) {
            paused = false;
            lock.notifyAll(); // wake all waiting threads
        }
    }
}

class Demo22 {
    public static void main(String args[]) {
        Object lock = new Object(); // shared lock object

        Chrome c = new Chrome(lock);

        Thread t1 = new Thread(c);
        Thread t2 = new Thread(c);

        t1.setName("Youtube");
        t2.setName("Tab2");

        t1.start();
        t2.start();

        for (int k = 0; k <= 15; k++) {
            try {
                System.out.println("K::" + k);
                Thread.sleep(1000);

                if (k == 10) {
                    c.pauseThread();   // pause both threads
                }
                if (k == 10) {
                    c.resumeThread();  // resume both threads
                }
            } catch (Exception e) {}
        }
    }
}
