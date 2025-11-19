package main.java.com.algo.general;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;

public class SleepSort {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(4, 2, 7, 1, 9));
        for (int i = 0; i < list.size(); i++) {
            Executors.newSingleThreadExecutor().execute(new MyThread(list.get(i)));
        }
    }
}

class MyThread implements Runnable {
    int value;

    public MyThread(int value) {
        this.value = value;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(500 * value);
            System.out.println(value);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
