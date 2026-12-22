class Pair{
    int row;
    int col;

    Pair(int row, int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<Pair> q=new LinkedList<>();
        int[][] vis=new int[m][n];
        int cnt_fresh=0;

        for (int i=0;i<m;i++){
            for (int j=0;j<n;j++){
                if (grid[i][j]==2){
                    q.offer(new Pair(i,j));
                    vis[i][j]=1;
                }
                if (grid[i][j]==1) cnt_fresh++;
            }
        }
        if (cnt_fresh==0) return 0;
        
        int[] drow={-1,0,1,0};
        int[] dcol={0,1,0,-1};

        int res=0;
        while (!q.isEmpty()){
            res++;
            int s=q.size();
            for (int i=0;i<s;i++){
                int row=q.peek().row;
                int col=q.peek().col;
                q.poll();

                for (int j=0;j<4;j++){
                    int n_row=row+drow[j];
                    int n_col=col+dcol[j];
                    if (n_row>=0 && n_row<m && n_col>=0 && n_col<n && grid[n_row][n_col]==1 && vis[n_row][n_col]==0){
                        q.offer(new Pair(n_row,n_col));
                        vis[n_row][n_col]=1;
                        cnt_fresh--;
                    }
                }
            }
        }
        if (cnt_fresh==0) return res-1;
        else return -1;
    }
}