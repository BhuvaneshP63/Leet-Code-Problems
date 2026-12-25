class Solution {
    public boolean isPowerOfThree(int n) {
        if(n <= 0){
            return false;
        }
        int x = n;
        boolean res = false;
        while(x % 3 == 0){
            x = x / 3;
        }
        if(x == 1){
            return true;
        }return false;
    }
}