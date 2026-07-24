package roadmap.stack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class NextGreaterElement_I {
    static class Solution {
        public int[] nextGreaterElement(int[] nums1, int[] nums2) {
            Stack<Integer> stack = new Stack<>();
            Map<Integer, Integer> map = new HashMap<>();
            for(int i = 0; i< nums2.length; i++){
                int current = nums2[i];
                if(stack.isEmpty()){
                    stack.push(current);
                }else{
                    while (!stack.isEmpty() && current > stack.peek()){
                        map.put(stack.pop(), current);
                    }
                    stack.push(current);
                }
            }
            System.out.println(map);
            for(int i = 0; i<nums1.length; i++){
                int current = nums1[i];
                nums1[i] = map.getOrDefault(current, -1);
            }

            return nums1;
        }
    }

    static class Solution1 {
        public int[] nextGreaterElement(int[] nums1, int[] nums2) {
            for (int i = 0; i < nums1.length; i++) {
                int current = nums1[i];
                int answer = -1;
                int position = -1;

                // Tìm vị trí current trong nums2
                for (int j = 0; j < nums2.length; j++) {
                    if (nums2[j] == current) {
                        position = j;
                        break;
                    }
                }

                // Tìm số lớn hơn đầu tiên ở bên phải
                if (position != -1) {
                    for (int k = position + 1; k < nums2.length; k++) {
                        if (nums2[k] > current) {
                            answer = nums2[k];
                            break;
                        }
                    }
                }

                nums1[i] = answer;
            }

            return nums1;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = new int[]{2,4};
        int[] nums2 = new int[]{1,2,3,4};
        System.out.println(Arrays.toString(solution.nextGreaterElement(nums1, nums2)));
    }
}
