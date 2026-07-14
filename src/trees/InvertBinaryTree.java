package trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class InvertBinaryTree {
    //Definition for a binary tree node.
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    class OptionalTreeNode {
        TreeNode node;

        OptionalTreeNode() {
        }

        OptionalTreeNode(TreeNode node) {
            this.node = node;
        }
    }

    class Solution {
        public TreeNode invertTree(TreeNode root) {
            if (root == null) {
                return null;
            }
            Queue<TreeNode> queue = new ArrayDeque<>();

            queue.add(root);

            while (!queue.isEmpty()) {
                TreeNode current = queue.remove();

                TreeNode temp = current.left;
                current.left = current.right;
                current.right = temp;
                if (current.left != null) {
                    queue.add(current.left);
                }

                if (current.right != null) {
                    queue.add(current.right);
                }
            }


            return root;

        }
    }
}
