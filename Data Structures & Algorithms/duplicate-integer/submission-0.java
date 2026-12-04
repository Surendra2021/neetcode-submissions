class Solution {
    public boolean hasDuplicate(int[] nums) {
       HashSet<Integer> map = new HashSet<>();
       for(int i=0;i<nums.length;i++){
            map.add(nums[i]);
       }
       if(map.size()==nums.length){
            return false;
       } else{
            return true;
       }
    }
}
