class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates,target,0,0,result,new ArrayList<>());
        return result;
    }

    public void backtrack(int[] candidates,int target, int index, int sum,List<List<Integer>> result,List<Integer> current){
        if(sum==target){
            result.add(new ArrayList<>(current));
            return;
        }
        if(sum>target){
            return;
        }
        for(int i=index;i<candidates.length;i++){
            if(i>index && candidates[i]==candidates[i-1]){
                continue;
            }
            current.add(candidates[i]);
            backtrack(candidates,target,i+1,sum+candidates[i],result,current);
            current.remove(current.size()-1);
        }
    }
}
