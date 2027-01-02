package Simulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Q1796 {
    /**
     * Given an alphanumeric string s, return the second largest numerical digit that appears in s, or -1 if it does not exist.
     * An alphanumeric string is a string consisting of lowercase English letters and digits.
     *
     * @param s
     * @return
     */
    public int secondHighest(String s) {
        // Collect the unique digits with arraylist
        List<Integer> list = new ArrayList<>();
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch) && !list.contains(ch - '0')) {
                list.add(ch - '0');
            }
        }
        // Sort in ascending order. The largest digit ends up last and the second largest just before it
        Collections.sort(list);
        // With zeros or one distinct digit, no second largest, so it returns -1
        if (list.size() <= 1) {
            return -1;
        }
        // Return the answer
        return list.get(list.size() - 2);
    }
}
