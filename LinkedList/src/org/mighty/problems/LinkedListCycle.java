package org.mighty.problems;

import org.mighty.LL;

public class LinkedListCycle {
    static void main() {
        LL list = new LL();

        list.insertLast(1);
        list.insertLast(3);
        list.insertLast(4);
        list.insertLast(3);

        list.display();
        System.out.println(list.hasCycle());
    }
}
