package roadmap.array_and_hashing;

import java.util.HashMap;
import java.util.Map;


public class ValidAnagram {

    static class Solution {
        public boolean isAnagram(String s, String t) {

            Map<Character, Integer> map = new HashMap<>();

            for (int i = 0; i < s.length(); i++) {
                map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
            }
            for (int i = 0; i < t.length(); i++) {
                char c = t.charAt(i);
                if (!map.containsKey(c)) {
                    return false;
                }
                int num = map.get(c);
                if( num == 1){
                    map.remove(c);
                }else{
                    map.put(c, num - 1);
                }
            }

            return map.isEmpty();
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.isAnagram("anagram", "nagaram"));
        System.out.println(solution.isAnagram("rat", "car"));
    }
}