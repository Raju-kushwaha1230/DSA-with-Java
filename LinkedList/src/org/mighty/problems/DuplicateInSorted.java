package org.mighty.problems;

import org.mighty.LL;

public class DuplicateInSorted {
    static void main() {
        LL first = new LL();
        first.insertLast(1);
        first.insertLast(2);
        first.insertLast(4);

        LL second = new LL();
        second.insertLast(1);
        second.insertLast(3);
        second.insertLast(4);

        System.out.println();
        LL ans = LL.merge(first,second);
        ans.display();


    }
}
