package Simulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q1961_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q1961 q1961 = new Q1961();
        String s = "iloveleetcode";
        String[] words = {"i", "love", "leetcode", "apples"};
        boolean expectResult = true;
        boolean actualResult = q1961.isPrefixString(s, words);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q1961 q1961 = new Q1961();
        String s = "iloveleetcode";
        String[] words = {"apples", "i", "love", "leetcode"};
        boolean expectResult = false;
        boolean actualResult = q1961.isPrefixString(s, words);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
