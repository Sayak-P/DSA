class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            if (u == v) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            for (int[] r : restrictions) {
                int x = find(r[0]);
                int y = find(r[1]);

                if ((x == u && y == v) || (x == v && y == u)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                parent[u] = v;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}