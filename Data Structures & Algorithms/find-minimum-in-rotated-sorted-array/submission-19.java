class Solution {
    public int findMin(int[] nums) {
        int start =0;
        int last = nums.length-1;
        if(nums[start]<=nums[last]){
            return nums[start];
        }
        while(start<=last){
            int mid = (start+last)/2;
            if (mid-1>-1 && mid+1<nums.length && nums[mid]<nums[mid-1] && nums[mid]<nums[mid+1]){
               return nums[mid];
            } else if (mid-1>-1 && mid+1<nums.length && nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1]) {
                return nums[mid+1];
            } else {
                start = mid+1;
                if(start == nums.length-1 && start-1 == 0){
                    return nums[start];
                } else if(start == nums.length-1){
                    start =0;
                    last = mid-1;
                }
            }
        }
        return nums[start];
    }
}
