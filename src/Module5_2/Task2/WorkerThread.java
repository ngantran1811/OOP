package Module5_2.Task2;

public class WorkerThread extends Thread {

    private ThreadSafeList sharedList;
    private String prefix;

    public WorkerThread(ThreadSafeList sharedList, String prefix) {
        this.sharedList = sharedList;
        this.prefix = prefix;
    }

    @Override
    public void run() {
        // add random 70 items
        for (int i = 0; i < 70; i++) {
            sharedList.add(prefix + i);
        }

        // remove 30 items
        for (int i = 0; i < 30; i++) {
            sharedList.remove(prefix + i);
        }
    }
}
