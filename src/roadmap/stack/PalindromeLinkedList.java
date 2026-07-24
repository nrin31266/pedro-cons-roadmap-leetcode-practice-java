package roadmap.stack;

import java.util.Stack;

public class PalindromeLinkedList {
    /**
     * Definition for singly-linked list.
     * public class ListNode {
     * int val;
     * ListNode next;
     * ListNode() {}
     * ListNode(int val) { this.val = val; }
     * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
     * }
     */
    public class ListNode {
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

    class Solution {
        public boolean isPalindrome(ListNode head) {

            Stack<Integer> stack = new Stack<>();
            ListNode slow = head;
            ListNode fast = head;
            // push nua dau
            while (fast!= null && fast.next != null){
                stack.push(slow.val);
                slow = slow.next;
                fast =fast.next.next;
            }
            if(fast != null){
                slow= slow.next;
            }

            while (slow != null){
                if(stack.peek() == slow.val){
                    stack.pop();
                    slow = slow.next;
                }else{
                    return false;
                }
            }

            return stack.isEmpty();
        }
    }
}
