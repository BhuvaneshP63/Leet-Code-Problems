class Solution {
    public int reverse(int x) {
        int cnum = x;
        int res = 0;
        while(cnum != 0){
            int digit = cnum % 10;
            if(res > Integer.MAX_VALUE / 10 || res < Integer.MIN_VALUE / 10){
                return 0;
            }
            res = (res * 10) + digit;
            cnum = cnum / 10;
        }
        return res;
    }
}