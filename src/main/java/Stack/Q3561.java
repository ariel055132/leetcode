package Stack;

import java.util.Stack;

public class Q3561 {
    /**
     * You are given a string s consisting of lowercase English letters.
     * You must repeatedly perform the following operation while the string s has at least two consecutive characters:
     * - Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
     * - Shift the remaining characters to the left to fill the gap.
     *
     * Return the resulting string after no more operations can be performed.
     * Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.
     *
     * Scan the string, find the leftmost pair of adjacent letters that are next to each other in the alphabet (like a/b or b/a, and also a/z because the alphabet wraps around), and delete that pair. Keep doing this until no such pair is left.
     * Simulating this directly means rescanning the string after every removal, which is O(n²). The stack gets it down to one pass.
     *
     * Why a stack works
     *
     * Go through the characters from left to right. The stack holds the part of the string you've already processed, fully reduced, so no two neighbours inside the stack can be removed.
     *
     * When a new character c arrives, the only new pair it can create is with the stack's top: (top, c).
     * - Nothing in the stack can be removed, so (top, c) is the leftmost removable pair. Removing it right away matches the rule.
     * - After the pop, the new top becomes neighbours with whatever character comes next. That chain reaction is handled on the next loop step without any extra code.
     *
     * @param s String
     * @return
     */
    public String resultingString(String s) {
        // If string is empty, return ""
        if (s.isBlank()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Stack<Character> stk = new Stack<>();
        for (char c : s.toCharArray()) {
            // If the stack is non-empty and its top forms a removable pair with c, pop the top and discard c
            // Math.abs(c - stk.peek) == 1: ordinary neighbors such as 'c' and 'd'
            // Math.abs(c - stk.peek) == 25: circular neighbors such as 'a' and 'z'
            if (!stk.isEmpty() && (Math.abs(c - stk.peek()) == 1 || Math.abs(c - stk.peek()) == 25) ) {
                stk.pop();
            } else {
                // Otherwise, push c
                stk.push(c);
            }
        }
        for (char ch : stk) {
            sb.append(ch);
        }
        return sb.toString();
    }
}
