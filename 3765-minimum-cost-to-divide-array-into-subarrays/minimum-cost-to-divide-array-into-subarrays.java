
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];
        long[] suffixCost = new long[n + 1];

        // Build prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // Build suffix sums
        for (int i = n - 1; i >= 0; i--) {
            suffixCost[i] = suffixCost[i + 1] + cost[i];
        }

        // DP
        long[] dp = new long[n + 1];

        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {

            dp[l] = Long.MAX_VALUE;

            for (int r = l; r < n; r++) {

                long numSum = prefixNums[r + 1];

                long costSum = prefixCost[r + 1]
                             - prefixCost[l];

                long currentCost =
                        numSum * costSum
                        + (long) k * suffixCost[l];

                dp[l] = Math.min(
                    dp[l],
                    currentCost + dp[r + 1]
                );
            }
        }

        return dp[0];
    }
}
