package PrefixSum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q2256_test {
    @Test
    @DisplayName("Test 1 (Brute Force)")
    void test1() {
        Q2256 q2256 = new Q2256();
        int[] nums = {2, 5, 3, 9, 5, 3};
        int expectResult = 3;
        int actualResult = q2256.minimumAverageDifference(nums);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2 (Brute Force)")
    void test2() {
        Q2256 q2256 = new Q2256();
        int[] nums = {0};
        int expectResult = 0;
        int actualResult = q2256.minimumAverageDifference(nums);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
