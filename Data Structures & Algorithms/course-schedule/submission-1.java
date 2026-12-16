class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            list.add(new ArrayList<>());
        }

        for(int[] a: prerequisites){
             list.get(a[0]).add(a[1]);        
        }
        boolean[] visited = new boolean[numCourses];
        boolean[] inpath = new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
           if(dfs(list,i,visited,inpath)==false){
            return false;
           }

        }
        return true;
    }

    public boolean dfs(List<List<Integer>> list,int node,boolean[] visited,boolean[] inpath){
        if(inpath[node]==true){
            return false;
        }
        if(visited[node]==true){
            return true;
        }
        visited[node]=true;
        inpath[node]=true;
        for(int a:list.get(node)){
            if(dfs(list,a,visited,inpath)==false){
                return false;
            }
        }

        inpath[node]=false;
        return true;
        
    }
}
