package roadmap.linked_list;

public class MergeTwoSortedLists {

    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static ListNode createList(int[] arr) {
        if (arr.length == 0) {
            return null;
        }

        ListNode head = new ListNode(arr[0]);
        ListNode current = head;

        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }

        return head;
    }

    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }

        System.out.println("null");
    }

    static class Solution {
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            ListNode head1 = list1;
            ListNode head2 = list2;
            ListNode result = head1;
            ListNode nodePre = null;
            while (head2 != null) {
                ListNode replace = head2;
                head2 = head2.next;

                while (head1 != null) {
                    if (head1.val >= replace.val) {
                        if (nodePre == null) {
                            replace.next = result;
                            result = replace;
                        } else {
                            replace.next = head1;
                            nodePre.next = replace;
                        }
                        nodePre = replace;
                        break; //
                    }
                    nodePre = head1;
                    head1 = head1.next;
                }
                if (head1 == null) {
                    if (nodePre != null) {
                        replace.next = null;
                        nodePre.next = replace;
                        nodePre = replace;
                    } else {
                        replace.next = result;
                        result = replace;
                        nodePre = result;
                    }
                }
            }
            return result;
        }
    }
    static class Solution2 {
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            ListNode dummy = new ListNode(-1);
            ListNode current = dummy;

            while (list1 != null && list2 != null) {
                if (list1.val <= list2.val) {
                    current.next = list1;
                    list1 = list1.next;
                } else {
                    current.next = list2;
                    list2 = list2.next;
                }

                current = current.next;
            }

            if (list1 != null) {
                current.next = list1;
            } else {
                current.next = list2;
            }

            return dummy.next;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        ListNode list1 = createList(new int[]{5, 8});
        ListNode list2 = createList(new int[]{1,2, 6, 9});

        ListNode result = solution.mergeTwoLists(list1, list2);

        System.out.print("Result: ");
        printList(result);
//
//        ListNode list3 = createList(new int[]{});
//        ListNode list4 = createList(new int[]{});
//
//        System.out.print("Result: ");
//        printList(solution.mergeTwoLists(list3, list4));
//
//        ListNode list5 = createList(new int[]{});
//        ListNode list6 = createList(new int[]{0});
//
//        System.out.print("Result: ");
//        printList(solution.mergeTwoLists(list5, list6));
    }
}