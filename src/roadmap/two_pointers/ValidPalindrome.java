package roadmap.two_pointers;

public class ValidPalindrome {
    static class Solution {
        public boolean isPalindrome(String s) {
            String rs = s.toLowerCase().replaceAll("[^a-z0-9]", "");
            int length = rs.length();
            // se bo qua dc do dai le neu co
            int mid = length /2 ;
            for(int i = 0; i< mid; i++){
                if(rs.charAt(i) != rs.charAt(length - i -1)){
                    return false;
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.isPalindrome("A man, a plan, a canal: Panama"));
    }
}
