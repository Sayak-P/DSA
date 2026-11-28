import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length, maxF = 0;
        long minP = Long.MAX_VALUE;

        for (int[] x : items) {
            maxF = Math.max(maxF, x[0]);
            minP = Math.min(minP, x[1]);
        }

        int[] freq = new int[maxF + 1];
        for (int[] x : items)
            freq[x[0]]++;

        int[] total = new int[maxF + 1];

        for (int i = 1; i <= maxF; i++) {
            if (freq[i] == 0) continue;
            for (int j = i; j <= maxF; j += i)
                total[i] += freq[j];
        }

        TreeMap<Integer, Long> map = new TreeMap<>();

        for (int[] x : items) {
            int p = x[1];
            int gifts = total[x[0]] - 1;

            if (gifts > 0 && p < 2 * minP)
                map.put(p, map.getOrDefault(p, 0L) + gifts);
        }

        long rem = budget, ans = 0;

        for (Map.Entry<Integer, Long> e : map.entrySet()) {
            int p = e.getKey();
            if (rem < p) break;

            long take = Math.min(rem / p, e.getValue());
            ans += take * 2;
            rem -= take * p;
        }

        ans += rem / minP;
        return (int) ans;
    }
}