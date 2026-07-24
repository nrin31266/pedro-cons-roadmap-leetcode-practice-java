package practice.hashtable;

import java.util.*;

public class IsomorphicStrings {
    static class Solution {
        public boolean isIsomorphic(String s, String t) {
            int lengthS = s.length();
            int lengthT  =t.length();
            if(lengthT != lengthS){
                return false;
            }

            Map<Character, Character> map1 = new HashMap<>();
            Map<Character, Character> map2 = new HashMap<>();

            for (int index = 0; index< lengthS ; index ++){
                char c1= s.charAt(index);
                char c2 = t.charAt(index);
                if(!map1.containsKey(c1) && !map2.containsKey(c2)){
                    map1.put(c1, c2);
                    map2.put(c2, c1);
                }else if(map1.containsKey(c1) && !map2.containsKey(c2)){
                    if(map1.get(c1) != c2){
                        return false;
                    }
                }else if(map2.containsKey(c2) && !map1.containsKey(c1)){
                    if(map2.get(c2) != c1){
                        return false;
                    }
                }else{
                    if(map1.get(c1) != c2 || map2.get(c2) != c1){
                        return false;
                    }
                }

            }
            return true;

        }
    }
    class Solution2 {
        public boolean isIsomorphic(String s, String t) {
            if (s.length() != t.length()) {
                return false;
            }

            Map<Character, Character> map = new HashMap<>();  // s[i] → t[i]
            Set<Character> used = new HashSet<>();            // ký tự t[i] đã được map

            for (int i = 0; i < s.length(); i++) {
                char c1 = s.charAt(i);
                char c2 = t.charAt(i);

                if (map.containsKey(c1)) {
                    // c1 đã map rồi → phải map đúng với c2
                    if (map.get(c1) != c2) {
                        return false;
                    }
                } else {
                    // c1 chưa map → c2 phải chưa bị dùng
                    if (used.contains(c2)) {
                        return false;
                    }
                    map.put(c1, c2);
                    used.add(c2);
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isIsomorphic("egg", "add"));
    }
}
