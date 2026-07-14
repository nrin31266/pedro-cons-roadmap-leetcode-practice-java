package linked_list;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class IntersectionOfTwoLinkedLists {
    public class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public class Solution {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            // key-location
            ListNode currentA = headA;
            ListNode currentB = headB;
            Set<ListNode> set = new HashSet<>();
            while (currentA != null){
                set.add(currentA);
                currentA = currentA.next;
            }
            while (currentB != null){
                if(set.contains(currentB)){
                    return currentB;
                }
                currentB = currentB.next;
            }

            return null;
        }
    }
}
