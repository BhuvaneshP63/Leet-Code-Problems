class Solution {
    public boolean checkOnesSegment(String s) {
        int size = s.length();
        if(size < 2){
            return true;
        }
        for(int i = 1 ; i < size ; i ++){
            if(s.charAt(i-1) == '0' && s.charAt(i) == '1'){
                return false;
            }
        }return true;
    }
}