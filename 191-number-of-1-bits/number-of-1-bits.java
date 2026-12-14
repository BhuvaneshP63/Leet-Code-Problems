class Solution {
    public int hammingWeight(int n) {
        boolean isTrue = n > 0 && ((n&(n-1)) == 0);
        if(n == 1 || isTrue){
            return 1;
        }
        int count = 0;
        while(n != 0){
            count = count + (n % 2);
            n = n/2;
        }
        return count;
    }  
    
}