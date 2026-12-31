package HashTable;

import java.util.ArrayList;
import java.util.List;

public class Q2053 {
    /**
     * A distinct string is a string that is present only once in an array.
     * Given an array of strings arr, and an integer k, return the kth distinct string present in arr. If there are fewer than k distinct strings, return an empty string "".
     * Note that the strings are considered in the order in which they appear in the array.
     *
     * Brute Force Approach
     *
     * @param arr
     * @param k
     * @return
     */
    public String kthDistinct(String[] arr, int k) {
        List<String> distinctStr = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            String currentEle = arr[i];
            boolean isDistinct = true;
            // Looking for a duplicate
            // Compare it with every other element, i == j is skipped because a string always equals itself
            for (int j = 0; j < arr.length; j++) {
                if (i == j) {
                    continue;
                }
                if (arr[j].equals(currentEle)) {
                    isDistinct = false;
                    break;
                }
            }
            // If no duplicate was found, add it to distinctStr.
            // The outer loop runs left to light, so the list keeps the array order
            if (isDistinct) {
                distinctStr.add(currentEle);
            }
        }

        // Not enough distinct string, just return ""
        if (distinctStr.size() < k) {
            return "";
        }
        return distinctStr.get(k - 1);
    }
}
