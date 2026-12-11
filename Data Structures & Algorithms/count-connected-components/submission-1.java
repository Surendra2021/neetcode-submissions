class Solution {
    public int countComponents(int n, int[][] edges) {
            List<List<Integer>> list = new ArrayList<>();

            for(int i=0;i<n;i++){
                list.add(new ArrayList<>()); // we need create n nodes of lists inside list nodes as pos 0 and its neighbors will be each list
            }

            for(int[] a:edges){
                list.get(a[0]).add(a[1]);
                list.get(a[1]).add(a[0]);
            }

            boolean[] visited = new boolean[n];
            int count=0;
            for(int i=0;i<n;i++){
                if(visited[i]==false){
                    count++;
                    dfs(list,i,visited);
                }
            }
            return count;
    }

    public void dfs(List<List<Integer>> list,int node,boolean[] visited){

        if(visited[node]==true){
            return;
        }
        visited[node]=true;

        for(int a:list.get(node)){ //neihnors
              dfs(list,a,visited);
        }
    }
}
