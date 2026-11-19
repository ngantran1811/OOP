package Module5_2.Task2;

import java.util.ArrayList;

public class ThreadSafeList {
    //arraylist for store
    private ArrayList<String> list = new ArrayList<>();

    // lock when add the item
    public synchronized void add(String item) {
        list.add(item);
    }

    // lock when checking
    public synchronized int size() {
        return list.size();
    }
    // lock when remove
    public synchronized void remove(String item) {
        list.remove(item);
    }
}