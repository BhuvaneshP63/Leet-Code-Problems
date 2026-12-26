class Solution {
    public String toHex(int num) {
        long cnum = num;
        if(cnum == 0)return "0";
        String hex = "0123456789abcdef";
        StringBuilder sb = new StringBuilder();
        if(cnum==-1){
            return "ffffffff";
        }
        if(cnum<0){
            cnum += 4294967296L;
        }
        while(cnum != 0){
            int rem = (int)(cnum % 16);
            sb.append(hex.charAt(rem));
            cnum = cnum/16;
        }
        String res = sb.reverse().toString();
        return res;
        
    }
}