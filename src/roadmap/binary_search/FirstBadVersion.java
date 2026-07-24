package roadmap.binary_search;

public class FirstBadVersion {

    static class VersionControl {
        private final int badVersion;

        VersionControl(int badVersion) {
            this.badVersion = badVersion;
        }

        boolean isBadVersion(int version) {
            return version >= badVersion;
        }
    }
//You are given an API bool isBadVersion(version)
// which returns whether version is bad. Implement a function to find the first bad version.
// You should minimize the number of calls to the API.
    static class Solution extends VersionControl {

        Solution(int badVersion) {
            super(badVersion);
        }

        public int firstBadVersion(int n) {
            int l = 1;
            int r = n;
            int lastBadVersion = -1;
            while (l<=r){
                int mid = l + (r -l)/2 ;
                boolean isBadVersion = this.isBadVersion(mid);
                if(isBadVersion){
                    lastBadVersion = mid;
                    r = mid -1;
                }else{
                    l = mid + 1;
                }
            }


            return lastBadVersion;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution(4);

        int n = 5;

        System.out.println(solution.firstBadVersion(n));
        System.out.println("Expected: 4");
    }
}