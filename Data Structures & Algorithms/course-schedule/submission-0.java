class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            list.add(new ArrayList<>());
        }

        for(int[] a:prerequisites){
            list.get(a[0]).add(a[1]);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] inPath = new boolean[numCourses];

        for(int i=0;i<numCourses;i++){
            if(dfs(list,i,visited,inPath)==false){
                return false;
            }
        }
        return true;
    }

    public boolean dfs(List<List<Integer>> list,int node,boolean[] visited,boolean[] inPath){
        if(inPath[node]==true){
            return false;
        }
        if(visited[node]==true){
            return true;
        }
        
        inPath[node]=true;
        visited[node]=true;
        for(int neighbor:list.get(node)){
            if(dfs(list,neighbor,visited,inPath)==false){
                return false;
            }
        }

        inPath[node]=false;
        return true;
    }
}
