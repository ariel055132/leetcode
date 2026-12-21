package Simulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q1844_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q1844 q1844 = new Q1844();
        String s = "a1c1e1";
        String expectResult = "abcdef";
        String actualResult = q1844.replaceDigits(s);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q1844 q1844 = new Q1844();
        String s = "a1b2c3d4e";
        String expectResult = "abbdcfdhe";
        String actualResult = q1844.replaceDigits(s);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
