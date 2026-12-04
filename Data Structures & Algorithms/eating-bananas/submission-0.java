class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start =0;
        int last = Arrays.stream(piles).max().getAsInt();
        

        while(start<=last){
            int time=0;
            int mid = (last+start)/2;
            for(int i =0;i<piles.length;i++){
                time += Math.ceil((double) piles[i]/mid);
            }
            if(time<=h){
                last=mid-1;
            } else{
                start=mid+1;
            }
        }
        return start;
    }
}
