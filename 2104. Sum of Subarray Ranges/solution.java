class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long result = 0;

        int[] stack = new int[n];
        int top;

        // Sum of subarray maximums
        top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] < nums[i])) {
                int mid = stack[top--];
                int left = top >= 0 ? stack[top] : -1;

                result += (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) stack[++top] = i;
        }

        // Sum of subarray minimums
        top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] > nums[i])) {
                int mid = stack[top--];
                int left = top >= 0 ? stack[top] : -1;

                result -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) stack[++top] = i;
        }

        return result;
    }
}
