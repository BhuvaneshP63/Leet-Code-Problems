class Solution {
    public static List<List<String>> n_queen(int[][] qpos,int noq,List<List<String>> res){
        if(noq == 1){
            res.add(Arrays.asList("Q"));
            return res;
        }
        if(noq < 4){
           // return null;
            return res;
        }
        n_queen_helper(qpos,noq,0,res);
        return res;
    }
    private static boolean isSafe(int[][] qpos,int noq,int qno,int pos){
        //left diagonal
        int cc;int cr;
        for(cr = qno-1,cc = pos-1;cr >= 0 && cc >= 0;cr --,cc --){
            if(qpos[cr][cc] == 1){
                return false;
            }
        }
        //right diagonal
        for(cr = qno-1,cc = pos+1;cr >= 0 && cc < noq;cr --,cc ++){
            if(qpos[cr][cc] == 1){
                return false;
            }
        }
        //top
        for(cr = qno-1,cc = pos;cr >= 0;cr --){
            if(qpos[cr][cc] == 1){
                return false;
            }
        }
        return true;
    }
    private static void n_queen_helper(int[][] qpos,int noq,int qno,List<List<String>> res){
        if(noq == qno){
            List<String> board = new ArrayList<>();
            for(int row = 0 ; row < noq ; row ++){
                StringBuilder sb = new StringBuilder();
                for(int col = 0 ; col < noq ; col ++){
                    if(qpos[row][col] == 1){
                        sb.append("Q");
                    }else{
                        sb.append(".");
                    }
                }
                board.add(sb.toString());
            }
            res.add(board);
        }
        for(int pos = 0 ; pos < noq ; pos ++){
            if(isSafe(qpos,noq,qno,pos)){
                qpos[qno][pos] = 1;
                n_queen_helper(qpos,noq,qno+1,res);
                qpos[qno][pos] = 0;
            }
        }
        return;
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        int qpos[][] = new int[n][n];
        return n_queen(qpos,n,res);  
    }
}