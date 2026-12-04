class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod=1;
        int count=0;
        boolean hasZero = false;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                hasZero =true;
                 count++;
            } else{
                 prod = nums[i]*prod;
            }
           
        }
        if(count>1){
            prod=0;
        }
        for(int i=0;i<nums.length;i++){
            if(hasZero){
                if(nums[i]!=0){
                     nums[i]=0;
                }
                else{
                    nums[i]=prod;
                }
               
            } else{
                nums[i]=prod/nums[i];
            }
            
        }
        return nums;
    }
}  
