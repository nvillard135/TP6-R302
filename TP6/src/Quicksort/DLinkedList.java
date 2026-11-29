package Quicksort;

public class DLinkedList {
    static class Node {
        int val;
        Node prev, next;
        Node(int val) { this.val = val; }
    }

    private Node head, tail;

    public void add(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
    }

    public void bubbleSort() {
        if (head == null) return;
        boolean swapped;
        Node end = null;
        do {
            swapped = false;
            Node cur = head;
            while (cur.next != end) {
                if (cur.val > cur.next.val) {
                    int tmp = cur.val;
                    cur.val = cur.next.val;
                    cur.next.val = tmp;
                    swapped = true;
                }
                cur = cur.next;
            }
            end = cur;
        } while (swapped);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node cur = head; cur != null; cur = cur.next) {
            sb.append(cur.val).append(cur.next != null ? ", " : "");
        }
        return sb.append("]").toString();
    }
}