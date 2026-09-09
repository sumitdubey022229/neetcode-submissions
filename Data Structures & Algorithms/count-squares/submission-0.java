class CountSquares {
    Map<Point, Integer> points;
    int countM = 0;
    List<Set<Point>> squares = new ArrayList<>();

    public CountSquares() {
        this.points = new HashMap<>();
    }

    public void add(int[] point) {
        Point p = new Point(point[0], point[1]);
        points.put(p, points.getOrDefault(p, 0) + 1);
        // System.out.println(points);
    }

    public int count(int[] point) {
        // System.out.println(" count request ---------  " + countM);

        this.countM = 0;
        squares.clear();
        ArrayList<Point> curr = new ArrayList<>();
        Point p = new Point(point[0], point[1]);
        curr.add(p);
        helper(curr, 1);
        // System.out.println(" found squares total  " + countM);

        return this.countM;
    }

    public void helper(List<Point> curr, int value) {
        if (curr.size() == 4) {

            // System.out.println(" found square  " + curr + "  value --- " + value + " hash -> " + squares);
            Set<Point> set = new HashSet<Point>(curr);
            if (!Point.checkDupilcates(squares, set)) {
                squares.add(set);
                this.countM += value;
            }
            return;
        }
        if (curr.size() == 1) {
            for (Map.Entry<Point, Integer> entry : points.entrySet()) {
                Point p = entry.getKey();
                int val = entry.getValue();
                if (p.equals(curr.get(0))) continue; 
                if (curr.get(0).onX(p) || curr.get(0).onY(p)) {
                    value *= val;
                    curr.add(p);
                    // System.out.println(" point picked  " + p + "  value --- " + val);
                    helper(curr, value);
                    curr.remove(p);
                    value /= val;
                }
            }
        } else {
            Point p1 = curr.get(0);
            Point p2 = curr.get(1);
            boolean x = p1.onX(p2);
            int size = p1.diff(p2);

            if (x) {
                Point newPoint1 = new Point(p1.x, p1.y + size);
                Point newPoint2 = new Point(p2.x, p2.y + size);
                helper2(newPoint1, newPoint2, curr, value);

                newPoint1 = new Point(p1.x, p1.y - size);
                newPoint2 = new Point(p2.x, p2.y - size);

                helper2(newPoint1, newPoint2, curr, value);

            } else {

                Point newPoint1 = new Point(p1.x + size, p1.y);
                Point newPoint2 = new Point(p2.x + size, p2.y);
                helper2(newPoint1, newPoint2, curr, value);
                newPoint1 = new Point(p1.x - size, p1.y);
                newPoint2 = new Point(p2.x - size, p2.y);
                helper2(newPoint1, newPoint2, curr, value);

            }
        }

    }

    public void helper2(Point newPoint1, Point newPoint2, List<Point> curr, int value) {
        if (newPoint1.valid() && newPoint2.valid() && points.containsKey(newPoint1)
                && points.containsKey(newPoint2)) {
            value *= points.get(newPoint1);
            value *= points.get(newPoint2);
            curr.add(newPoint1);
            curr.add(newPoint2);
            helper(curr, value);
            curr.remove(newPoint1);
            curr.remove(newPoint2);
            value /= points.get(newPoint1);
            value /= points.get(newPoint2);
        }
    }

    class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return " [ " + x + ", " + y + " ]";
        }

        @Override
        public boolean equals(Object p) {
            if (p != null) {
                Point p2 = (Point) p;
                return this.x == p2.x && this.y == p2.y;
            }
            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        public boolean onX(Point p2) {
            return Math.abs(this.y - p2.y) == 0;
        }

        public boolean onY(Point p2) {
            return Math.abs(this.x - p2.x) == 0;
        }

        public boolean valid() {
            return this.x >= 0 && this.y >= 0;
        }

        public int diff(Point p2) {
            return Math.abs(this.x - p2.x) + Math.abs(this.y - p2.y);
        }

        public static boolean checkDupilcates(List<Set<Point>> squares, Set<Point> curr) {

            for (Set<Point> list : squares) {
                int count = 0;
                for (Point p : curr) {
                    if (list.contains(p))
                        count++;
                }
                if (count == 4)
                    return true;
            }
            return false;

        }
    }
}
