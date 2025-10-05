import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử chương trình với độ phủ C2 (Condition Coverage)
 * Mục tiêu: mỗi điều kiện logic trong hàm calculateBusFare() được kiểm thử
 * ở cả hai giá trị TRUE và FALSE ít nhất một lần.
 */
public class BusFareC2CoverageTest {

    private final BusFareCalculator calculator = new BusFareCalculator();

    // --- Các điều kiện kiểm tra ngoại lệ ---
    @Test
    @DisplayName("C1 True: age < 0 → Exception")
    void testAgeTooLow() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(-1, 50000));
    }

    @Test
    @DisplayName("C1 False: age hợp lệ (>=0)")
    void testAgeValid() {
        double result = calculator.calculateBusFare(10, 50000);
        assertEquals(25000, result);
    }

    @Test
    @DisplayName("C2 True: age > 120 → Exception")
    void testAgeTooHigh() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(121, 50000));
    }

    @Test
    @DisplayName("C3 True: baseFare < 10000 → Exception")
    void testBaseFareTooLow() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(30, 9999));
    }

    @Test
    @DisplayName("C4 True: baseFare > 1,000,000 → Exception")
    void testBaseFareTooHigh() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(30, 1000001));
    }

    // --- Các điều kiện logic tính giá vé ---
    @Test
    @DisplayName("C5 True: age < 6 → miễn phí")
    void testChildUnder6() {
        double result = calculator.calculateBusFare(5, 50000);
        assertEquals(0, result);
    }

    @Test
    @DisplayName("C5 False: age >= 6")
    void testChildBoundaryFalse() {
        double result = calculator.calculateBusFare(6, 50000);
        assertEquals(25000, result); // sang nhóm học sinh
    }

    @Test
    @DisplayName("C6 True: 6 ≤ age ≤ 17 → 50% vé")
    void testStudent617() {
        double result = calculator.calculateBusFare(10, 50000);
        assertEquals(25000, result);
    }

    @Test
    @DisplayName("C6 False: age > 17")
    void testStudentFalse() {
        double result = calculator.calculateBusFare(18, 50000);
        assertEquals(50000, result);
    }

    @Test
    @DisplayName("C7 True: 18 ≤ age ≤ 59 → 100% vé")
    void testAdult1859() {
        double result = calculator.calculateBusFare(30, 50000);
        assertEquals(50000, result);
    }

    @Test
    @DisplayName("C7 False: age > 59 → 70% vé")
    void testSeniorOver59() {
        double result = calculator.calculateBusFare(65, 50000);
        assertEquals(35000, result);
    }
}
