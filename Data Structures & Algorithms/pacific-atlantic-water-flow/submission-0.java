class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();

        boolean[][] pacific = new boolean[heights.length][heights[0].length];
        boolean[][] atlantic = new boolean[heights.length][heights[0].length];

        for(int i=0;i<heights.length;i++){
            for(int j=0;j<heights[0].length;j++){
                if(i==0 || j==0){
                    dfs(heights,i,j,heights[i][j],pacific);
                }

                if(i==heights.length-1 || j==heights[0].length-1){
                    dfs(heights,i,j,heights[i][j],atlantic);
                }
            }
        }

        for(int i=0;i<heights.length;i++){
            for(int j=0;j<heights[0].length;j++){
                if(pacific[i][j]==true && atlantic[i][j]==true ){
                    result.add(new ArrayList(Arrays.asList(i,j)));
                }
            }
        }
        return result;
    }


    public void dfs(int[][] heights, int row, int col, int previousHeight, boolean[][] visited){

        if(row<0 || col<0 || row>=heights.length || col>=heights[0].length){
            return;
        }
        if(visited[row][col]==true || heights[row][col]<previousHeight){
            return;
        }
        visited[row][col] = true;

        dfs(heights,row+1,col,heights[row][col],visited);
        dfs(heights,row-1,col,heights[row][col],visited);
        dfs(heights,row,col-1,heights[row][col],visited);
        dfs(heights,row,col+1,heights[row][col],visited);


    }
}
