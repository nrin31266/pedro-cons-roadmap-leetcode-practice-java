package roadmap.array_and_hashing;

import java.util.*;

public class TwoSum {
    class Solution {
        public int[] twoSum(int[] nums, int target) {
            for (int i = 0; i < nums.length -1 ; i++) {
                for (int j = i+1; j < nums.length; j++) {
                    if (nums[i] + nums[j] == target) {
                        return new int[]{i, j};
                    }
                }
            }
            return new int[]{};
        }
    }

    class Solution2 {
        public int[] twoSum(int[] nums, int target) {
            // key, set.size = quantity, value set = location
            Map<Integer, HashSet<Integer>> map = new HashMap<>();
            for (int i =0; i< nums.length; i++){
                map.putIfAbsent(nums[i], new HashSet<>());
                map.get(nums[i]).add(i);
            }
            for (int i =0; i< nums.length; i++){
                int num1 = nums[i];
                int num2 = target - num1;
                HashSet<Integer> setNum2 = map.getOrDefault(num2, null);
                if (setNum2 == null){
                    continue;
                }
                if (num1 != num2){
                    return new int[]{i, setNum2.stream().toList().getFirst()};
                }else if (setNum2.size() > 1 && num1 == num2){
                    List<Integer> list = setNum2.stream().toList();
                    for(Integer locate : list){
                        if(locate != i){
                            if(i> locate){
                                return new int[]{locate, i};
                            }else{
                                return new int[]{i, locate};
                            }
                        }
                    }
                }
            }
            return new int[]{};
        }

    }
    static class Solution3 {
        public int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> map = new HashMap<>();

            for (int i = 0; i < nums.length; i++) {
                int needed = target - nums[i];

                if (map.containsKey(needed)) {
                    return new int[]{map.get(needed), i};
                }

                map.put(nums[i], i);
            }

            return new int[]{};
        }
    }

    public static void main(String[] args) {
        Solution3 solution3 = new Solution3();
        int[] t = new int[]{2,7,11,15};
        int k= 9;
        System.out.println(Arrays.toString(solution3.twoSum(t, 9)));
    }

}
