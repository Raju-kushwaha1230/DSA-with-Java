package org.mighty;

import java.util.List;

public class LL {
    // create a head and tail
    private Node head;
    private Node tail;

    // create a size
    private int size;
    // constructor to access the size


    public LL() {
        this.size = 0;
    }

    // Insert as First
    public  void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;

        head = node;

        if (tail == null){
            tail = head;
        }
        size += 1;
    }
    // insert at last
    public void insertLast(int val){
        if (tail == null){
            insertFirst(val);
            return;
        }
        Node node =new Node(val);
        tail.next = node;
        tail = node;
        size+=1;
    }

    public void insert(int val,int index){
        if (index == 0){
            insertFirst(val);
            return;
        }

        if (index == size){
            insertLast(val);
            return;
        }
        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp= temp.next;
        }
        Node node = new Node(val, temp.next );
        temp.next = node;
        size += 1;

    }

    //insert using Recusion
    public void insertRec(int val,int index){

        head = rec(val, index, head);
    }
    public Node rec(int value, int index, Node head){
        if (index == 0){
            Node target = new Node(value);
//            head.next = target;
            target.next = head;
            size+=1;
            return target;
        }
        head.next =  rec(value, index - 1, head.next);
        return head;
    }

    public int deleteFirst(){
        int val = head.value;

        head = head.next;

        if (head == null){
            tail = null;
        }
        size--;
        return val;

    }

    public int deleteLast(){
        if (size <= 1){
            deleteFirst();
            return head.value;
        }
        int val = tail.value;
        Node temp = head;
        for (int i = 1; i < size -1; i++) {
            temp = temp.next;
        }
        tail = temp;
        tail.next = null;
        size--;
        return val;
    }

    public int delete(int index){
        if (index == 0){
            return deleteFirst();
        }
        if (index == size ){
            return deleteLast();
        }

        Node prev = get(index - 1);
        int val = prev.next.value;
        prev.next = prev.next.next;

        size --;
        return val;
    }

    public Node get(int index){

        Node node = head;

        for (int i = 1; i <= index; i++) {
            node = node.next;
        }
        return node;
    }








    public Node find(int value){
        Node node = head;
        while (node != null){
            if (node.value == value){
                return node;
            }
            node = node.next;
        }
        return null;
    }


    public void display(){
        Node temp = head;

        while (temp != null){
            System.out.print(temp.value +" -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }






    // create a node first
    private class Node{
        private int value;
        private Node next;

        // constructor to access the value when Node called
        public Node(int value) {
            this.value = value;
        }
        //constructor to access the value and next
        public Node(int value,Node next) {
            this.value = value;
            this.next = next;
        }
    }

    // questions

    public void duplicate(){
        Node node = head;

        while (node.next != null){
            if (node.value == node.next.value){
                node.next = node.next.next;
                size--;
            }else {
                node = node.next;
            }
        }
        tail = node;
    }

//    public void duplicateDistinct(){
//        Node node = head;
//
//        while (node.next !=null){
//            if (node.value == node.next.value){
//
//            }
//        }
//        tail = node;
//    }

    // merge two linkedlist
    public static LL merge(LL first, LL second){
        Node f = first.head;
        Node s = second.head;

        LL ans = new LL();
        while (f != null && s!= null){
            if (f.value < s.value){
                ans.insertLast(f.value);
                f = f.next;
            }else {
                ans.insertLast(s.value);
                s = s.next;
            }
        }
        while (f != null){
            ans.insertLast(f.value);
            f = f.next;
        }

        while (s != null){
            ans.insertLast(s.value);
            s = s.next;
        }
        return ans;
    }

    // find the linkedlist contains cycle
    public boolean hasCycle(){
        Node fast = head;
        Node slow = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow){
                return true;
            }
        }
        return false;
    }
//
//    public int lengthCycle(ListNode head){
//        ListNode fast = head;
//        ListNode slow = head;
//
//        while(fast != null && fast.next != null){
//            fast = fast.next.next;
//            slow = slow.next;
//            if (fast.val == slow.val){
//                int length = 0;
//                ListNode temp = slow;
//                do {
//                    temp = temp.next;
//                    length++;
//                }while (temp != slow);
//                return length;
//            }
//        }
//        return 0;
//    }
//    public ListNode detectCycle(ListNode head) {
//        int length = 0;
//        ListNode fast = head;
//        ListNode slow = head;
//
//        while (fast != null && fast.next != null) {
//            fast = fast.next.next;
//            slow = slow.next;
//            if (fast.val == slow.val) {
//                length = lengthCycle(slow);
//                break;
//            }
//        }
//
//        // find the start node
//        ListNode f = head;
//        ListNode s = head;
//
//        while (length>0){
//            s = s.next;
//            length--;
//        }
//
//        // keep moving both forward
//        while (f != s){
//            f = f.next;
//            s = s.next;
//
//        }
//        return s;
//    }


}
