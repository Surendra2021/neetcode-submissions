class Solution {
    int[][] dir = {{0,1},{1,0},{-1,0},{0,-1}};
    public boolean exist(char[][] board, String word) {
    
         boolean[][] visited = new boolean[board.length][board[0].length];

         for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(dfs(board,word,i,j,0,visited)==true){
                    return true;
                }
            }
         }
         return false;
    }

    public boolean dfs(char[][] board,String word,int row,int col,int index,boolean[][] visited){

        if(row<0 || col<0 || row>=board.length || col>= board[0].length){
            return false;
        }

        if(visited[row][col]==true){
            return false;
        }

        if(board[row][col]!= word.charAt(index)){
            return false;
        }
        if(index == word.length()-1){
            return true;
        }

        visited[row][col]=true;

        for( int[] pos:dir){
            int nextrow = pos[0]+row;
            int nextcol = pos[1]+col;

            if(dfs(board,word,nextrow,nextcol,index+1,visited)==true){
                   visited[row][col]=false;
                    return true;
            }
        }

        visited[row][col]=false;
        return false;



        
    }
}
