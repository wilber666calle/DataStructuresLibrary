package com.datastructure.linkedlist.singly;

public class SinglyLinkedList <T>{
    private Node <T> head;
    public SinglyLinkedList(){
        this.head=null;
    }
    public  void add(T data){
        Node<T> newNode=new Node<>(data);
        if (head==null){
            head=newNode;
        }
        else{
            Node <T> current =head;
            while (current.next!=null){
                current=current.next;
            }
            current.next=newNode;
        }

    }
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
    }
    public boolean contains(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
    public void remove(T data) {
        if (head == null) {
            return;
        }

        if (head.data.equals(data)) {
            head = head.next;
            return;
        }

        Node<T> current = head;
        while (current.next != null) {
            if (current.next.data.equals(data)) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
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
    public T get(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException(  index);
        }

        Node<T> current = head;
        int count = 0;

        while (current != null) {
            if (count == index) {
                return current.data;
            }
            count++;
            current = current.next;
        }

        throw new IndexOutOfBoundsException("no esta " + index);
    }


    @Override
    public  String toString() {
        if (head == null) {
            return "{}";
        }
        Node<T> current = head;
        StringBuilder sb = new StringBuilder("{");
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(",");
            }
            current = current.next;
        }
        sb.append("}");
        return sb.toString();

    }

}