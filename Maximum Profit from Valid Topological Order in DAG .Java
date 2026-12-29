class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            pre[edge[1]] |= (1 << edge[0]);
        }

        int size = 1 << n;
        int[] dp = new int[size];

        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 &&
                    (mask & pre[i]) == pre[i]) {

                    int nextMask = mask | (1 << i);

                    dp[nextMask] = Math.max(
                        dp[nextMask],
                        dp[mask] + score[i] * pos
                    );
                }
            }
        }

        return dp[size - 1];
    }
}
