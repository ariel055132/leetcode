package Simulation;

public class Q3884 {
    /**
     * You are given a string s of length n consisting of lowercase English letters.
     * Return the smallest index i such that s[i] == s[n - i - 1].
     * If no such index exists, return -1.
     *
     * Traverse the array, and find the first matching characters
     *
     * @param s
     * @return
     */
    public int firstMatchingIndex(String s) {
        int result = -1;
        for (int i = 0; i <= s.length() / 2; i++) {
            if (s.charAt(i) == s.charAt(s.length() - 1 - i)) {
                return i;
            }
        }
        return result;
    }

    /**
     * Traverse the string with two pointers
     *
     * @param s
     * @return
     */
    public int fistMatchingIndex2(String s) {
        int result = -1;
        int leftIndex = 0;
        int rightIndex = s.length() - 1;
        while (leftIndex <= rightIndex) {
            if (s.charAt(leftIndex) == s.charAt(rightIndex)) {
                return leftIndex;
            }
            leftIndex++;
            rightIndex--;
        }
        return result;
    }
}
