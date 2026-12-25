package Simulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q319_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q319 q319 = new Q319();
        int n = 3;
        int expectResult = 1;
        int actualResult = q319.bulbSwitch(n);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q319 q319 = new Q319();
        int n = 0;
        int expectResult = 0;
        int actualResult = q319.bulbSwitch(n);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 3")
    void test3() {
        Q319 q319 = new Q319();
        int n = 1;
        int expectResult = 1;
        int actualResult = q319.bulbSwitch(n);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 4")
    void test4() {
        Q319 q319 = new Q319();
        int n = 10;
        int expectResult = 3;
        int actualResult = q319.bulbSwitch(n);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
