class Solution {
    public int countPyramids(int[][] grid) {
        int n=grid.length,m=grid[0].length;
        int[][] grid2 = new int[n][m];
        int ans=0;
        for(int i=0;i<n;i++) for(int j=0;j<m;j++) grid2[i][j]=grid[i][j];
        for(int i=n-2;i>=0;i--) for(int j=1;j<m-1;j++) if(grid[i][j]==1){
            grid[i][j] = 1+Math.min(grid[i+1][j],Math.min(grid[i+1][j-1],grid[i+1][j+1]));
            ans+=grid[i][j]-1;
        }
        for(int i=1;i<n;i++) for(int j=1;j<m-1;j++) if(grid2[i][j]==1){
            grid2[i][j] = 1+Math.min(grid2[i-1][j],Math.min(grid2[i-1][j-1],grid2[i-1][j+1]));
            ans+=grid2[i][j]-1;
        }
        
        return ans;
    }
}