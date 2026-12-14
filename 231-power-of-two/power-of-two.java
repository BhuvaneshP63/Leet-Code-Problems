class Solution {
    public boolean isPowerOfTwo(int n) {
       /* if(n == 0){
            return false;
        }
        long count = 0;
        for(long i = 1;i <= n;i = i * 2){
            if(n == i){
                count = i;
            }
        }
        return count == n; */
        return n > 0 && (n & (n-1)) == 0 ;
    }
}