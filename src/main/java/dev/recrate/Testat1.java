package dev.recrate;

interface ISparseVector {
    void setElement(int index, double value);
    double getElement(int index);
    void removeElement(int index);
    int getLength();
    boolean equals(SparseVector other);
    void add(SparseVector other);
}

class SparseVector implements ISparseVector {

    private static class Node {
        int index;
        double value;
        Node next;

        Node(int index, double value, Node next) {
            this.index = index;
            this.value = value;
            this.next = next;
        }
    }

    private Node head;
    private final int length; // dimension of the vec

    public SparseVector() {
        this(0);
    }

    public SparseVector(int n) {
        if (n < 0) throw new IllegalArgumentException("Length must be >= 0");
        length = n;
    }

    private void isValidIndex(int index) {
        if (index < 0 || index >= length) throw new IndexOutOfBoundsException();
    }

    @Override
    public void setElement(int index, double value) {
        isValidIndex(index);

        // Avoid null values by removing an node if it is "0.0"
        if (value == 0.0) {
            removeElement(index);
            return;
        }

        // Empty list or new start node
        if (head == null || head.index > index) {
            head = new Node(index, value, head);
            return;
        }

        Node current = head;

        // Iterate to the correct index
        while (current.next != null && current.next.index <= index) current = current.next;

        if (current.index == index) {
            current.value = value;
        } else {
            // Append new node
            current.next = new Node(index, value, current.next);
        }
    }

    @Override
    public double getElement(int index) {
        isValidIndex(index);

        // Iterate from head to selected index
        for (Node n = head; n != null && n.index <= index; n = n.next) {
            // Returns value of found index
            if (n.index == index) return n.value;
        }

        // If the index is not found
        return 0.0;
    }

    @Override
    public void removeElement(int index) {
        isValidIndex(index);

        // There is no node that can be removed
        if (head == null) return;
        
        if (head.index == index) {
            head = head.next;
            return;
        }

        // Rest from here is mostly equals to the setElement
        Node current = head;
        
        while (current.next != null && current.next.index < index) current = current.next;
        
        if (current.next != null && current.next.index == index) current.next = current.next.next;
    }

    @Override
    public int getLength() {
        return length;
    }

    @Override
    public boolean equals(SparseVector other) {
        if (other == null || other.length != length) return false;
        Node a = head, b = other.head;
        while (a != null && b != null) {
            if (a.index != b.index || a.value != b.value) return false;
            a = a.next;
            b = b.next;
        }
        return a == b;
    }


    public void add(SparseVector other) {
        if (other == null) throw new IllegalArgumentException();
        if (other.length != length) throw new IllegalArgumentException();
        if (length == 0) return;

        // SparseVector r = new SparseVector(length);
        Node current = head;
        Node o = other.head;

        while (current != null || o != null) {
            int i;
            double val;

            // only the left Vector has this index
            if (o == null || (current != null && current.index < o.index)) {
                i = left.index;
                val = current.value;
                current = current.next;
            }
            // only the right Vector has this index
            else if (current == null || o.index < current.index)) {
                 i = o.index;
                 val = o.value;
                 o = o.next;
            }
            // add both Vectors together
            else {
                i = current.index;
                if (current.value + o.value != 0.0) current.value = current.value + o.value;
                current.next; o.next
            }
        }
    }


    /*
    @Override
    public void add(SparseVector other) {
        if (other == null) throw new IllegalArgumentException();
        if (other.length != length) throw new IllegalArgumentException();
        // if (length == 0) return; // If length is "0" just break out

        Node temp = new Node(-1, 0.0, head);
        Node previous = temp;

        for (Node n = other.head; n != null; n = n.next) {
            while (previous.next != null && previous.next.index < n.index) previous = previous.next;
            if (previous.next != null && previous.next.index == n.index) {
                previous.next.value += n.value;
                if (previous.next.value == 0.0) previous.next = previous.next.next;
            } else {
                previous.next = new Node(n.index, n.value, previous.next);
                previous = previous.next;
            }
        }

        head = temp.next;
    }
    */
}

public class Testat1 {}
