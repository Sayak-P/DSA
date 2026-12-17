
class Solution {
    public int longestArithmetic(int[] nums) {
        // Your implementation goes here
    
        int n = nums.length;

        long[] diff = new long[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        int[] left = new int[n - 1];
        int[] right = new int[n - 1];

        // Consecutive equal differences ending at i
        for (int i = 0; i < n - 1; i++) {
            left[i] = 1;
            if (i > 0 && diff[i] == diff[i - 1]) {
                left[i] += left[i - 1];
            }
        }

        // Consecutive equal differences starting at i
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 1;
            if (i < n - 2 && diff[i] == diff[i + 1]) {
                right[i] += right[i + 1];
            }
        }

        int ans = 3;

        // Case 1: Replace an endpoint
        for (int i = 0; i < n - 1; i++) {
            int len = left[i] + 1;

            if (i + 1 < n - 1) {
                len = Math.max(len, right[i + 1] + 1);
            }

            if (i > 0 || i < n - 2) {
                ans = Math.max(ans, left[i] + 2);
            }

            ans = Math.max(ans, len);
        }

        // Case 2: Replace an element in the middle
        for (int i = 1; i < n - 1; i++) {
            long sum = (long) nums[i + 1] - nums[i - 1];

            if (sum % 2 != 0) {
                continue;
            }

            long d = sum / 2;

            int l = 0;
            int r = 0;

            if (i >= 2 && diff[i - 2] == d) {
                l = left[i - 2];
            }

            if (i + 1 < n - 1 && diff[i + 1] == d) {
                r = right[i + 1];
            }

            ans = Math.max(ans, l + r + 3);
        }

        return Math.min(ans, n);
    }
}
