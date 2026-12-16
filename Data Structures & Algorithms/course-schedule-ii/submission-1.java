class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            list.add(new ArrayList<>());
        }

        for(int[] a:prerequisites){
            list.get(a[0]).add(a[1]);
        }
        boolean[] inpath = new boolean[numCourses];
        boolean[] visited = new boolean[numCourses];
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            if(dfs(list,i,inpath,visited,result)==false){
                return new int[]{};
            }
        }
        int[] finall = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            finall[i]=result.get(i);
        }
        return finall;
    }

    public boolean dfs(List<List<Integer>> list , int node, boolean[] inpath, boolean[] visited,List<Integer> result){

        if(inpath[node]==true){
            return false;
        }
        if(visited[node]==true){
            return true;
        }

        visited[node]=true;
        inpath[node]=true;

        for(int a:list.get(node)){
            if(dfs(list,a,inpath,visited,result)==false){
                return false;
            }
        }

        inpath[node]=false;
        result.add(node);
        return true;
    }
}
