package practice.array;

public class ConvertSortedArrayToBinarySearchTree {

    //  Definition for a binary tree node.
      public class TreeNode {
          int val;
          TreeNode left;
          TreeNode right;
          TreeNode() {}
          TreeNode(int val) { this.val = val; }
          TreeNode(int val, TreeNode left, TreeNode right) {
              this.val = val;
              this.left = left;
              this.right = right;
          }
      }
    class Solution {
          // array sorted, select mid ele to make root
        public TreeNode sortedArrayToBST(int[] nums) {

            return build(nums, 0, nums.length - 1) ;

        }

        private TreeNode build (int[] nums,int left,int right){

            if(left > right){
                return null;
            }
            int mid = left + (right-left)/2;

            TreeNode currentRoot = new TreeNode(nums[mid]);

            currentRoot.left = build(nums, left, mid -1);
            currentRoot.right = build(nums, mid+1, right);

            return currentRoot;
        }
    }
    class Sollution2{
        public TreeNode sortedArrayToBST(int[] nums) {

            return null;

        }
    }
}
