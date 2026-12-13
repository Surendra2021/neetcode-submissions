class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            list.add(new ArrayList<>());
        }

        for(int[] a:prerequisites){
            list.get(a[0]).add(a[1]);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] inPath = new boolean[numCourses];
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            if(dfs(list,i,visited,inPath,result)==false){
                 return new int[]{};
            }
        }
        int[] reserve = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            reserve[i]=result.get(i);
        }
        return reserve;
    }

    public boolean dfs(List<List<Integer>> list,int node,boolean[] visited,boolean[] inPath,List<Integer> result){
        if(inPath[node]==true){
            return false;
        }
        if(visited[node]==true){
            return true;
        }
        
        inPath[node]=true;
        visited[node]=true;
        for(int neighbor:list.get(node)){
            if(dfs(list,neighbor,visited,inPath,result)==false){
                return false;
            }
        }

        inPath[node]=false;
        result.add(node);
        return true;
    }

}
