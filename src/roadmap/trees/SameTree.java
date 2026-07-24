package roadmap.trees;

import java.util.ArrayDeque;

import java.util.Queue;

public class SameTree {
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

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) {
            return p == q;
        }

        Queue<TreeNode> queueP = new ArrayDeque<>();
        Queue<TreeNode> queueQ = new ArrayDeque<>();

        queueP.offer(p);
        queueQ.offer(q);

        while (!queueP.isEmpty()) {
            TreeNode currentP = queueP.poll();
            TreeNode currentQ = queueQ.poll();

            assert currentQ != null;
            if (currentP.val != currentQ.val) {
                return false;
            }

            if ((currentP.left == null) != (currentQ.left == null)) {
                return false;
            }

            if ((currentP.right == null) != (currentQ.right == null)) {
                return false;
            }

            if (currentP.left != null) {
                queueP.offer(currentP.left);
                queueQ.offer(currentQ.left);
            }

            if (currentP.right != null) {
                queueP.offer(currentP.right);
                queueQ.offer(currentQ.right);
            }
        }

        return queueQ.isEmpty();
    }
    public static void main(String[] args) {
        SameTree sameTree = new SameTree();

        TreeNode p = sameTree.new TreeNode(1);
        p.left = sameTree.new TreeNode(0);
//        p.right = sameTree.new TreeNode(1);

        TreeNode q = sameTree.new TreeNode(1);
//        q.left = sameTree.new TreeNode(2);
        q.right = sameTree.new TreeNode(0);

        System.out.println(sameTree.isSameTree(p, q));
    }
    class Solution2 {

        class NodePair {
            TreeNode nodeP;
            TreeNode nodeQ;

            NodePair(TreeNode nodeP, TreeNode nodeQ) {
                this.nodeP = nodeP;
                this.nodeQ = nodeQ;
            }
        }

        public boolean isSameTree(TreeNode p, TreeNode q) {
            Queue<NodePair> queue = new ArrayDeque<>();
            queue.add(new NodePair(p, q));

            while (!queue.isEmpty()) {
                NodePair current = queue.poll();

                TreeNode currentP = current.nodeP;
                TreeNode currentQ = current.nodeQ;

                if (currentP == null && currentQ == null) {
                    continue;
                }
                //
                if (currentP == null || currentQ == null) {
                    return false;
                }
                //
                if (currentP.val != currentQ.val) {
                    return false;
                }

                queue.add(new NodePair(currentP.left, currentQ.left));
                queue.add(new NodePair(currentP.right, currentQ.right));
            }

            return true;
        }
    }
}
