package roadmap.two_pointers;

import java.util.Arrays;

public class ReverseString {
    static class Solution {
        public void reverseString(char[] s) {
            int length = s.length;
            char[] copy = Arrays.copyOf(s, length);
            for(int i= 0; i<length ; i++){
                s[length - i -1] = copy [i];
            }
            System.out.println(s);
        }
    }
    static class Solution2{
        public void reverseString(char[] s) {
            int left = 0;
            int right = s.length - 1;

            while (left < right) {
                char temp = s[left];
                s[left] = s[right];
                s[right] = temp;

                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        char[] s = new char[]{'k', 'l', 'm'};
        Solution solution = new Solution();
        solution.reverseString(s);

        Solution2 solution2 = new Solution2();
        solution2.reverseString(s);
    }
}
