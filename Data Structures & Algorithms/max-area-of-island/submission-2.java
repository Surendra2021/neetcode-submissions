class Solution {
    int area=0;
    public int maxAreaOfIsland(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int maxArea=0;
        int max=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1){
                    area=0;
                    max = dfs(grid,i,j);
                    maxArea=Math.max(maxArea,max);
                }
            }
        }
        return maxArea;
    }

    public int dfs(int[][] grid,int row,int col){
     if(row<0 || col<0 || row>=grid.length || col>=grid[0].length || grid[row][col]==0){
        return 0;
     } 

     grid[row][col]=0;
     return 1+ dfs(grid,row-1,col) +
     dfs(grid,row+1,col) + 
     dfs(grid,row,col-1) +
     dfs(grid,row,col+1);
     
    }

}
