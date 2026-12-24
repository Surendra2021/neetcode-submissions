class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result =  new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        backtrack(nums,visited,result,new ArrayList<>());
        return result;
    }

    public void backtrack(int[] nums,boolean[] visited,List<List<Integer>> result,List<Integer> current){
        
        if(current.size()==nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visited[i]==true){
                continue;
            }
            current.add(nums[i]);
            visited[i]=true;
            backtrack(nums,visited,result,current);
            current.remove(current.size()-1);
            visited[i]=false;

        }
    }
}
