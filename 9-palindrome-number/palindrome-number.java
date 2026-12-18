class Solution {
    public boolean isPalindrome(int x) {
        if( x < 0){
            return false;
        }
        int copy_x = x;
        int rev = 0;
        while(copy_x != 0){
            int digit = copy_x % 10;
            rev = (rev * 10) + digit;
            copy_x = copy_x / 10;
        }
        return rev == x;
    }
}