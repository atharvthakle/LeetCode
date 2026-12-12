class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        long abs1 = 0, abs2 = 0;

        for (int num : nums) {
            long x = num;

            if (x > max1) {
                max3 = max2;
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max3 = max2;
                max2 = x;
            } else if (x > max3) {
                max3 = x;
            }

            if (x < min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }

            long a = Math.abs(x);
            if (a > abs1) {
                abs2 = abs1;
                abs1 = a;
            } else if (a > abs2) {
                abs2 = a;
            }
        }

        long originalMax = Math.max(max1 * max2 * max3, min1 * min2 * max1);
        long replacementMax = 100000L * abs1 * abs2;

        return Math.max(originalMax, replacementMax);
    }
}
