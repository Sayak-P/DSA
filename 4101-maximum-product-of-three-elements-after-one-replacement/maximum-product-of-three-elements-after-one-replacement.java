
import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        long a = (long) nums[n-1] * nums[n-2] * 100000;
        long b = (long) nums[0] * nums[1] * 100000;
        long c = (long) nums[0] * nums[n-1] * -100000;

        return Math.max(a, Math.max(b, c));
    }
}
