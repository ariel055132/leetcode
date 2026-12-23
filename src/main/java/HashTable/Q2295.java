package HashTable;

import java.util.HashMap;
import java.util.Map;

public class Q2295 {
    /**
     * You are given a 0-indexed array nums that consists of n distinct positive integers.
     * Apply m operations to this array, where in the ith operation you replace the number operations[i][0] with operations[i][1].
     *
     * It is guaranteed that in the ith operation:
     * operations[i][0] exists in nums.
     * operations[i][1] does not exist in nums.
     *
     * Return the array obtained after applying all the operations.
     *
     * @param nums
     * @param operations
     * @return
     */
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Key: Current value
        // Value: Array Index
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < operations.length; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];
            // Find the index of the old value
            Integer pos = map.get(oldValue);
            // If index is null, do nothing
            // Otherwise, do the following
            if (pos != null) {
                // Update the array
                nums[pos] = newValue;
                // Remove the old mapping
                map.remove(oldValue);
                // Insert the new mapping using the same index
                map.put(newValue, pos);
            }
        }
        return nums;
    }
}
