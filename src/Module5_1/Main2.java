package Module5_1;

import java.util.ArrayList; 
import java.util.Random;   

class SumHunter extends Thread {
    int[] array;   
    int lo, hi;   // start with lo, end with hi
    long sum;      // store the partial sum calculated by thread
    // constructor
    SumHunter(int[] array, int lo, int hi) {
        this.array = array; 
        this.lo = lo;       
        this.hi = hi;       
        sum = 0;            
        
    }


    public void run() {
        // loop starts from lo to hi, then add element to thread's sum
        for (int i = lo; i <= hi; i++) {
            sum += array[i];
        }
    }
    // getter
    public long getSum() {
        return sum;
    }
}

public class Main2 {

    // total number in 100000
    private static final int N = 100000;

    //method to split the summation task to smaller

    public static void execute(int[] array, int cores) {
        ArrayList<SumHunter> sumhunters = new ArrayList<>();
        
        double dy = (double) N / cores;
        
        for (int i = 0; i < cores; i++) {
            int slicestart = (int) Math.round(i * dy);
            int sliceend = N;
            
            if (i < cores - 1) {
                sliceend = (int) Math.round((i + 1) * dy);
            }

            // create SumHunter thread for this slice (sliceend - 1 because the loop uses <= hi)
            sumhunters.add(new SumHunter(array, slicestart, sliceend - 1));
        }

        // start treads
        long start = System.nanoTime();
        // loop through the list and start every thread 
        for (SumHunter sh : sumhunters) {
            sh.start();
        }

        // collect results
        long result = 0;

        for (SumHunter sh : sumhunters) {
            try {
                sh.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            result += sh.getSum();
        }
        
        long finish = System.nanoTime();
        long timeElapsed = finish - start;
        
        System.out.println("Time elapsed " + (timeElapsed / 10e6) + " ms. The result is " + result);
    }

    public static void main(String[] args) {
        int[] array = new int[N];
        Random random = new Random(); // random object to check

        for (int i = 0; i < N; i++) {
            array[i] = random.nextInt(100);
        }

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Our system has " + cores + " processor cores\n");
        
        System.out.print("1 Thread(s): "); execute(array, 1);
        System.out.print("1 Thread(s): "); execute(array, 1);
        
        System.out.print(cores + " Thread(s): "); execute(array, cores);
    }
}