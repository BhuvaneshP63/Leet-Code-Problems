/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

//find the bad version
/*algo(Binary search)
1.find mid(check isBadVersion)
2.if yes
search the left half including mid
3.else
search right half
4.loop until find the first bad version

example:
n = 5

st       end        mid      g/b
1         5          3        g
4         5          4        b
4         4          4        - loop stops

return st value 
*/ 
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        if(n == 1){
            return 1;
        }
        int st = 1;
        int end = n;
        int mid = 0;
        while(st < end){
            mid = st + (end - st) / 2;
            if((isBadVersion(mid)) == true) {
                end = mid;
            }else{
                st = mid + 1;
            }
        }
        return st;
    }
}