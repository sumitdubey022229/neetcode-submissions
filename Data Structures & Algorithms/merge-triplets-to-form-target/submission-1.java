class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        List<int[]> candidates = new ArrayList<>();
        boolean maxA=false,maxB=false,maxC = false;
        for (int[] trips : triplets) {
            if (trips[0] <= target[0] && trips[1] <= target[1] && trips[2] <= target[2]) {
                candidates.add(trips);
                if(trips[0]==target[0])
                    maxA = true;
                if(trips[1]==target[1])
                    maxB = true;
                if(trips[2]==target[2])
                    maxC = true;
            }
        }

        if(maxA&&maxB&&maxC)
            return true;
        return false;
    }
}
