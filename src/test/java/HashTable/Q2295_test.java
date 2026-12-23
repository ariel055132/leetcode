package HashTable;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q2295_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q2295 q2295 = new Q2295();
        int[] nums = {1, 2, 4, 6};
        int[][] operations = {{1, 3}, {4, 7}, {6, 1}};
        int[] expectResult = {3, 2, 7, 1};
        int[] actualResult = q2295.arrayChange(nums, operations);
        Assertions.assertArrayEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q2295 q2295 = new Q2295();
        int[] nums = {1, 2};
        int[][] operations = {{1, 3}, {2, 1}, {3, 2}};
        int[] expectResult = {2, 1};
        int[] actualResult = q2295.arrayChange(nums, operations);
        Assertions.assertArrayEquals(expectResult, actualResult);
    }
}
