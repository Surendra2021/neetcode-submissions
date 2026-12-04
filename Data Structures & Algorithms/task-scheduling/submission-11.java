class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] arr = new int[26];
        for(int i=0;i<tasks.length;i++){
            arr[tasks[i]-'A']++;
        }

        Arrays.sort(arr);

       PriorityQueue<Integer> qu = new PriorityQueue<>((a, b) -> b - a);
        for(int num:arr){
            if(num>0){
                qu.offer(num);
            }
        }
        int time=0;
        while(!qu.isEmpty()){
            int cycle = n+1;
            int tasksThisRound=0;
            List<Integer> list = new LinkedList<>();
            for(int i=0;i<cycle;i++){
                if(!qu.isEmpty()){
                    list.add(qu.poll());
                    tasksThisRound++;
                }
            }

            for(int ni:list){
                if(--ni>0){
                    qu.add(ni);
                }
            }
            time += qu.isEmpty() ? list.size() : cycle;

        }
        return time;
    }
}
