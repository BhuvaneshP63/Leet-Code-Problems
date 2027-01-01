import java.util.*;
class Solution {
    public static int nQueen(int noq){
        if(noq == 1){
            return 1;
        }
        if(noq < 4){
            return 0;
        }
        int[] qpos = new int[noq];
        Arrays.fill(qpos,-1);
        return n_queen_helper(qpos,noq,0);
    }
    private static int n_queen_helper(int[] qpos,int noq,int qno){
        int count = 0;
        if(qno == noq){
            return 1;
        }else{
            for(int pos = 0 ; pos < noq ; pos ++){
                if(isSafe(qpos,noq,qno,pos) == true){
                    qpos[qno] = pos;
                    count = count + n_queen_helper(qpos,noq,qno+1);
                    qpos[qno] = -1;
                }
            }
        }
        return count;
    }
    private static boolean isSafe(int[] qpos,int noq,int qno,int pos){
        int cc;
        int cr;
        //left diagonal
        for(cr = qno-1,cc = pos-1;cc >= 0 && cr >= 0;cc --,cr --){
            if(qpos[cr] == cc){
                return false;
            }
        }
        //right diagonal
        for(cr = qno-1,cc = pos+1;cr >= 0 && cc < noq;cr --,cc ++){
            if(qpos[cr] == cc){
                return false;
            }
        }
        //top
        for(cr = qno-1,cc = pos;cr >= 0;cr --){
            if(qpos[cr] == cc){
                return false;
            }
        }
        return true;
    }
    public int totalNQueens(int n) {
        return nQueen(n);
        
    }
}