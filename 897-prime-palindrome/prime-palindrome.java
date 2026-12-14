class Solution {
    boolean isPalindrome(int n){
            int sum = 0;
            int csum = n;
            while(csum !=0){
                int temp = csum % 10;
                sum = (sum * 10) + temp;
                csum /= 10;
            }
            return sum == n;
        }
        boolean isPrime(int n){
            for(int i = 2;i*i <=n ;i++){
                if(n % i == 0){
                    return false;
                }
            }return true;
        }
    public int primePalindrome(int n) {
        if(n<=2){
            return 2;
        }
        while(true){
            if((n>=12) && (n<=99)){
                n = 100;
            }
            if((n>=1000) && (n<=9999)){
                n = 10000;
            }
            if((n>=100000) && (n<=999999)){
                n = 1000000;
            }
            if((n>=10000000) && (n<=99999999)){
                n = 100000000;
            }
            if(isPalindrome(n) && isPrime(n)){
                break;
            }
            n++;
        }
        return n;
    }
}