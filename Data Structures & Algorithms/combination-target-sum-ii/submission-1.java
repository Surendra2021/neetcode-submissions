class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates,target,0,0,result,new ArrayList<>());
        return result;
    }

    public void backtrack(int[] candidates,int target,int index,int sum,List<List<Integer>> result,List<Integer> current){

        if(sum==target){
            result.add(new ArrayList<>(current));
            return;
        }
        if(index>=candidates.length || sum>target){
            return;
        }
        current.add(candidates[index]);

        backtrack(candidates,target,index+1,sum+candidates[index],result,current);

        current.remove(current.size()-1);

        int next = index +1;
        while(next<candidates.length && candidates[index]==candidates[next]){
            next++;
        }
        backtrack(candidates,target,next,sum,result,current);
    }
}
