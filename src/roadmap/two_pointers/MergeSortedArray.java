package roadmap.two_pointers;

import java.util.Arrays;

public class MergeSortedArray {
   static class Solution {
        public void merge(int[] nums1, int m, int[] nums2, int n) {
            int l = 0;

            int currentLength = m;

            for (int i = 0; i < n; i++) {
                while ( nums1[l] < nums2[i]  && l < currentLength) {
                    l++;

                }

                for (int j = (m + n) - 1; j > l ; j--) {

                    nums1[j] = nums1[j-1];

                }
                nums1[l]= nums2[i];
                currentLength ++;
            }
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums1 = {1,  0, 2,  3, 0, 0, 0};
        int m = 4;

        int[] nums2 = {2, 5, 6};
        int n = 3;

        System.out.println("Before: " + Arrays.toString(nums1));

        solution.merge(nums1, m, nums2, n);

        System.out.println("After:  " + Arrays.toString(nums1));

    }
}