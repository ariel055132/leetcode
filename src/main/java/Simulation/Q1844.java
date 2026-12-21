package Simulation;

public class Q1844 {
    /**
     * You are given a 0-indexed string s that has lowercase English letters in its even indices and digits in its odd indices.
     * You must perform an operation shift(c, x), where c is a character and x is a digit, that returns the xth character after c.
     * For example, shift('a', 5) = 'f' and shift('x', 0) = 'x'.
     * For every odd index i, you want to replace the digit s[i] with the result of the shift(s[i-1], s[i]) operation.
     * Return s after replacing all digits. It is guaranteed that shift(s[i-1], s[i]) will never exceed 'z'.
     *
     * Note that shift(c, x) is not a preloaded function, but an operation to be implemented as part of the solution.
     *
     * @param s
     * @return
     */
    public String replaceDigits(String s) {
        // Java strings are immutable, so edit a char array instead
        char[] array = s.toCharArray();
        // visit only the odd indices (digits)
        for (int i = 1; i < array.length; i += 2) {
            // The letter before the odd indices, convert it to number with ASCII
            int asciiCode = (int) array[i - 1];
            // letter code + digit value
            array[i] = (char) (asciiCode + (array[i] - '0'));
        }
        return new String(array);
    }
}
