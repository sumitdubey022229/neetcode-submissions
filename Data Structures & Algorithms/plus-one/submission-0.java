class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits; // No further carry needed
            }
            // If digit is 9, it wraps around to 0
            digits[i] = 0;
        }

        // If the loop finishes, all digits were 9 (e.g., [9, 9, 9] -> [0, 0, 0])
        // Need an extra leading 1: [1, 0, 0, 0]
        int[] result = new int[n + 1];
        result[0] = 1; // Default array elements in Java are already 0
        return result;
    }
}