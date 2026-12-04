class Solution {
    public int maxArea(int[] heights) {
        int start =0;
        int last = heights.length-1;
        int max =0;
        int h =0;
        int l=0;

        while(start<last){
            h= Math.min(heights[start],heights[last]);
            l= last - start;
            max = Math.max(max,l*h);
            if(heights[start]<heights[last]){
                start++;
            } else{
                last--;
            }
        }
        return max;
    }
}
