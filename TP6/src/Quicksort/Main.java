package Quicksort;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        DLinkedList dll = new DLinkedList();
        for (int v : new int[]{27, 4, 15, 1, 9}) dll.add(v);
        System.out.println("avant : " + dll);
        dll.bubbleSort();
        System.out.println("après : " + dll);

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(27, 4, 15, 1, 9));
        Quicksort.quicksort(list);
        System.out.println("quicksort : " + list);

        ArrayList<Integer> randList = new ArrayList<>();
        Quicksort.randomInit(randList, 10);
        System.out.println("init : " + randList);

        ArrayList<Integer> c1 = new ArrayList<>(randList);
        long t0 = System.nanoTime();
        Quicksort.quicksortRandom(c1);
        System.out.println("random (" + ((System.nanoTime() - t0) / 1_000_000.0) + " ms) : " + c1);

        ArrayList<Integer> c2 = new ArrayList<>(randList);
        t0 = System.nanoTime();
        Quicksort.quicksortMedian3(c2);
        System.out.println("mediane 3 (" + ((System.nanoTime() - t0) / 1_000_000.0) + " ms) : " + c2);

        ArrayList<Integer> c3 = new ArrayList<>(randList);
        t0 = System.nanoTime();
        Quicksort.quicksortMedianK(c3, 5);
        System.out.println("mediane 5 (" + ((System.nanoTime() - t0) / 1_000_000.0) + " ms) : " + c3);
    }
}