class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int num:stones){
            maxHeap.offer(num);
        }
        while (maxHeap.size()>1) {
            int largest = maxHeap.poll();
            int smallest =0;
            if(!maxHeap.isEmpty()) {
                smallest = maxHeap.poll();
            }
            if(largest!=smallest && smallest!=0){
                maxHeap.offer(largest-smallest);
            }
        }
        return maxHeap.isEmpty() ? 0: maxHeap.poll();
    }
}
