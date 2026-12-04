class Twitter {
    
    public static class Tweet{
        int id;
        int time;
        Tweet(int id,int time){
            this.id=id;
            this.time=time;
        }
    }

    private Map<Integer,List<Tweet>> tweetMap; 
    private Map<Integer,HashSet<Integer>> followMap; 
    private int timestamp;

    public Twitter() {
        tweetMap = new HashMap<>();
        followMap = new HashMap<>();
        timestamp=0;
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId,new ArrayList<>());
        tweetMap.get(userId).add(new Tweet(tweetId,timestamp++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
       PriorityQueue<Tweet> maxHeap = new PriorityQueue<>(
            (a, b) -> b.time - a.time
        );

        Set<Integer> followees = new HashSet<>(followMap.getOrDefault(userId,new HashSet<>()));
        followees.add(userId);

        for(int id:followees){
            List<Tweet> tweets = tweetMap.getOrDefault(id,new ArrayList<>());
            for(Tweet t:tweets){
                maxHeap.offer(t);
            }
        }
        List<Integer> res = new ArrayList<>();
        int count = 0;
        while(!maxHeap.isEmpty() && count<10){
            res.add(maxHeap.poll().id);
            count++;
        }
        return res;

    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId==followeeId) return;
        followMap.putIfAbsent(followerId,new HashSet<>());
        followMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followerId==followeeId) return;
        followMap.getOrDefault(followerId, new HashSet<>()).remove(followeeId);
    }
}
