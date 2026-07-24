package practice.string;

public class FindTheIndexOfTheFirstOccurrenceInAString {
   static class Solution {
        public int strStr(String haystack, String needle) {
            int rs = -1;
            int lengthNeedle = needle.length();
            int lengthHay = haystack.length();
            for(int i =0 ; i< haystack.length(); i++){
                if(haystack.charAt(i) == needle.charAt(0)){
                    if(i+lengthNeedle>lengthHay){
                        break;
                    }else{
                        int indexNeedle = 1;
                        for(int j =i + 1; j< i+lengthNeedle; j++){

                            if(haystack.charAt(j) != needle.charAt(indexNeedle)){
                                break;
                            }else{
                                indexNeedle++;
                            }
                            System.out.println("Hay "+haystack.charAt(j) + ", Ne "+needle.charAt(indexNeedle)+", in "+indexNeedle);
                        }
                        if(indexNeedle == lengthNeedle){
                            return i;
                        }
                    }
                }
            }
            return rs;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.strStr("leetcode", "leeto"));
    }
}
