class Solution {
    Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        memo = new Boolean[s1.length() + 1]
                        [s2.length() + 1][2000];

        return dfs(s1, s2, 0, 0, 1000);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        int offset = 1000;

        if (memo[i][j][diff] != null) {
            return memo[i][j][diff];
        }

        if (i == s1.length() && j == s2.length()) {
            return diff == offset;
        }

        // Read number from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length()
                    && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + s1.charAt(k) - '0';

                if (dfs(s1, s2, k + 1, j,
                        diff + num)) {
                    return memo[i][j][diff] = true;
                }
            }
        }

        // Read number from s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length()
                    && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + s2.charAt(k) - '0';

                if (dfs(s1, s2, i, k + 1,
                        diff - num)) {
                    return memo[i][j][diff] = true;
                }
            }
        }

        // Match literal characters
        if (diff == offset) {
            if (i < s1.length() && j < s2.length()
                    && Character.isLetter(s1.charAt(i))
                    && Character.isLetter(s2.charAt(j))
                    && s1.charAt(i) == s2.charAt(j)) {

                if (dfs(s1, s2, i + 1, j + 1, diff)) {
                    return memo[i][j][diff] = true;
                }
            }
        }

        // Consume a literal from s1
        if (diff < offset && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return memo[i][j][diff] = true;
            }
        }

        // Consume a literal from s2
        if (diff > offset && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return memo[i][j][diff] = true;
            }
        }

        return memo[i][j][diff] = false;
    }
}