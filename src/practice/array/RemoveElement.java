package practice.array;

import java.util.Arrays;

public class RemoveElement {
    static class Solution {
        public int removeElement(int[] nums, int val) {

            int length = nums.length;

            for(int i = 0; i < length ; i++){

                int currentNum = nums[i];
                if(currentNum == val){

                    for(int j = i; j< length -1; j++){

                        nums[j] = nums[j+1];
                    }
                    nums[length - 1] = 0;
                    length --;
                    i--;
                }
            }

            return length;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums = {3, 2, 2, 3};
        int val = 3;
        int result = solution.removeElement(nums, val);

        System.out.println(result);

    }
}