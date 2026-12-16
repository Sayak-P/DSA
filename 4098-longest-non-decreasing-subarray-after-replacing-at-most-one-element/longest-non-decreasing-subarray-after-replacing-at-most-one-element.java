class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];   // run length ending at i
        int[] right = new int[n];  // run length starting at i

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = nums[i] >= nums[i - 1] ? left[i - 1] + 1 : 1;
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = nums[i] <= nums[i + 1] ? right[i + 1] + 1 : 1;
        }

        int ans = 1;
        for (int i = 0; i < n; i++) {
            // extend the left run by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // extend the right run by replacing nums[i]
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // join both runs
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return ans;
    }
}