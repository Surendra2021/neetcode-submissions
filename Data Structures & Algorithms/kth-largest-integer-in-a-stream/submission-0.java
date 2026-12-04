class KthLargest {

    private PriorityQueue<Integer> qu;
    private int size=0;
    public KthLargest(int k, int[] nums) {
        size = k;
        qu = new PriorityQueue<>();
        for(int num:nums){
            add(num);
        }
    }
    
    public int add(int val) {
        qu.offer(val);
        if(qu.size()>size){
            qu.poll();
        } 
        return qu.peek();
    }
}
