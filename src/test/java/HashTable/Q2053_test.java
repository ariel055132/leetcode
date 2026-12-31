package HashTable;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q2053_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q2053 q2053 = new Q2053();
        String[] arr = {"d", "b", "c", "b", "c", "a"};
        int k = 2;
        String expectResult = "a";
        String actualResult = q2053.kthDistinct(arr, k);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q2053 q2053 = new Q2053();
        String[] arr = {"aaa", "aa", "a"};
        int k = 1;
        String expectResult = "aaa";
        String actualResult = q2053.kthDistinct(arr, k);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 3")
    void test3() {
        Q2053 q2053 = new Q2053();
        String[] arr = {"a", "b", "a"};
        int k = 3;
        String expectResult = "";
        String actualResult = q2053.kthDistinct(arr, k);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 4 (HashTable)")
    void test4() {
        Q2053_HashTable q2053 = new Q2053_HashTable();
        String[] arr = {"d", "b", "c", "b", "c", "a"};
        int k = 2;
        String expectResult = "a";
        String actualResult = q2053.kthDistinct(arr, k);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
