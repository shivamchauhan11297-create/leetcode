
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] canReplace = new boolean[128][128];

        // Same characters are always allowed
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }

        // Store direct mappings only
        for (char[] pair : mappings) {
            canReplace[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible substring
        for (int i = 0; i <= n - m; i++) {

            boolean valid = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if (!canReplace[original][target]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return true;
            }
        }

        return false;
    }
}
