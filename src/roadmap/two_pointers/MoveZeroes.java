package roadmap.two_pointers;

import java.util.Arrays;

public class MoveZeroes {


    static class Solution2 {

        public void moveZeroes(int[] nums) {
            int length = nums.length;
            int left = -1   ; // point locate 0 for fill
            for (int i = 0; i< length; i++){
                if(nums[i]==0){
                    left = i;
                    break;
                }
            }
            if(left == -1 || left== length-1){
                return;
            }
            int right = left+1;
            while(right < length){
                while (right < length && nums[right] == 0) {
                    right++;
                }
                if (right < length) {
                    int temp = nums[left];
                    nums[left] = nums[right];
                    nums[right] = temp;

                    left++;
                    right++;
                }


            }
            System.out.println(Arrays.toString(nums));
        }


    }
    static class Solution3 {

        public void moveZeroes(int[] nums) {
            int left = 0;

            for (int right = 0; right < nums.length; right++) {
                if (nums[right] != 0) {
                    if (left != right) {
                        int temp = nums[left];
                        nums[left] = nums[right];
                        nums[right] = temp;
                    }

                    left++;
                }
            }
            System.out.println(Arrays.toString(nums));
        }


    }

    public static void main(String[] args) {
        int[] test = new int[]{0,1,0, 0,3,0, 0, 12};

        Solution2 solution2 = new Solution2();
//        solution2.moveZeroes(test);
        Solution3 solution3= new Solution3();
        solution3.moveZeroes(test);
    }

}
