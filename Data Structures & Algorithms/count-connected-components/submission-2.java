class Solution {
    public int countComponents(int n, int[][] edges) {
             List<List<Integer>> list = new ArrayList<>();
             int count=0;
             for(int i=0;i<n;i++){
                list.add(new ArrayList<>());
             }
             for(int[] a:edges){
                list.get(a[0]).add(a[1]);
                list.get(a[1]).add(a[0]);
             }

             boolean[] visited = new boolean[n];
             for(int i=0;i<n;i++){
                if(visited[i]==false){
                    count++;
                    dfs(list,visited,i);
                }
             }

             return count;
    }

    public void dfs(List<List<Integer>> list,boolean[] visited,int i){
        if(i<0 || visited[i]==true){
            return;
        }

        visited[i]=true;

        for(int a:list.get(i)){
            dfs(list,visited,a);
        }
    }
}
