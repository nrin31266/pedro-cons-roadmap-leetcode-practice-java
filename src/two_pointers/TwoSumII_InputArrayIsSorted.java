package two_pointers;

import array_and_hashing.TwoSum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumII_InputArrayIsSorted {

    static class Solution {
        public int[] twoSum(int[] numbers, int target) {
            // array sorted, compare target
            int length = numbers.length;
            int l = 0;
            int r = length-1;

            while (l<r){
                if(numbers[l] + numbers[r] > target){
                    r--;
                }else if(numbers[l] + numbers[r] < target){
                    l++;
                }else{
                    return new int[]{l+1, r+1};
                }
            }

            return new int[]{};
        }
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] t = new int[]{2,7,11,15};
        int k= 9;
        System.out.println(Arrays.toString(solution.twoSum(t, k)));
    }
    class Solution1 {
        public int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> map = new HashMap<>();

            for (int i = 0; i < nums.length; i++) {
                int needed = target - nums[i];

                if (map.containsKey(needed)) {
                    return new int[]{map.get(needed) + 1, i +1};
                }

                map.put(nums[i], i);
            }

            return new int[]{};
        }
    }
}
