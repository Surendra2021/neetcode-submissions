class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums,0,target,result,new ArrayList<>(),0);
        return result;
    }

    public void backtrack(int[] nums,int start,int target,List<List<Integer>> result,List<Integer> current,int sum){
       if(sum==target){
          result.add(new ArrayList<>(current));
          return;
       }
       if(sum>target){
        return;
       }
       
       for(int i=start;i<nums.length;i++){
         current.add(nums[i]);
         backtrack(nums,i,target,result,current,sum+nums[i]); // we do not skip index cause we can use same index values to get sum
         current.remove(current.size()-1);
       }

    }
}
