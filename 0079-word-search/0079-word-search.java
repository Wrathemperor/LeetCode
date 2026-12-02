class Solution {
     int x []=new int[]{-1,1,0,0};
        int y[]=new int[]{0,0,-1,1};

    boolean valid(int x,int y, int m,int n){
        return x<m && y<n && y>=0 && x>=0;
    }

    boolean dfs(char board[][],int n,int m,int i,int j,int idx,String word){
        if(idx==word.length()) return true;

        if(!valid(i,j,n,m) || word.charAt(idx)!=board[i][j]) return false;

        char temp=board[i][j];
        board[i][j]='#';
        boolean found=false;
        for(int k=0;k<4;k++){
            int row=x[k]+i;
            int col=y[k]+j;

            if(dfs(board,n,m,row,col,idx+1,word)){
                found=true;
                break;
            }

        }
        board[i][j]=temp;
        return found;

       

    }


    public boolean exist(char[][] board, String word) {
        int n=board.length;
        int m=board[0].length;

        for(int i=0;i<n;i++)
        for(int j=0;j<m;j++)
        if(dfs(board,n,m,i,j,0,word)) return true;

        return false;

        
    }
}