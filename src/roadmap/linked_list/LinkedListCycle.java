package roadmap.linked_list;

import java.util.HashSet;
import java.util.Set;

public class LinkedListCycle {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static class Solution {
        public boolean hasCycle(ListNode head) {
            Set<ListNode> hashSet = new HashSet<>();
            ListNode current = head;

            while (current != null) {
                if (hashSet.contains(current)) {
                    return true;
                }
                hashSet.add(current);
                current = current.next;
            }
            return false;
        }
    }
}
