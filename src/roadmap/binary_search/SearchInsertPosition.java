package roadmap.binary_search;

public class SearchInsertPosition {
    static class Solution {
        // co: tra index; ko: vi tri nen chen
        public int searchInsert(int[] nums, int target) {
            int l = 0;
            int r = nums.length - 1;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (nums[mid] == target) {
                    return mid;
                }

                if (nums[mid] < target) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }

            return l;
        }
    }
    public static void main(String[] args) {
        Solution solution = new Solution();


        System.out.println(solution.searchInsert(new int[]{1,3,5,6, 10}, 11));
    }
}
