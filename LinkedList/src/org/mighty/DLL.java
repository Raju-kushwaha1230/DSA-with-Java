package org.mighty;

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
        Node temp = head;
        Node prev = null;

        if (index == 0){
            insertFirst(val);
            return;
        }

        for (int i = 1; i <= index; i++) {
            prev = temp;
            temp = temp.next;
            if (temp == null){
                insertLast(val);
                return;
            }
        }
        node.prev = prev.prev;
        prev.prev.next  = node;
        prev.prev = node;
        node.next = prev;

    }

    public int deleteFist(){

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
