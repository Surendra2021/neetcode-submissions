class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int fresh=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                   q.offer(new int[]{i,j});
                } else if(grid[i][j]==1) {
                    fresh++;
                }
            }
        }
        int[][] dim = {{0,1},{1,0},{-1,0},{0,-1}};
        int minutes=0;
        while(q.isEmpty()==false && fresh>0){
            int size = q.size();
            for(int i=0;i<size;i++){
                    int[] a = q.poll();
                    for(int[] b:dim){
                        int newRow = a[0]+b[0];
                        int newCol = a[1]+b[1];

                        if(newRow>=0 && newCol>=0 && newRow<grid.length && newCol<grid[0].length){
                            if(grid[newRow][newCol]==1){
                                grid[newRow][newCol]=2;
                                q.offer(new int[]{newRow,newCol});
                                fresh--;
                            }
                        }
                    }
            }
            minutes++;
            

        }
        if(q.isEmpty()==true && fresh>0){
            return -1;
        }
        return minutes;
    }


    
}
