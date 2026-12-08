package org.mighty.problems;

import org.mighty.LL;

public class DuplicateInSorted {
    static void main() {
        LL first = new LL();
        first.insertLast(2);
        first.insertLast(4);
        first.insertLast(3);

        LL second = new LL();
        second.insertLast(5);
        second.insertLast(6);
        second.insertLast(4);

        first.display();
        second.display();
        System.out.println();
//        LL ans = LL.merge(first,second);
//        ans.display();

        LL ans = LL.addTwoNumber(first, second);
        ans.display();

    }
}
