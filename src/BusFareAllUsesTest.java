import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class cho All-Uses Coverage của BusFareCalculator
 * Bao gồm 5 test case để đạt độ phủ all-uses
 */
public class BusFareAllUsesTest {

    private final BusFareCalculator calculator = new BusFareCalculator();

    @Test
    @DisplayName("TC1: age < 0 - Exception path")
    void testCase1() {
        // Input: age = -1, baseFare = 50000
        // Expected: IllegalArgumentException
        // Du-pair: (age: 0→1)
        // Path: <0, 1(T), Exception, End>
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(-1, 50000));
    }

    @Test
    @DisplayName("TC2: age < 6 - Free fare")
    void testCase2() {
        // Input: age = 5, baseFare = 50000
        // Expected: 0
        // Du-pair: (age: 0→2), (baseFare: 0→2)
        // Path: <0, 1(F), 2(T), return 0, End>
        double result = calculator.calculateBusFare(5, 50000);
        assertEquals(0, result);
    }

    @Test
    @DisplayName("TC3: age <= 17 - 50% fare")
    void testCase3() {
        // Input: age = 10, baseFare = 50000
        // Expected: 25000
        // Du-pair: (age: 0→3), (baseFare: 0→3)
        // Path: <0, 1(F), 2(F), 3(T), return baseFare*0.5, End>
        double result = calculator.calculateBusFare(10, 50000);
        assertEquals(25000, result);
    }

    @Test
    @DisplayName("TC4: age <= 59 - Full fare")
    void testCase4() {
        // Input: age = 30, baseFare = 50000
        // Expected: 50000
        // Du-pair: (age: 0→4), (baseFare: 0→4)
        // Path: <0, 1(F), 2(F), 3(F), 4(T), return baseFare, End>
        double result = calculator.calculateBusFare(30, 50000);
        assertEquals(50000, result);
    }

    @Test
    @DisplayName("TC5: age > 59 - 70% fare")
    void testCase5() {
        // Input: age = 65, baseFare = 50000
        // Expected: 35000
        // Du-pair: (age: 0→5), (baseFare: 0→5)
        // Path: <0, 1(F), 2(F), 3(F), 4(F), return baseFare*0.7, End>
        double result = calculator.calculateBusFare(65, 50000);
        assertEquals(35000, result);
    }
}