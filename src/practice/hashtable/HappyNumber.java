package practice.hashtable;


import java.util.HashSet;

import java.util.Set;

public class HappyNumber {
    static class Solution {
        public boolean isHappy(int n) {
            if(n==1){
                return true;
            }
            Set<Integer> mapResult = new HashSet<>();
            int numNow  = n;
            while (true){
                System.out.println(mapResult);
                if(mapResult.contains(numNow)) {
                    return false; // loop
                }
                // find new num
                int newNum = 0;
                int tempNum = numNow;
                while (tempNum != 0){
                    int a = tempNum % 10;
                    tempNum = tempNum / 10;
                    newNum+= a * a;
                }
                System.out.println(newNum);
                if(newNum == 1){
                    return true;
                }
                mapResult.add(numNow);
                numNow = newNum;
            }
        }
    }

    public static void main(String[] args) {
        Solution s= new Solution();
        System.out.println(s.isHappy(7));
    }
}
