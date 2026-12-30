package PrefixSum;

public class Q2256PrefixSum {
    /**
     * Prefix sum approach of Q2256
     * Precomputes prefix sum, so each right-hand sum takes one subtraction instead of an inner loop.
     *
     * @param nums
     * @return
     */
    public int minimumAverageDifference(int[] nums) {
        int result = 0;
        int minDifference = Integer.MAX_VALUE;
        // Build the prefix array
        long[] prefixNums = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            long leftSum = prefixNums[i + 1];
            long rightSum = prefixNums[nums.length] - prefixNums[i + 1];
            int leftAverage = (int) (leftSum / (i + 1));
            int rightAverage = i == nums.length - 1
                    ? 0
                    : (int) (rightSum / (nums.length - 1 - i));
            int diff = Math.abs(leftAverage - rightAverage);

            if (diff < minDifference) {
                minDifference = diff;
                result = i;
            }
        }

        return result;
    }
}
