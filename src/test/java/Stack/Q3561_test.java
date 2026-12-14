package Stack;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Q3561_test {
    @Test
    @DisplayName("Test 1")
    void test1() {
        Q3561 q3561 = new Q3561();
        String s = "abc";
        String expectResult = "c";
        String actualResult = q3561.resultingString(s);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 2")
    void test2() {
        Q3561 q3561 = new Q3561();
        String s = "adcb";
        String expectResult = "";
        String actualResult = q3561.resultingString(s);
        Assertions.assertEquals(expectResult, actualResult);
    }

    @Test
    @DisplayName("Test 3")
    void test3() {
        Q3561 q3561 = new Q3561();
        String s = "zadb";
        String expectResult = "db";
        String actualResult = q3561.resultingString(s);
        Assertions.assertEquals(expectResult, actualResult);
    }
}
