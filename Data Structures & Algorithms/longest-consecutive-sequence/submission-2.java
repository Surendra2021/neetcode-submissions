class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> map = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            map.add(nums[i]);
        }
        int max = 0;
        for(int i=0;i<nums.length;i++){
            
            if(!map.contains(nums[i]-1)){
                int count =1;
                int start = nums[i];
                while(map.contains(start+1)){
                   start = start+1;
                   count++;
                   
                   
                }
               max = Math.max(max,count);
            }
        }
        return max;
    }
}
