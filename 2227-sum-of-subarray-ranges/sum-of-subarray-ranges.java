class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;

        for (int i = 0; i < n; i++) {
            long leftMax = i + 1;
            long rightMax = n - i;
            long leftMin = i + 1;
            long rightMin = n - i;

            for (int j = i - 1; j >= 0; j--) {
                if (nums[j] > nums[i]) {
                    leftMax = i - j;
                    break;
                }
            }

            for (int j = i + 1; j < n; j++) {
                if (nums[j] >= nums[i]) {
                    rightMax = j - i;
                    break;
                }
            }

            for (int j = i - 1; j >= 0; j--) {
                if (nums[j] < nums[i]) {
                    leftMin = i - j;
                    break;
                }
            }

            for (int j = i + 1; j < n; j++) {
                if (nums[j] <= nums[i]) {
                    rightMin = j - i;
                    break;
                }
            }

            sumMax += (long) nums[i] * leftMax * rightMax;
            sumMin += (long) nums[i] * leftMin * rightMin;
        }

        return sumMax - sumMin;
    }
}