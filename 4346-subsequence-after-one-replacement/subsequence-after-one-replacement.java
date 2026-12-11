class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        if (m > n) return false;

        // pre[i] = index in t where s[0..i-1] finishes (earliest)
        // n means it cannot be matched
        int[] pre = new int[m + 1];
        pre[0] = -1;
        int j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) j++;
            pre[i + 1] = j;
            if (j < n) j++;
        }

        // suf[i] = index in t where s[i..m-1] starts (latest)
        // -1 means it cannot be matched
        int[] suf = new int[m + 1];
        suf[m] = n;
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suf[i] = j;
            if (j >= 0) j--;
        }

        // try replacing s[i]
        for (int i = 0; i < m; i++) {
            if (suf[i + 1] - pre[i] >= 2) return true;
        }
        return false;
    }
}