class Solution {
    public boolean isPowerOfFour(int n) {
        int cnum = n;
        while(cnum > 0 && cnum % 4 == 0){
            cnum /= 4;
        }
        return cnum == 1;
        
    }
}