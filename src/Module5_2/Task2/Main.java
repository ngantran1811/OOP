package Module5_2.Task2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ThreadSafeList list = new ThreadSafeList();

        //  2 threads with same list
        WorkerThread t1 = new WorkerThread(list, "A");
        WorkerThread t2 = new WorkerThread(list, "B");

        // run threads
        t1.start();
        t2.start();

        // wait for threads to finish
        t1.join();
        t2.join();

    
        System.out.println("Size: " + list.size());
    }
}