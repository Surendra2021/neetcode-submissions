class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                   q.offer(new int[]{i,j});
                }
            }
        }
        int[][] dim = {{0,1},{1,0},{-1,0},{0,-1}};
        while(q.isEmpty()==false){
            int size = q.size();
            for(int i=0;i<size;i++){
                    int[] a = q.poll();
                    for(int[] b:dim){
                        int newRow = a[0]+b[0];
                        int newCol = a[1]+b[1];

                        if(newRow>=0 && newCol>=0 && newRow<grid.length && newCol<grid[0].length){
                            if(grid[newRow][newCol]==Integer.MAX_VALUE){
                                grid[newRow][newCol]=grid[a[0]][a[1]]+1;
                                q.offer(new int[]{newRow,newCol});
                            }
                        }
                    }
            }
        }
    }


    
}

