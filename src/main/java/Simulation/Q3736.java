package Simulation;

public class Q3736 {
    /**
     * You are given an integer array nums.
     * In one move, you may increase the value of any single element nums[i] by 1.
     * Return the minimum total number of moves required so that all elements in nums become equal.
     *
     * 1. Scan nums to find max.
     * 2. Scan again, adding max - num to result for each element.
     * 3. Return result
     *
     * @param nums int[]
     * @return
     */
    public int minMoves(int[] nums) {
        int result = 0;
        int max = Integer.MIN_VALUE;
        for (int num : nums) {
            max = Math.max(max, num);
        }
        for (int num : nums) {
            result += (max - num);
        }

        return result;
    }
}
