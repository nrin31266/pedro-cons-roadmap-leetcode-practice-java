package practice.hashtable;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    static class Solution {
        public int majorityElement(int[] nums) {
            int candidate = nums[0];
            int count = 0;
            for (int cur : nums) {

                System.out.println("Cur " + cur);
                if (cur == candidate) {
                    count++;
                } else {

                    if (count == 0) {
                        candidate = cur;
                        count++;
                    } else {
                        count--;
                    }
                }

                System.out.println(count);
                System.out.println("Can " + candidate);
            }
            return candidate;
        }

    }

    static class Solution2 {
        public int majorityElement(int[] nums) {
            Map<Integer, Integer> map = new HashMap<>();
            int maxCount = 0;
            int candidate = nums[0];

            for(int cur: nums){
                int newCount = map.getOrDefault(cur, 0) + 1;
                map.put(cur, newCount);
                if(newCount>maxCount){
                    candidate = cur;
                    maxCount =newCount;
                }
            }
            return candidate;
        }
    }

    public static void main(String[] args) {
        Solution2 s = new Solution2();
        s.majorityElement(new int[]{3, 2, 3});
    }
}
