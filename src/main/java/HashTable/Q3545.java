package HashTable;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Q3545 {
    /**
     * You are given a string s consisting of lowercase English letters, and an integer k.
     * Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most k.
     * Return the minimum number of deletions required to achieve this.
     *
     * Greedy Approach
     * Getting rid of a distinct character means deleting every occurrence of it
     * Therefore, remove the least frequent ones first (in order to get the min number of deletion)
     *
     * @param s
     * @param k
     * @return
     */
    public int minDeletion(String s, int k) {
        int result = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        // Count each character's frequency in a HashMap.
        for (char ch : s.toCharArray()) {
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        // Put the frequencies in a min-heap, so poll() returns the smallest
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            pq.add(entry.getValue());
        }
        // If there are more than k distinct characters, remove the smallest count and add it to result
        while (pq.size() > k) {
            result += pq.poll();
        }
        return result;
    }
}
