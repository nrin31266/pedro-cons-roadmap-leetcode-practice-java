package practice.hashtable;

import java.util.List;
import java.util.Map;

public class RomanToInteger {


    static class Solution {

        private final Map<Character, Integer> MAP = Map.of(
                'I', 1,
                'V', 5,
                'X', 10,
                'L', 50,
                'C', 100,
                'D', 500,
                'M', 1000
        );
        private final Map<String, Integer> specialCases = Map.of(
                "IV", 4,
                "IX", 9,
                "XL", 40,
                "XC", 90,
                "CD", 400,
                "CM", 900
        );
        public int romanToInt(String s) {
            int rs = 0;
            int i = 0;
            while (i < s.length()){
                char curChar = s.charAt(i);
                Character nextChar = null;
                if(i <s.length() -1 ){
                    nextChar = s.charAt(i+1);
                }
                if(nextChar != null){
                    String check = "" + curChar + nextChar;
                    if(specialCases.containsKey(check)){
                        System.out.println(check);
                        rs+=specialCases.get(check);
                        i = i+2;
                        continue;
                    }
                }
                rs += MAP.get(curChar);
                i++;
            }
            return rs;
        }
    }
    static class Solution2 {

        private static final Map<Character, Integer> MAP = Map.of(
                'I', 1,
                'V', 5,
                'X', 10,
                'L', 50,
                'C', 100,
                'D', 500,
                'M', 1000
        );

        public int romanToInt(String s) {
            int result = 0;

            for (int i = 0; i < s.length(); i++) {
                int current = MAP.get(s.charAt(i));

                if (i < s.length() - 1) {
                    int next = MAP.get(s.charAt(i + 1));

                    if (current < next) {
                        result -= current;
                        continue;
                    }
                }

                result += current;
            }

            return result;
        }
    }

    public static void main(String[] args) {
        Solution2 solution = new Solution2();

        System.out.println(solution.romanToInt("III"));      // 3
        System.out.println(solution.romanToInt("LVIII"));    // 58
        System.out.println(solution.romanToInt("MCMXCIV"));  // 1994
    }

}