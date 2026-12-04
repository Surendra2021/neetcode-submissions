class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        for(int start =0;start<nums.length;start++){
            int mid = start +1;
            int last = nums.length-1;
            if (start != 0 && nums[start] == nums[start - 1]) continue;
            while(mid<last){
                if(nums[start]+nums[mid]+nums[last]==0){
                    List<Integer> ans = Arrays.asList(nums[start],nums[mid],nums[last]);
                    list.add(ans);
                    last--;
                    mid++;
                    while(mid<last && nums[last]==nums[last+1]){
                        last--;
                    }
                    while(mid<last && nums[mid]==nums[mid-1]){
                        mid++;
                    }
                } else if(nums[start]+nums[mid]+nums[last]>0){
                    last--;
                } else {
                    mid++;
                }
            
                
            }
        }
        return list;
    }
}
