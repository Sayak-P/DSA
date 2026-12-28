class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark the range lit by each working bulb
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n - 1, i + v) + 1]--;
            }
        }

        int active = 0;
        int count = 0;
        int coveredUntil = -1; // last position covered by new bulbs

        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active == 0 && i > coveredUntil) {
                count++;
                coveredUntil = i + 2; // bulb at i + 1 covers i..i+2
            }
        }

        return count;
    }
}