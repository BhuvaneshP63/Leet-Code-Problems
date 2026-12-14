class Solution {
    public boolean isSameAfterReversals(int num) {
       /* int cnum = num;
        int sum = 0;
        for(int i = 1;i <= 2;i ++){
            sum = 0;
            while(cnum != 0){
            int temp = cnum % 10;
            sum = (sum*10) + temp;
            cnum = cnum / 10;
        }
        cnum = sum;
        }
        return num == sum; */
        return num == 0 || num % 10 != 0;
    }
}