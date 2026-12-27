class Solution {
    public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int[] skipFirst = Arrays.copyOfRange(nums, 1, nums.length);    
        int[] skipLast = Arrays.copyOfRange(nums, 0, nums.length - 1);
        return Math.max(rob2(skipFirst),rob2(skipLast));
    }
    public int rob2(int[] nums) {
        if(nums.length==0)return 0;

        for(int i=1;i<nums.length;i++){
            if(i==1){
                nums[i]=Math.max(nums[i],nums[i-1]);
            } else {
                nums[i]=Math.max(nums[i]+nums[i-2],nums[i-1]);
            }
        }
        return nums[nums.length-1];
    }
}


