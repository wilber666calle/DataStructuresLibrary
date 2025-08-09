package com.datastructure.linkedlist.doubly;

public class DoublyLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;

    public DoublyLinkedList() {
        head = null;
        tail = null;
    }
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }


    public boolean remove(T data) {
        if (head == null) return false;

        Node<T> current = head;

        while (current != null) {
            if ((data == null && current.data == null) ||
                    (data != null && data.equals(current.data))) {

                if (current == head) {
                    head = head.next;
                    if (head != null) head.prev = null;
                    else tail = null;
                } else if (current == tail) {
                    tail = tail.prev;
                    if (tail != null) tail.next = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }

                return true;
            }
            current = current.next;
        }

        return false;
    }


    public T get(int index) {
        if (index < 0) throw new IndexOutOfBoundsException(" negativo");

        Node<T> current = head;
        int count = 0;
        while (current != null) {
            if (count == index) return current.data;
            current = current.next;
            count++;
        }
        throw new IndexOutOfBoundsException("no hay");
    }
    public int size() {
        int count = 0;
        Node<T> current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
    public boolean isEmpty() {
        return head == null;
    }

    public void clear() {
        head = tail = null;
    }
    public boolean contains(T data) {
        Node<T> current = head;
        while (current != null) {
            if ((data == null && current.data == null) ||
                    (data != null && data.equals(current.data))) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Mostrar
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        sb.append("}");
        return sb.toString();
    }
}
