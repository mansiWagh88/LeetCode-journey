class Solution {
    static int[] score;
    static int[] adj;
    static int[] deg;
    static int[] dp;
    static int[] sorted;
    static int dfs(int mask, int zero, int pos) {
        if (zero == 0) return 0;
        if (dp[mask] != -1) return dp[mask];
        int best = 0;
        for (int rem = zero; rem != 0; rem &= (rem - 1)) {
            int u = Integer.numberOfTrailingZeros(rem);
            int nextZero = zero ^ (1 << u);
            for (int m = adj[u]; m != 0; m &= (m - 1)) {
                int v = Integer.numberOfTrailingZeros(m);
                deg[v]--;
                if (deg[v] == 0) {
                    nextZero |= (1 << v);
                }
            }
            best = Math.max(best, pos * sorted[u] + dfs(mask | (1 << u), nextZero, pos + 1));
            for (int m = adj[u]; m != 0; m &= (m - 1)) {
                int v = Integer.numberOfTrailingZeros(m);
                deg[v]++;
            }
        }
        return dp[mask] = best;
    }
    public int maxProfit(int n, int[][] edges, int[] score) {
        this.score = score;
        adj = new int[n];
        deg = new int[n];
        sorted = new int[n];
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(score[a], score[b]));
        int[] p = new int[n];
        for (int i = 0; i < n; i++) {
            sorted[i] = score[order[i]];
            p[order[i]] = i;
        }
        int zero = (1 << n) - 1;
        boolean easy = true;
        for (int[] e : edges) {
            int u = p[e[0]];
            int v = p[e[1]];
            if (u >= v) {
                easy = false;
            }
            adj[u] |= (1 << v);
            deg[v]++;
            zero &= ~(1 << v);
        }
        if (easy) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += (i + 1) * sorted[i];
            }
            return sum;
        }
        dp = new int[1 << n];
        Arrays.fill(dp, -1);
        return dfs(0, zero, 1);
    }
}