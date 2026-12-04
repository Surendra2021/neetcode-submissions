class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prefix=1;
        int[] arr = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=prefix;
            prefix = prefix*nums[i];
        }
        int suffix =1;
        for(int j = nums.length-1;j>=0;j--){
            arr[j]=suffix*arr[j];
            suffix = suffix*nums[j];
        }
        return arr;

    }
}  
