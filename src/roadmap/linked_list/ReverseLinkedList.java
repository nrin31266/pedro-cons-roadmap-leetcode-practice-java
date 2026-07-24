package roadmap.linked_list;

public class ReverseLinkedList {
    static public class ListNode {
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

    public ListNode reverseList(ListNode head) {
        ListNode copyHead = head;
        ListNode result = null;

        while (copyHead != null) {
            ListNode current = copyHead;
            copyHead = copyHead.next;

            current.next = result;
            result = current;
        }

        return result;
    }

    public static void main(String[] args) {
    }
}
