package practice.hashtable;

import java.util.HashSet;
import java.util.Set;

public class MissingNumber {
    class Solution1 {
        public int missingNumber(int[] nums) {
            int n = nums.length + 1;
            int s = n * (2*0 + (n-1)*1) /2;
            for(int i = 0; i<nums.length; i++){
                s-=nums[i];
            }
            return s;
        }
    }
    class Solution {
        public int missingNumber(int[] nums) {
            int n = nums.length + 1;
            Set<Integer> set = new HashSet<>();
            for(int i = 0; i<nums.length; i++){
                set.add(nums[i]);
            }
            for(int i =0; i<n; i++){
                if(!set.contains(i)){
                    return i;
                }
            }
            return -1;
        }
    }
}

// Công thức cấp số cộng:
// Dạng 1: S = n * (a1 + an) / 2
// Dạng 2: S = n * (2*a1 + (n-1)*d) / 2
// n: số số hạng, a1: số đầu, an: số cuối, d: công sai
