class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int fresh=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){

                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                } else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int minutes=0;
        int[][] pos={{0,1},{-1,0},{1,0},{0,-1}};

        while(q.isEmpty()==false && fresh>0){
            int size = q.size();

            for(int i=0;i<size;i++){
                int[] posOrange = q.poll();
                for(int[] a:pos){
                    int nextrow = a[0]+posOrange[0]; 
                    int nextCol = a[1]+posOrange[1];

                    if(nextrow>=0 && nextCol>=0 && nextrow < grid.length && nextCol<grid[0].length && grid[nextrow][nextCol]==1){
                        grid[nextrow][nextCol]=2;
                        fresh--;
                        q.offer(new int[]{nextrow,nextCol});
                    }
                }
            }
            minutes++;
        }
        if(fresh>0){
            return -1;
        }
        return minutes;


    }
}
