package PrefixSum;

public class Q2256 {
    /**
     * You are given a 0-indexed integer array nums of length n.
     * The average difference of the index i is the absolute difference between the average of the first i + 1 elements of nums and the average of the last n - i - 1 elements. Both averages should be rounded down to the nearest integer.
     * Return the index with the minimum average difference. If there are multiple such indices, return the smallest one.
     * Note:
     * The absolute difference of two numbers is the absolute value of their difference.
     * The average of n elements is the sum of the n elements divided (integer division) by n.
     * The average of 0 elements is considered to be 0.
     *
     * Brute Force Solution to 2256. Minimum Average Difference
     *
     * @param nums
     * @return
     */
    public int minimumAverageDifference(int[] nums) {
        int result = 0;
        int minDifference = Integer.MAX_VALUE;
        long leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            // leftSum is running total, so each step only adds nums[i]
            leftSum += nums[i];
            // rightSum is recomputed from scratch for every i by looping over everything after it
            long rightSum = 0;
            for (int j = i + 1; j < nums.length; j++) {
                rightSum += nums[j];
            }
            // left side has i + 1 elements
            int leftAverage = (int) Math.floor(leftSum / (i + 1));
            // right side has n - 1 - i, last index return 0 to avoid divide by zero
            int rightAverage = i == nums.length - 1 ? 0 : (int) Math.floor(rightSum / (nums.length - 1 - i));
            int diff = Math.abs(leftAverage - rightAverage);

            if (diff < minDifference) {
                minDifference = diff;
                result = i;
            }
        }

        return result;
    }
}
