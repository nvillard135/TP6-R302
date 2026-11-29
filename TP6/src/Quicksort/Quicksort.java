package Quicksort;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Quicksort<K> {
    private static final Random RAND = new Random();

    static class Queue<K> {
        private final LinkedList<K> q = new LinkedList<>();

        void enqueue(K e) {q.addLast(e);}

        K dequeue() {return q.removeFirst();}

        K first() {return q.peekFirst();}

        boolean isEmpty() {return q.isEmpty(); }

        int size() {return q.size();}
    }

    public static <K> void QSort(Queue<K> S, Comparator<K> comp) {
        int n = S.size();
        if (n < 2) return;

        // divide
        K pivot = S.first();
        Queue<K> L = new Queue<>();
        Queue<K> E = new Queue<>();
        Queue<K> G = new Queue<>();

        while (!S.isEmpty()) {
            K element = S.dequeue();
            int c = comp.compare(element, pivot);
            if (c < 0) {
                L.enqueue(element);
            } else if (c == 0) {
                E.enqueue(element);
            } else {
                G.enqueue(element);
            }
        }

        QSort(L, comp);
        QSort(G, comp);

        // concat
        while (!L.isEmpty()) S.enqueue(L.dequeue());
        while (!E.isEmpty()) S.enqueue(E.dequeue());
        while (!G.isEmpty()) S.enqueue(G.dequeue());
    }

    public static void randomInit(ArrayList<Integer> input, int size) {
        input.clear();
        for (int i = 0; i < size; i++) {
            input.add(RAND.nextInt(size * 10));
        }
    }

    public static void quicksort(ArrayList<Integer> list) {
        Queue<Integer> s = toQueue(list);
        QSort(s, Integer::compareTo);
        copyBack(s, list);
    }

    public static void quicksortRandom(ArrayList<Integer> list) {
        Queue<Integer> s = toQueue(list);
        qSortRandom(s, Integer::compareTo);
        copyBack(s, list);
    }

    private static <K> void qSortRandom(Queue<K> S, Comparator<K> comp) {
        int n = S.size();
        if (n < 2) return;

        int pos = RAND.nextInt(n);
        K pivot = null;
        Queue<K> temp = new Queue<>();
        for (int i = 0; i < n; i++) {
            K val = S.dequeue();
            if (i == pos) pivot = val;
            temp.enqueue(val);
        }
        while (!temp.isEmpty()) S.enqueue(temp.dequeue());

        Queue<K> L = new Queue<>();
        Queue<K> E = new Queue<>();
        Queue<K> G = new Queue<>();

        while (!S.isEmpty()) {
            K element = S.dequeue();
            int c = comp.compare(element, pivot);
            if (c < 0) L.enqueue(element);
            else if (c == 0) E.enqueue(element);
            else G.enqueue(element);
        }

        qSortRandom(L, comp);
        qSortRandom(G, comp);

        while (!L.isEmpty()) S.enqueue(L.dequeue());
        while (!E.isEmpty()) S.enqueue(E.dequeue());
        while (!G.isEmpty()) S.enqueue(G.dequeue());
    }

    public static void quicksortMedian3(ArrayList<Integer> list) {
        Queue<Integer> s = toQueue(list);
        qSortMedianK(s, Integer::compareTo, 3);
        copyBack(s, list);
    }

    public static void quicksortMedianK(ArrayList<Integer> list, int k) {
        Queue<Integer> s = toQueue(list);
        qSortMedianK(s, Integer::compareTo, k);
        copyBack(s, list);
    }

    private static <K> void qSortMedianK(Queue<K> S, Comparator<K> comp, int k) {
        int n = S.size();
        if (n < 2) return;

        List<K> elements = new ArrayList<>(n);
        while (!S.isEmpty()) elements.add(S.dequeue());

        int count = Math.min(k, n);
        List<K> sample = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            int idx = (i * (n - 1)) / Math.max(1, count - 1);
            sample.add(elements.get(idx));
        }
        sample.sort(comp);
        K pivot = sample.get(count / 2);

        Queue<K> L = new Queue<>();
        Queue<K> E = new Queue<>();
        Queue<K> G = new Queue<>();

        for (K element : elements) {
            int c = comp.compare(element, pivot);
            if (c < 0) L.enqueue(element);
            else if (c == 0) E.enqueue(element);
            else G.enqueue(element);
        }

        qSortMedianK(L, comp, k);
        qSortMedianK(G, comp, k);

        while (!L.isEmpty()) S.enqueue(L.dequeue());
        while (!E.isEmpty()) S.enqueue(E.dequeue());
        while (!G.isEmpty()) S.enqueue(G.dequeue());
    }

    private static <K> Queue<K> toQueue(List<K> list) {
        Queue<K> s = new Queue<>();
        for (K item : list) s.enqueue(item);
        return s;
    }

    private static <K> void copyBack(Queue<K> s, List<K> list) {
        list.clear();
        while (!s.isEmpty()) list.add(s.dequeue());
    }
}