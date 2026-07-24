package roadmap.two_pointers;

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
    public static class Solution2 {
        public boolean hasCycle(ListNode head) {
            ListNode slow = head;
            ListNode fast = head;

            while (fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;

                if(slow.equals(fast)){
                    return true;
                }
            }
            return false;
        }
    }
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] arr1 = {3, 2, 0, -4};
        ListNode head1 = createList(arr1);
        printList(head1, 10);
        System.out.println("Has cycle: " + solution.hasCycle(head1));
        System.out.println();

        int[] arr2 = {3, 2, 0, -4};
        ListNode head2 = createCycleList(arr2, 1);
        printList(head2, 10);
        System.out.println("Has cycle: " + solution.hasCycle(head2));
        System.out.println();

        ListNode head3 = null;
        printList(head3, 10);
        System.out.println("Has cycle: " + solution.hasCycle(head3));
        System.out.println();

        int[] arr4 = {1};
        ListNode head4 = createList(arr4);
        printList(head4, 10);
        System.out.println("Has cycle: " + solution.hasCycle(head4));
        System.out.println();

        ListNode head5 = new ListNode(1);
        head5.next = head5;
        printList(head5, 10);
        System.out.println("Has cycle: " + solution.hasCycle(head5));
        System.out.println();

        int[] arr6 = {1, 2, 3, 4, 5};
        ListNode head6 = createCycleList(arr6, 0);
        printList(head6, 10);
        System.out.println("Has cycle: " + solution.hasCycle(head6));
    }

    public static ListNode createList(int[] values) {
        if (values == null || values.length == 0) {
            return null;
        }

        ListNode head = new ListNode(values[0]);
        ListNode current = head;

        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }

        return head;
    }

    public static ListNode createCycleList(int[] values, int pos) {
        ListNode head = createList(values);

        if (head == null || pos == -1) {
            return head;
        }

        ListNode tail = head;
        ListNode cycleNode = head;

        while (tail.next != null) {
            tail = tail.next;
        }

        for (int i = 0; i < pos; i++) {
            cycleNode = cycleNode.next;
        }

        tail.next = cycleNode;
        return head;
    }

    public static void printList(ListNode head, int limit) {
        if (head == null) {
            System.out.println("null");
            return;
        }

        ListNode current = head;
        int count = 0;

        System.out.print("List: ");
        while (current != null && count < limit) {
            System.out.print(current.val + " -> ");
            current = current.next;
            count++;
        }

        System.out.println(current != null ? "... (cycle)" : "null");
    }


}