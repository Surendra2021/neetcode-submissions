class Solution {
    
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums,target,0,0,new ArrayList<>(),result);
        return result;
    }

    public void backtrack(int[] nums,int target,int index,int sum,List<Integer> current,List<List<Integer>> result){

        if(sum==target){
            result.add(new ArrayList<>(current));
            return;
        }
        if(index==nums.length || sum>target){
            return;
        }
        current.add(nums[index]);
        backtrack(nums,target,index,sum+nums[index],current,result);
        current.remove(current.size()-1);
        backtrack(nums,target,index+1,sum,current,result);
    }
}
