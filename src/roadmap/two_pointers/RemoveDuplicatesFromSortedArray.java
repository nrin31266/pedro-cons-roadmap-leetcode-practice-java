package roadmap.two_pointers;

import java.util.*;

public class RemoveDuplicatesFromSortedArray {
    class Solution {
        public int removeDuplicates(int[] nums) {
            int length = nums.length;
            Set<Integer> set = new HashSet<>();

            for(int i = 0; i < length; i++){
                set.add(nums[i]);
            }

            int[] newNums = set.stream().mapToInt(Integer::intValue).toArray();

            Arrays.sort(newNums);

            for (int i = 0; i< newNums.length; i++){
                nums[i] = newNums[i];
            }

            return set.size();
        }
    }
    // sorted
   static class Solution2 {
        public int removeDuplicates(int[] nums) {
            int length = nums.length;
            int j = 0;
            for (int i = 1; i< length; i++){
                if(nums[i] != nums[j]){
                    j++;
                    nums[j] = nums[i];
                }
            }
            System.out.println(Arrays.toString(Arrays.stream(nums).toArray()));
            return j;
        }
    }

    public static void main(String[] args) {
        Solution2 solution2 = new Solution2();
        int[] test = new int[]{1, 1, 2};
        System.out.println(solution2.removeDuplicates(test));

    }
}
