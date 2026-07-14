package trees;

import javax.xml.crypto.dsig.keyinfo.KeyValue;
import java.util.*;

public class MaximumDepthOfBinaryTree {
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

    class Solution {
        public int maxDepth(TreeNode root) {
            if(root == null){
                return  0;
            }
            int leftDepth = maxDepth(root.left);

            int rightDepth = maxDepth(root.right);

            return 1 + Math.max(leftDepth, rightDepth);
        }


    }

    class Solution2 {
        class TreeNodeWithDepth{
            TreeNode treeNode;
            int depth;
            TreeNodeWithDepth(){}
            TreeNodeWithDepth(TreeNode treeNode, int depth){
                this.treeNode = treeNode;
                this.depth = depth;
            }
        }
        public int maxDepth(TreeNode root) {
            if(root == null){
                return 0;
            }
            // node, deep
            Deque<TreeNodeWithDepth> stack = new ArrayDeque<>();
            //init
            int maxDepth = 0;
            stack.push(new TreeNodeWithDepth(root, 1));

            while (!stack.isEmpty()){
                TreeNodeWithDepth currentTreeNode = stack.pop();
                maxDepth = Math.max(maxDepth, currentTreeNode.depth);
                if(currentTreeNode.treeNode.left != null){
                    stack.push(new TreeNodeWithDepth(currentTreeNode.treeNode.left, currentTreeNode.depth+1));
                }
                if(currentTreeNode.treeNode.right != null){
                    stack.push(new TreeNodeWithDepth(currentTreeNode.treeNode.right, currentTreeNode.depth+1));
                }
            }

            return  maxDepth;
        }


    }
    class Solution3 {

        public int maxDepth(TreeNode root) {
            if(root == null){
                return 0;
            }
            Queue<TreeNode> queue = new ArrayDeque<>();
            //init
            int maxDepth = 0;
            queue.add(root);
            int levelSize = 1;

            while (!queue.isEmpty()){
                TreeNode current = queue.poll();
                if(current.left != null){
                    queue.add(current.left);
                }
                if(current.right != null){
                    queue.add(current.right);
                }
                levelSize --;

                if(levelSize == 0){
                    levelSize = queue.size();
                    maxDepth ++;

                }
            }

            return  maxDepth;
        }


    }
}
