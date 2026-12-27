package Simulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q3894_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q3894 q3894 = new Q3894();
        int timer = 60;
        String expectResult = "Red";
        String actualResult = q3894.trafficSignal(timer);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q3894 q3894 = new Q3894();
        int timer = 5;
        String expectResult = "Invalid";
        String actualResult = q3894.trafficSignal(timer);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 3")
    void test3() {
        Q3894 q3894 = new Q3894();
        int timer = 0;
        String expectResult = "Green";
        String actualResult = q3894.trafficSignal(timer);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 4")
    void test4() {
        Q3894 q3894 = new Q3894();
        int timer = 30;
        String expectResult = "Orange";
        String actualResult = q3894.trafficSignal(timer);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 5")
    void test5() {
        Q3894 q3894 = new Q3894();
        int timer = 31;
        String expectResult = "Red";
        String actualResult = q3894.trafficSignal(timer);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
