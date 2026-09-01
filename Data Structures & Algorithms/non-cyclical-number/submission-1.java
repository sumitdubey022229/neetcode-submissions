class Solution {
    Set<Integer> cycle = new HashSet<>();
    public boolean isHappy(int n) {
        if(n==1)
            return true;

        if(cycle.contains(n))
            return false;
        cycle.add(n);
        String num = n + "";
        int sum = 0;
        for (int i = 0; i < num.length(); i++) {
            sum += Math.pow(Integer.parseInt(num.substring(i, i + 1)), 2);
        }
        return isHappy(sum);
    }
}
