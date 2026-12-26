package Simulation;

public class Q1961 {
    /**
     * Given a string s and an array of strings words, determine whether s is a prefix string of words.
     * A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.
     * Return true if s is a prefix string of words, or false otherwise.
     *
     * Compare each word directly against the corresponding position in s without constructing a new string
     *
     * @param s
     * @param words
     * @return
     */
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;
        for (String word : words) {
            // Check whether the current word matches
            if (!s.startsWith(word, index)) {
                return false;
            }
            // Move to the next unmatched character
            index += word.length();

            // The entire string has been matched
            if (index == s.length()) {
                return true;
            }
        }
        return false;
    }
}
