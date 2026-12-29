class Solution {
    public int fib(int n) {
        if(n == 0){
            return 0;
        }
       int a = 0;
       int b = 1;
       return fibo_helper(n,a,b); 
    }
    public int fibo_helper(int n,int a,int b){
        if(n == 0){
            return a;
        }
        return fibo_helper(n-1,b,a+b);
    }
}