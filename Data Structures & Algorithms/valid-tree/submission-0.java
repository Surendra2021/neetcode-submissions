class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> list = new ArrayList<>();

            for(int i=0;i<n;i++){
                list.add(new ArrayList<>()); // we need create n nodes of lists inside list nodes as pos 0 and its neighbors will be each list
            }

            for(int[] a:edges){
                list.get(a[0]).add(a[1]);
                list.get(a[1]).add(a[0]);
            }

            boolean[] visited = new boolean[n];
            
            
            if(dfs(list,0,-1,visited)==false){
                return false;
            }

            for(int i=0;i<n;i++){
                if(visited[i]==false){
                    return false;
                }
            }
            return true;

            
    }

    public boolean dfs(List<List<Integer>> list,int node,int parent,boolean[] visited){

        if(visited[node]==true){
            return false;
        }
        visited[node]=true;

        for(int a:list.get(node)){ //neihnors for 1 neigbors are both 0 and 4 so commpare with parent 0 and continue for that
              if(a==parent){
                continue;
              }

              if(dfs(list,a,node,visited)==false){
                return false;
              }
        }
        return true;
    }

}
