class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] memo = new Boolean[41][41][2001];
        return dfs(s1, s2, 0, 0, 1000, memo);
    }

    // diff - 1000 > 0: s1 is ahead; diff - 1000 < 0: s2 is ahead
    private boolean dfs(String s1, String s2, int i, int j,
                        int diff, Boolean[][][] memo) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }
        if (memo[i][j][diff] != null) {
            return memo[i][j][diff];
        }

        boolean ans = false;

        // Read digits from s1 only if it isn't already ahead
        if (diff <= 1000) {
            int num = 0;
            for (int k = i; !ans && k < s1.length()
                    && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                ans = dfs(s1, s2, k + 1, j, diff + num, memo);
            }
        }

        // Read digits from s2 only if it isn't already ahead
        if (diff >= 1000) {
            int num = 0;
            for (int k = j; !ans && k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                ans = dfs(s1, s2, i, k + 1, diff - num, memo);
            }
        }

        // Both even: the next letters must match
        if (!ans && diff == 1000
                && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {
            ans = dfs(s1, s2, i + 1, j + 1, diff, memo);
        }

        // s1 is ahead: a letter of s2 fills one wildcard
        if (!ans && diff > 1000 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {
            ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
        }

        // s2 is ahead: a letter of s1 fills one wildcard
        if (!ans && diff < 1000 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {
            ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
        }

        return memo[i][j][diff] = ans;
    }
}