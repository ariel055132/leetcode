package Simulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q3736_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q3736 q3736 = new Q3736();
        int[] nums = {2, 1, 3};
        int expectResult = 3;
        int actualResult = q3736.minMoves(nums);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q3736 q3736 = new Q3736();
        int[] nums = {4, 4, 5};
        int expectResult = 2;
        int actualResult = q3736.minMoves(nums);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
