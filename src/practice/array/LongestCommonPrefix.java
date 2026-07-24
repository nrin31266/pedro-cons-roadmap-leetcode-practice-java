package practice.array;

public class LongestCommonPrefix {
    static class Solution {
        public String longestCommonPrefix(String[] strs) {
            StringBuilder result = new StringBuilder();

            if (strs.length == 0) {
                return "";
            }

            String firstStr = strs[0];

            for (int i = 0; i < firstStr.length(); i++) {
                char current = firstStr.charAt(i);

                for (int j = 1; j < strs.length; j++) {
                    // out of bound
                    if (i >= strs[j].length() || strs[j].charAt(i) != current) {
                        return result.toString();
                    }
                }

                result.append(current);
            }

            return result.toString();
        }
    }

    public static void main(String[] args) {
        Solution so = new Solution();
        System.out.println(so.longestCommonPrefix(new String[]{"flowr", "flasdsa"}));

    }
}
