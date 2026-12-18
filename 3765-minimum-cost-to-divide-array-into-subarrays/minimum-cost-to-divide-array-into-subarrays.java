
class Solution {
    class LiChao {
        long[] x, m, b;
        boolean[] used;
        int n;

        LiChao(long[] x) {
            this.x = x;
            n = x.length;
            m = new long[4 * n];
            b = new long[4 * n];
            used = new boolean[4 * n];
        }

        long value(long m, long b, long x) {
            return m * x + b;
        }

        void add(long nm, long nb) {
            insert(1, 0, n - 1, nm, nb);
        }

        void insert(int node, int l, int r, long nm, long nb) {
            if (!used[node]) {
                m[node] = nm;
                b[node] = nb;
                used[node] = true;
                return;
            }

            int mid = (l + r) / 2;

            boolean left = value(nm, nb, x[l]) <
                           value(m[node], b[node], x[l]);

            boolean middle = value(nm, nb, x[mid]) <
                             value(m[node], b[node], x[mid]);

            if (middle) {
                long temp = m[node];
                m[node] = nm;
                nm = temp;

                temp = b[node];
                b[node] = nb;
                nb = temp;
            }

            if (l == r) return;

            if (left != middle)
                insert(node * 2, l, mid, nm, nb);
            else
                insert(node * 2 + 1, mid + 1, r, nm, nb);
        }

        long query(int idx) {
            return query(1, 0, n - 1, idx);
        }

        long query(int node, int l, int r, int idx) {
            long ans = used[node]
                    ? value(m[node], b[node], x[idx])
                    : Long.MAX_VALUE;

            if (l == r) return ans;

            int mid = (l + r) / 2;

            if (idx <= mid)
                return Math.min(ans,
                    query(node * 2, l, mid, idx));

            return Math.min(ans,
                query(node * 2 + 1, mid + 1, r, idx));
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] pn = new long[n + 1];
        long[] pc = new long[n + 1];

        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        java.util.Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int j = 1; j <= n; j++) {
            long[] curr = new long[n + 1];
            java.util.Arrays.fill(curr, INF);

            long[] x = new long[n - j + 1];

            for (int r = j; r <= n; r++) {
                x[r - j] = pn[r] + (long) k * j;
            }

            LiChao tree = new LiChao(x);

            for (int r = j; r <= n; r++) {
                int t = r - 1;

                if (prev[t] != INF) {
                    tree.add(-pc[t], prev[t]);
                }

                long best = tree.query(r - j);

                curr[r] = x[r - j] * pc[r] + best;
            }

            answer = Math.min(answer, curr[n]);
            prev = curr;
        }

        return answer;
    }
}
