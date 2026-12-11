
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        // If s is already a subsequence of t
        int j = 0;
        for (int i = 0; i < m && j < n; i++) {
            if (s.charAt(j) == t.charAt(i)) {
                j++;
            }
        }

        if (j == n) return true;

        // left[i] = earliest position in t matching s[0...i]
        int[] left = new int[n];
        j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                left[i] = m + 1;
            } else {
                left[i] = j++;
            }
        }

        // right[i] = latest starting position matching s[i...n-1]
        int[] right = new int[n];
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j--;
            }
        }

        // Try replacing each index
        for (int i = 0; i < n; i++) {

            int prefixEnd = (i == 0) ? -1 : left[i - 1];
            int suffixStart = (i == n - 1) ? m : right[i + 1];

            // At least one position must remain for replacement
            if (prefixEnd + 1 < suffixStart) {
                return true;
            }
        }

        return false;
    }
}
