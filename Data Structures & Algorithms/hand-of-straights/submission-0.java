class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        Arrays.sort(hand);

        List<ArrayList<Integer>> res = new ArrayList<>();

        boolean[] vis = new boolean[hand.length];

        for (int i = 0; i < hand.length;) {
            if (!vis[i]) {
                vis[i] = true;
                if (res.size() < 0) {
                    res.add(new ArrayList(Arrays.asList(hand[i])));
                    i++;
                } else {
                    boolean done = false;
                    for (ArrayList<Integer> r : res) {
                        if (r.size() < groupSize && r.get(r.size() - 1) + 1 == hand[i]) {
                            r.add(hand[i]);
                            i++;done = true;
                            break;
                        }
                    }
                    if(!done) {
                        res.add(new ArrayList(Arrays.asList(hand[i])));
                        i++;
                    }
                }
            } else {
                i++;
            }
        }

        for(ArrayList<Integer> re : res){
            if(re.size()!=groupSize)
                return false;
        }
        return true;
    }
}