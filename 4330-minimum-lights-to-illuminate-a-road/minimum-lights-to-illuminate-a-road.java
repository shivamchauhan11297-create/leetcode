class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = (int) Math.max(0L,
                        (long) i - lights[i]);

                int right = (int) Math.min(n - 1L,
                        (long) i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Mark visible positions
        boolean[] visible = new boolean[n];
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            visible[i] = active > 0;
        }

        // Step 3: Greedily cover invisible positions
        int count = 0;
        int i = 0;

        while (i < n) {
            if (visible[i]) {
                i++;
            } else {
                count++;

                int position = Math.min(i + 1, n - 1);

                for (int j = Math.max(0, position - 1);
                     j <= Math.min(n - 1, position + 1); j++) {
                    visible[j] = true;
                }

                i++;
            }
        }

        return count;
    }
}