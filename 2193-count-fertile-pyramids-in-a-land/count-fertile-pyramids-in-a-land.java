
class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int answer = 0;

        // Count normal pyramids
        answer += count(grid, m, n, true);

        // Count inverse pyramids
        answer += count(grid, m, n, false);

        return answer;
    }

    private int count(int[][] grid, int m, int n, boolean normal) {

        int[][] dp = new int[m][n];
        int count = 0;

        if (normal) {

            // Process from bottom to top
            for (int r = m - 1; r >= 0; r--) {

                for (int c = 0; c < n; c++) {

                    if (grid[r][c] == 1) {

                        int left = (c > 0) ? dp[r + 1 < m ? r + 1 : r][c - 1] : 0;
                        int mid = (r + 1 < m) ? dp[r + 1][c] : 0;
                        int right = (c + 1 < n && r + 1 < m)
                                ? dp[r + 1][c + 1] : 0;

                        if (r + 1 < m && c > 0 && c + 1 < n) {
                            dp[r][c] = 1 + Math.min(left,
                                    Math.min(mid, right));
                        } else {
                            dp[r][c] = 1;
                        }

                        count += dp[r][c] - 1;
                    }
                }
            }

        } else {

            // Process from top to bottom
            for (int r = 0; r < m; r++) {

                for (int c = 0; c < n; c++) {

                    if (grid[r][c] == 1) {

                        int left = (c > 0 && r > 0)
                                ? dp[r - 1][c - 1] : 0;

                        int mid = (r > 0) ? dp[r - 1][c] : 0;

                        int right = (c + 1 < n && r > 0)
                                ? dp[r - 1][c + 1] : 0;

                        if (r > 0 && c > 0 && c + 1 < n) {
                            dp[r][c] = 1 + Math.min(left,
                                    Math.min(mid, right));
                        } else {
                            dp[r][c] = 1;
                        }

                        count += dp[r][c] - 1;
                    }
                }
            }
        }

        return count;
    }
}
