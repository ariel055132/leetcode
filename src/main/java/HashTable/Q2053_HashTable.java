package HashTable;

import java.util.HashMap;
import java.util.Map;

public class Q2053_HashTable {
    /**
     * HashTable Approach
     *
     * Use a hashmap to store how many times each string appears, then traverse the original array again to find the kth distinct string
     *
     * @param arr
     * @param k
     * @return
     */
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        // Count the frequency of each string
        for (String ele : arr) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }
        // Find the kth string whose frequency is 1
        for (String ele : arr) {
            if (map.get(ele) == 1) k--;
            if (k == 0) return ele;
        }
        return "";
    }
}
