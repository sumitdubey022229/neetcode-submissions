class CountSquares {
    // x -> (y -> count of points at that (x, y))
    private final Map<Integer, Map<Integer, Integer>> cols = new HashMap<>();
    public CountSquares() {
        
    }
    
    
    public void add(int[] point) {
        int x = point[0], y = point[1];
        cols.computeIfAbsent(x, k -> new HashMap<>())
            .merge(y, 1, Integer::sum);
    }

    public int count(int[] point) {
        int x = point[0], y = point[1];
        Map<Integer, Integer> col = cols.get(x);
        if (col == null) return 0;

        int total = 0;
        for (Map.Entry<Integer, Integer> e : col.entrySet()) {
            int y2 = e.getKey();
            if (y2 == y) continue;              // need a distinct vertical partner
            int cntY2 = e.getValue();
            int d = y2 - y;                      // side length of the square

            for (int x2 : new int[]{x + d, x - d}) {   // square on either side
                Map<Integer, Integer> otherCol = cols.get(x2);
                if (otherCol == null) continue;
                Integer cntSameY = otherCol.get(y);
                Integer cntOtherY = otherCol.get(y2);
                if (cntSameY != null && cntOtherY != null) {
                    total += cntY2 * cntSameY * cntOtherY;
                }
            }
        }
        return total;
    }
}
