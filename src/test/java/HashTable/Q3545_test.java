package HashTable;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q3545_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q3545 q3545 = new Q3545();
        String s = "abc";
        int k = 2;
        int expectResult = 1;
        int actualResult = q3545.minDeletion(s, k);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q3545 q3545 = new Q3545();
        String s = "yyyzz";
        int k = 1;
        int expectResult = 2;
        int actualResult = q3545.minDeletion(s, k);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 3")
    void test3() {
        Q3545 q3545 = new Q3545();
        String s = "aabb";
        int k = 2;
        int expectResult = 0;
        int actualResult = q3545.minDeletion(s, k);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 4")
    void test4() {
        Q3545 q3545 = new Q3545();
        String s = "abc";
        int k = 1;
        int expectResult = 2;
        int actualResult = q3545.minDeletion(s, k);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
