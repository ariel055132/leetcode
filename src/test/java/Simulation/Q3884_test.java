package Simulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q3884_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q3884 q3884 = new Q3884();
        String s = "abcacbd";
        int expectResult = 1;
        int actualResult = q3884.firstMatchingIndex(s);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q3884 q3884 = new Q3884();
        String s = "abc";
        int expectResult = 1;
        int actualResult = q3884.firstMatchingIndex(s);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 3")
    void test3() {
        Q3884 q3884 = new Q3884();
        String s = "abcdab";
        int expectResult = -1;
        int actualResult = q3884.firstMatchingIndex(s);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 1 with two pointers")
    void test1_Index2() {
        Q3884 q3884 = new Q3884();
        String s = "abcacbd";
        int expectResult = 1;
        int actualResult = q3884.fistMatchingIndex2(s);
        Assertions.assertEquals(expectResult, actualResult);
    }


}
