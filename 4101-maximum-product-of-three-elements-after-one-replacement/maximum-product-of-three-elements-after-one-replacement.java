
import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        // Find the two largest absolute values
        long first = 0;
        long second = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val >= first) {
                second = first;
                first = val;
            } else if (val > second) {
                second = val;
            }
        }

        // Maximum product when replacement is included
        long answer = 100000L * first * second;

        // If n >= 4, we can replace an element
        // outside the selected three elements.
        if (n >= 4) {
            int[] arr = nums.clone();
            Arrays.sort(arr);

            long option1 = (long) arr[n - 1] * arr[n - 2] * arr[n - 3];

            long option2 = (long) arr[0] * arr[1] * arr[n - 1];

            answer = Math.max(answer, Math.max(option1, option2));
        }

        return answer;
    }
}
