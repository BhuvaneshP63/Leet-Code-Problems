import java.util.*;
class Solution {
    public static String solve(int n){
        if(n == 1){
            return "1";
        }
        String num = "1";
        for(int i = 1 ; i < n ; i ++){
            String res = "";
            int count = 1;
            for(int j = 0 ; j < num.length() ; j ++){
                if(j+1 < num.length() && num.charAt(j) == num.charAt(j+1)){
                    count ++;
                }else{
                    res = res + count + num.charAt(j);
                    count = 1;
                }
            }
            num = res;
        }
        return num;
    }
    public String countAndSay(int n) {
       return solve(n);
    }
}