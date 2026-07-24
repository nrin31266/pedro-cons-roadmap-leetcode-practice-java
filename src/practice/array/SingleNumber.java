package practice.array;

import java.util.*;

public class SingleNumber {
    class Solution {
        public int singleNumber(int[] nums) {
            Set<Integer> checking = new HashSet<>();
            Set<Integer> skip = new HashSet<>();

            for (int i = 0; i < nums.length; i++) {
                int current = nums[i];
                if (!skip.contains(current)) {

                    if (checking.contains(current)) {
                        checking.remove(current);
                        skip.add(current);
                    } else {
                        checking.add(current);
                    }
                }
            }

            List<Integer> list = new ArrayList<>(checking);
            return list.getFirst();
        }
    }
    //XOR for chatgpt
    static class Solution2 {
            public int singleNumber(int[] nums) {
                int result = 0;

                for (int num : nums) {

                    result = result ^num;
                }

                return result;
            }
    }
}
