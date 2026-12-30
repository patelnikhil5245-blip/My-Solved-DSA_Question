class Solution {
    public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][]fl=new int [m][n];
        fl[0][0]=grid[0][0];
        for(int i=1;i<m;i++){
            fl[i][0]=fl[i-1][0]+grid[i][0];
        }
        for(int i=1;i<n;i++){
            fl[0][i]=fl[0][i-1]+grid[0][i];
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                fl[i][j]=grid[i][j]+Math.min(fl[i-1][j],fl[i][j-1]);
            }
        }
        return fl[m-1][n-1];
    }
}