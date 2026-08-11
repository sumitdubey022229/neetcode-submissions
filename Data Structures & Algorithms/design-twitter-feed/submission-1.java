class Twitter {
    int time;
    HashMap<Integer,List<int[]>> tweets;
    HashMap<Integer,Set<Integer>> followMap;

    public Twitter() {
        time = 0;
        tweets = new HashMap<Integer,List<int[]>>();
        followMap = new HashMap<Integer,Set<Integer>>();        
    }
    
    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<int[]>()).add(new int[]{this.time++, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<Integer>();
        PriorityQueue<int[]> pq = new PriorityQueue<int[]>((a,b) -> b[0]-a[0]);

        followMap.computeIfAbsent(userId, k -> new HashSet<Integer>()).add(userId);
        for(int followeeId : followMap.getOrDefault(userId, new HashSet<Integer>())){
            if(tweets.containsKey(followeeId)){
                int index = tweets.get(followeeId).size() - 1;
                int[] tweet = tweets.get(followeeId).get(index);
                pq.offer(new int[]{tweet[0], tweet[1],followeeId,index-1});
            }
        }

        while(!pq.isEmpty() && res.size() < 10){
            int[] top = pq.poll();
            res.add(top[1]);
            int followeeId = top[2];
            int index = top[3];
            if(index >= 0){
                int[] tweet = tweets.get(followeeId).get(index);
                pq.offer(new int[]{tweet[0], tweet[1],followeeId,index-1});
            }
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        followMap.computeIfAbsent(followerId, k -> new HashSet<Integer>()).add(followeeId); 
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followMap.containsKey(followerId) && followerId != followeeId){
            followMap.get(followerId).remove(Integer.valueOf(followeeId));
        } 
    }
            
}
