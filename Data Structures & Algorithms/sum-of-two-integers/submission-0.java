class Solution {
    public int getSum(int a, int b) {
        // Loop until there is no carry left
        while (b != 0) {
            // 1. Find the carry bits where both bits are 1
            int carry = a & b;

            // 2. Sum the bits where they are different (XOR addition)
            a = a ^ b;

            // 3. Shift the carry to the left to add it in the next iteration
            b = carry << 1;
        }
        return a;
    }
}