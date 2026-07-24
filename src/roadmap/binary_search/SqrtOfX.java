package roadmap.binary_search;

public class SqrtOfX {

    static class Solution {
        public int mySqrt1(int x) {
            // floor: lay phan nguyen
            return (int) Math.floor(Math.sqrt(x));
        }
        public int mySqrt(int x) {
            if(x ==1) return 1;
            int l = 0;
            int r = x / 2;
            while (l<= r){
                int mid = l + (r-l)/2;
                System.out.println(mid);
                if((long)mid * mid == x){
                    return mid;
                }
                if((long)mid *mid> x){
                    r = mid - 1;
                }else{
                    l = mid+ 1;
                }
            }


            return r;
        }

    }


    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.mySqrt(2147395599));
    }
}
