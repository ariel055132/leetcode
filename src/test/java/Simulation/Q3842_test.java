package Simulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q3842_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q3842 q3842 = new Q3842();
        List<Integer> bulbs = Arrays.asList(10, 30, 20, 10);
        List<Integer> expectResult = Arrays.asList(20, 30);
        List<Integer> actualResult = q3842.toggleLightBulbs(bulbs);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q3842 q3842 = new Q3842();
        List<Integer> bulbs = Arrays.asList(100, 100);
        List<Integer> expectResult = new ArrayList<>();
        List<Integer> actualResult = q3842.toggleLightBulbs(bulbs);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
