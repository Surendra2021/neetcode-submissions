class Solution {
    public boolean validTree(int n, int[][] edges) {
            List<List<Integer>> list = new ArrayList<>();

            for(int i=0;i<n;i++){
                list.add(new ArrayList<>());
            }

            boolean[] visited = new boolean[n];

            for(int[] a:edges){
                list.get(a[0]).add(a[1]);
                list.get(a[1]).add(a[0]);
            }

            if(dfs(list,visited,0,-1)==false){
                return false;
            }
            for(int i=0;i<n;i++){
                if(visited[i]==false){
                    return false;
                }
            }
            return true;
    }

    public boolean dfs(List<List<Integer>> list , boolean[] visited, int node, int parent){

        if(visited[node]==true){
            return false;
        }

        visited[node]=true;

        for(int a:list.get(node)){
            if(a==parent){
                continue;
            }
            if(dfs(list,visited,a,node)==false){
                return false;
            }
        }
        return true;
        
    }
}
