class BackgroundThread extends Thread {
    @Override
    public void run() {
        System.out.println("This code is running in a thread");
    }
}

class RunnableTask implements Runnable {
    @Override
    public void run() {
        System.out.println("This runnable task is running");
    }
}

public class ThreadsDemo {
    public static void main(String[] args) {
        BackgroundThread thread1 = new BackgroundThread();
        thread1.start();

        Thread thread2 = new Thread(new RunnableTask());
        thread2.start();

        System.out.println("This code is outside the threads");
    }
}
