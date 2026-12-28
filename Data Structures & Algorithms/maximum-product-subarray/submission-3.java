class Solution {
    public int maxProduct(int[] nums) {
        long[] max = new long[nums.length];
        long[] min = new long[nums.length];
        min[0]=nums[0];
        max[0]=nums[0];
        long maxbest = max[0];

        for(int i=1;i<nums.length;i++){

            max[i]=Math.max(nums[i],Math.max(min[i-1]*nums[i],max[i-1]*nums[i]));
            min[i]=Math.min(nums[i],Math.min(min[i-1]*nums[i],max[i-1]*nums[i]));
            maxbest = Math.max(maxbest,max[i]);
        }
        return (int) maxbest;
    }
}
