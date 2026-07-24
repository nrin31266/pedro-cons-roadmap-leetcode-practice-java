package roadmap.array_and_hashing;

import java.util.HashSet;

public class IntersectionOfTwoArrays {
    class Solution {
        public int[] intersection(int[] nums1, int[] nums2) {
            HashSet<Integer> init = new HashSet<>();

            for (int i = 0; i< nums1.length; i++){
                init.add(nums1[i]);
            }
            HashSet<Integer> result = new HashSet<>();
            for(int i = 0;i< nums2.length; i++){
                if(init.contains(nums2[i])){
                    result.add(nums2[i]);
                }
            }

            return result.stream().mapToInt(value -> value).toArray();
        }
    }
}
