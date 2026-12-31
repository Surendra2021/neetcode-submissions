class Solution {
    public int maxSubArray(int[] nums) {
        
        int sum =0;
        int start =0;
        int max = -450000;
        int newstart =0;
        int end=0;
        for(int i=0;i<nums.length;i++){
            if(sum==0)start = i;
            sum = sum+nums[i];
            if(sum>max){
                max = sum;
                newstart = start;
                end = i;
            }
            if(sum<0){
                sum =0;
            }
        }
        return max;
    }
}
