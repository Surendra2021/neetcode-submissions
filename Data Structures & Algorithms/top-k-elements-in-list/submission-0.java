class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<Map.Entry<Integer,Integer>> pq =
         new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
        for(Map.Entry<Integer,Integer> map2 : map.entrySet()){
            pq.offer(map2);
        }
        int[] arr = new int[k];
        for(int i=0;i<k;i++){
            arr[i] = pq.poll().getKey();
        }
        return arr;
    }
}
