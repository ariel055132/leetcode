package Simulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q1796_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q1796 q1796 = new Q1796();
        String s = "dfa12321afd";
        int expectResult = 2;
        int actualResult = q1796.secondHighest(s);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q1796 q1796 = new Q1796();
        String s = "abc1111";
        int expectResult = -1;
        int actualResult = q1796.secondHighest(s);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
