package org.mighty;

import java.util.NoSuchElementException;

public class DLL {

    private Node head;

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if (head != null){
            head.prev = node;
        }

        head = node;
    }

    public void insertLast(int val){
        Node node = new Node(val);
        Node temp = head;
        Node ts = null;
        while (temp != null){
            ts = temp;
            temp = temp.next;
        }
        // got ts as last node of DLL
        if (ts == null) {
            insertFirst(val);
            return;
        }
        ts.next = node;
        node.next = null;
        node.prev = ts;

    }

    public void insert(int val, int index){
        Node node = new Node(val);
        Node prev = head;

        if (index < 0){
            throw new IndexOutOfBoundsException("Index" + index);
        }

        if (index == 0){
            insertFirst(val);
            return;
        }

        for (int i = 1; i < index && prev != null; i++) {
            prev = prev.next;
        }
        if (prev==null|| prev.next == null){
            insertLast(val);
            return;
        }

        node.prev = prev;
        node.next = prev.next;
        prev.next = node;
        prev.next.prev = node;

    }

    public int deleteFirst(){
        if (head ==null){
            throw new NoSuchElementException("List is Empty");
        }

        Node node  =  head;
        int val = node.value;
        head = node.next;
        head.prev = null;
        return val;
    }

    public int deleteLast(){
        if (head == null){
            throw new NoSuchElementException("List is Empty");
        }
        Node node = head;

        while (node.next != null){
            node = node.next;
        }
        int val = node.value;

        if (node.prev == null){
            head = null;
        } else{
            node.prev.next = null;
        }

        return  val;
    }
    public int delete(int index){
        if (index < 0 || head == null){
            throw new IndexOutOfBoundsException("Index"+ index);
        }
        if (index == 0){
            return deleteFirst();
        }

        Node target = head;
        for (int i = 0; i < index; i++) {
            target = target.next;
            if (target == null){
                throw new IndexOutOfBoundsException("Index"+ target);
            }
        }
        if (target.next == null){
            return deleteLast();
        }
        int val = target.value;

        target.prev.next = target.next;
        target.next.prev = target.prev;

        return val;
    }

    public void find(int value){
        Node node = head;
        int index = 0;
        while (node.next != null){
            index +=1;
            if (node.value == value){
                System.out.println("Value  " + value +"  Found at  " + index);
                return;
            }
            node = node.next;
        }
        System.out.println("Element has not found");
    }


    public void display(){
        Node node = head;
        Node last = null;
        while (node != null){
            System.out.print(node.value + " -> ");
            last = node;
            node = node.next;
        }
        System.out.println("END");

//        System.out.println("-------------Display In Reverse--------------------");
//        while (last != null){
//            System.out.print(last.value + " ->");
//            last = last.prev;
//        }
//        System.out.println("START");

    }


    private class Node{
        int value;
        Node next;
        Node prev;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next, Node prev){
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }
}
