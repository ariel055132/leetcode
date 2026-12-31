package Graph;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q1791_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q1791 q1791 = new Q1791();
        int[][] edges = {{1, 2}, {2, 3}, {4, 2}};
        int expectResult = 2;
        int actualResult = q1791.findCenter(edges);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q1791 q1791 = new Q1791();
        int[][] edges = {{1, 2}, {5, 1}, {1, 3}, {1, 4}};
        int expectResult = 1;
        int actualResult = q1791.findCenter(edges);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
