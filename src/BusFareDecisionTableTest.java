import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BusFareDecisionTableTest {

    private final BusFareCalculator calculator = new BusFareCalculator();

    // === Bảng quyết định 1: Kiểm tra đầu vào không hợp lệ ===
    @Test
    @DisplayName("Rule1: age < 0 → Exception")
    void testRule1() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(-1, 50000));
    }

    @Test
    @DisplayName("Rule2: age > 120 → Exception")
    void testRule2() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(121, 50000));
    }

    @Test
    @DisplayName("Rule3: baseFare < 10,000 → Exception")
    void testRule3() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(30, 9999));
    }

    @Test
    @DisplayName("Rule4: baseFare > 1,000,000 → Exception")
    void testRule4() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(30, 1000001));
    }

    // === Bảng quyết định 2: Kiểm tra giá vé hợp lệ theo độ tuổi ===
    @Test
    @DisplayName("Rule5: Trẻ em (<6 tuổi) → miễn phí")
    void testRule5() {
        double result = calculator.calculateBusFare(5, 50000);
        assertEquals(0, result);
    }

    @Test
    @DisplayName("Rule6: Học sinh (6–17 tuổi) → 50% giá vé cơ bản")
    void testRule6() {
        double result = calculator.calculateBusFare(10, 50000);
        assertEquals(25000, result);
    }

    @Test
    @DisplayName("Rule7: Người lớn (18–59 tuổi) → 100% giá vé cơ bản")
    void testRule7() {
        double result = calculator.calculateBusFare(30, 50000);
        assertEquals(50000, result);
    }

    @Test
    @DisplayName("Rule8: Người cao tuổi (≥60 tuổi) → 70% giá vé cơ bản")
    void testRule8() {
        double result = calculator.calculateBusFare(65, 50000);
        assertEquals(35000, result);
    }

    // === Bảng quyết định 3: Kết hợp điều kiện biên cho độ phủ C2 ===
    @Test
    @DisplayName("Rule9: age = 0 (biên dưới, miễn phí)")
    void testRule9() {
        double result = calculator.calculateBusFare(0, 50000);
        assertEquals(0, result);
    }

    @Test
    @DisplayName("Rule10: age = 6 (biên giữa trẻ em/học sinh)")
    void testRule10() {
        double result = calculator.calculateBusFare(6, 50000);
        assertEquals(25000, result);
    }

    @Test
    @DisplayName("Rule11: age = 17 (biên giữa học sinh/người lớn)")
    void testRule11() {
        double result = calculator.calculateBusFare(17, 50000);
        assertEquals(25000, result);
    }

    @Test
    @DisplayName("Rule12: age = 18 (người lớn bắt đầu)")
    void testRule12() {
        double result = calculator.calculateBusFare(18, 50000);
        assertEquals(50000, result);
    }

    @Test
    @DisplayName("Rule13: age = 59 (biên người lớn/người cao tuổi)")
    void testRule13() {
        double result = calculator.calculateBusFare(59, 50000);
        assertEquals(50000, result);
    }

    @Test
    @DisplayName("Rule14: age = 60 (người cao tuổi bắt đầu)")
    void testRule14() {
        double result = calculator.calculateBusFare(60, 50000);
        assertEquals(35000, result);
    }

    // === Bổ sung hai ca kiểm thử ngoại lệ biên cho đủ 16 rule ===
    @Test
    @DisplayName("Rule15: baseFare = 10,000 (biên dưới hợp lệ)")
    void testRule15() {
        double result = calculator.calculateBusFare(30, 10000);
        assertEquals(10000, result);
    }

    @Test
    @DisplayName("Rule16: baseFare = 1,000,000 (biên trên hợp lệ)")
    void testRule16() {
        double result = calculator.calculateBusFare(30, 1000000);
        assertEquals(1000000, result);
    }
}
