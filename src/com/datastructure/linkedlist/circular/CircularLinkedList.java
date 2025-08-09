package com.datastructure.linkedlist.circular;

public class CircularLinkedList<T> {
    private Node<T> tail;

    public CircularLinkedList() {
        tail = null;
    }

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
            tail = newNode;
        }
    }


    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
        }
    }

    public int size() {
        if (tail == null) return 0;
        int count = 1;
        Node<T> current = tail.next; // head
        while (current != tail) {
            count++;
            current = current.next;
        }
        return count;
    }

    public boolean isEmpty() {
        return tail == null;
    }
    public boolean contains(T data) {
        if (tail == null) return false;

        Node<T> current = tail.next;
        do {
            if ((data == null && current.data == null) ||
                    (data != null && data.equals(current.data))) {
                return true;
            }
            current = current.next;
        } while (current != tail.next);

        return false;
    }
    public T get(int index) {
        if (tail == null) throw new IndexOutOfBoundsException("Lista vacía");
        if (index < 0) throw new IndexOutOfBoundsException("Índice negativo");

        Node<T> current = tail.next; // head
        int count = 0;
        do {
            if (count == index) {
                return current.data;
            }
            current = current.next;
            count++;
        } while (current != tail.next);

        throw new IndexOutOfBoundsException("Índice fuera de rango");
    }

    public boolean remove(T data) {
        if (tail == null) return false;

        Node<T> current = tail.next; // head
        Node<T> prev = tail;
        do {
            if ((data == null && current.data == null) ||
                    (data != null && data.equals(current.data))) {

                // Caso de solo un nodo
                if (current == tail && current.next == tail) {
                    tail = null;
                } else {
                    prev.next = current.next;
                    if (current == tail) {
                        tail = prev;
                    }
                }
                return true;
            }
            prev = current;
            current = current.next;
        } while (current != tail.next);

        return false;
    }

    @Override
    public String toString() {
        if (tail == null) return "{}";

        StringBuilder sb = new StringBuilder("{");
        Node<T> current = tail.next; // head
        do {
            sb.append(current.data);
            current = current.next;
            if (current != tail.next) sb.append(", ");
        } while (current != tail.next);

        sb.append("}");
        return sb.toString();
    }
}
