class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int m = n - 1;

        int[] left = new int[m];
        int[] right = new int[m];

        left[0] = 1;
        for (int i = 1; i < m; i++) {
            left[i] = (nums[i + 1] - nums[i] == nums[i] - nums[i - 1])
                    ? left[i - 1] + 1 : 1;
        }

        right[m - 1] = 1;
        for (int i = m - 2; i >= 0; i--) {
            right[i] = (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1])
                    ? right[i + 1] + 1 : 1;
        }

        int ans = 3;

        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, left[i] + 1);

            if (i > 0 || i < m - 1) {
                ans = Math.max(ans, left[i] + 2);
            }
        }

        for (int i = 1; i < n - 1; i++) {
            long bridge = (long) nums[i + 1] - nums[i - 1];

            if (i >= 2) {
                long d = (long) nums[i - 1] - nums[i - 2];

                if (bridge == 2 * d) {
                    ans = Math.max(ans, left[i - 2] + 3);
                }
            }

            if (i + 2 < n) {
                long d = (long) nums[i + 2] - nums[i + 1];

                if (bridge == 2 * d) {
                    ans = Math.max(ans, right[i + 1] + 3);
                }
            }

            if (i >= 2 && i + 2 < n) {
                long leftDiff = (long) nums[i - 1] - nums[i - 2];
                long rightDiff = (long) nums[i + 2] - nums[i + 1];

                if (leftDiff == rightDiff && bridge == 2 * leftDiff) {
                    ans = Math.max(ans, left[i - 2] + right[i + 1] + 3);
                }
            }
        }

        return Math.min(ans, n);
    }
}
