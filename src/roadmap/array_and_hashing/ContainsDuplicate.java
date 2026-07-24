package roadmap.array_and_hashing;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    static class Solution {
        public boolean containsDuplicate(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for (int i = 0; i < nums.length; i++) {
                int cur = nums[i];
                if (set.contains(cur)) {
                    return true;
                } else {
                    set.add(cur);
                }
            }
            return false;
        }
    }


}