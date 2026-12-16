class Solution {
    public int countComponents(int n, int[][] edges) {


        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }

        for(int[] a:edges){
            list.get(a[0]).add(a[1]);
            list.get(a[1]).add(a[0]);
        }
        int count=0;
        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++){
            if(visited[i]==false){
                count++;
                dfs(list,i,visited);
            }
        }
        return count;
    }

    public boolean dfs(List<List<Integer>> list,int node,boolean[] visited){

        if(visited[node]==true){
            return false;
        }

        visited[node]=true;
        for(int a:list.get(node)){
            dfs(list,a,visited);
        }

        return true;
    }
}
