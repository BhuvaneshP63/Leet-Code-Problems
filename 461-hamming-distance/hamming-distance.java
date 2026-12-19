class Solution {
    public int hammingDistance(int x, int y) {
        int z = x ^ y;
        int count = 0;
        while(z != 0){
            int digit = z % 2 ;
            if(digit == 1){
                count ++;
            } 
            z /= 2;
        }
        return count;
        
    }
}