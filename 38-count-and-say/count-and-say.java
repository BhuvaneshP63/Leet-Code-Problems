import java.util.*;
class Solution {
    public static String result(String s){
        StringBuilder res = new StringBuilder();
        int count = 1;
        for(int j = 0 ; j < s.length() ; j ++){
            if(j+1 < s.length() && s.charAt(j) == s.charAt(j+1)){
                count ++;
            }else{
                res.append(count).append(s.charAt(j));
                count = 1;
            }
        }
        return res.toString();
    }
    public static String solve(int n){
        if(n == 1){
            return "1";
        }
        String num = "1";
        for(int i = 1 ; i < n ; i ++){
            num = result(num);
        }
        return num;
    }
    public String countAndSay(int n) {
       return solve(n);
    }
}