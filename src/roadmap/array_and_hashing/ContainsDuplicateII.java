package roadmap.array_and_hashing;

import java.util.HashMap;

public class ContainsDuplicateII {
    class Solution {
        public boolean containsNearbyDuplicate(int[] nums, int k) {
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i< nums.length; i++){
                int num = nums[i];
                if(map.containsKey(num) && Math.abs(i - map.get(num)) <= k){
                    return true;
                }
                // num after will replace index
                map.put(num, i);
            }
            return false;
        }
    }
}
