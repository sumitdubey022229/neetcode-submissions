class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length, j = 0;
        int[] arr = new int[n];
        arr[j] = nums[0];

        for (int i = 1; i < n; i++) {
            if (arr[j] < nums[i]) arr[++j] = nums[i];
            else arr[binarySearch(arr, j, nums[i])] = nums[i];
        }

        return j + 1;
    }

    private int binarySearch(int[] arr, int j, int x) {
        int i = 0;
        while (i < j) {
            int mid = i + (j - i) / 2;
            if (arr[mid] < x) {
                i = mid + 1;
            } else {
                j = mid;
            }
        }
        return i;
    }
}