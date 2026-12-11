package org.mighty.problems;

import org.mighty.LL;

import java.util.List;

public class MergeSort {

    static void main() {

        ListNode first = new ListNode();
        first.insertLast(2);
        first.insertLast(4);
        first.insertLast(3);

        LL second = new LL();
        second.insertLast(5);
        second.insertLast(6);
        second.insertLast(4);


        ListNode ans = sortList(second);


    }



    public static ListNode sortList(ListNode head) {
        if (head == null && head.next == null){
            return head;
        }

        ListNode mid = getMid(head);
        ListNode right = sortList(head);
        ListNode left = sortList(mid);

        return merge(right, left);

    }
    public ListNode merge(ListNode first, ListNode second){
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (first != null && second != null){
            if (first.val < second.val){
                tail.next = first;
                first = first.next;
                tail = tail.next;
            }else {
                tail.next = second;
                second =second.next;
                tail = tail.next;
            }
        }
//        while (first != null){
//            tail.next = first;
//            first = first.next;
//            tail = tail.next;
//        }
//        while (second != null){
//            tail.next= second;
//            second = second.next;
//            tail = tail.next;
//        }
        tail.next = (first != null) ? first : second;

        return dummy.next;
    }
    public ListNode getMid(ListNode list){
        ListNode f = list;
        ListNode s = list;
        while (f != null && f.next != null){
            f = f.next.next;
            s = s.next;
        }
        return s;
    }

    private class ListNode{
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
