import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BusFareBoundaryTest {

    private final BusFareCalculator calculator = new BusFareCalculator();

    @Test
    @DisplayName("Age_Min (0 tuổi - trẻ em miễn phí)")
    void testAge_Min() {
        double result = calculator.calculateBusFare(0, 50000);
        assertEquals(0, result);
    }

    @Test
    @DisplayName("Age_MinPlus (1 tuổi - trẻ em miễn phí)")
    void testAge_MinPlus() {
        double result = calculator.calculateBusFare(1, 50000);
        assertEquals(0, result);
    }

    @Test
    @DisplayName("Age_Nom (30 tuổi - người lớn)")
    void testAge_Nom() {
        double result = calculator.calculateBusFare(30, 50000);
        assertEquals(50000, result);
    }

    @Test
    @DisplayName("Age_MaxMinus (119 tuổi - người cao tuổi)")
    void testAge_MaxMinus() {
        double result = calculator.calculateBusFare(119, 50000);
        assertEquals(35000, result);
    }

    @Test
    @DisplayName("Age_Max (120 tuổi - người cao tuổi)")
    void testAge_Max() {
        double result = calculator.calculateBusFare(120, 50000);
        assertEquals(35000, result);
    }

    @Test
    @DisplayName("BaseFare_Min (10,000 VND)")
    void testBaseFare_Min() {
        double result = calculator.calculateBusFare(30, 10000);
        assertEquals(10000, result);
    }

    @Test
    @DisplayName("BaseFare_MinPlus (10,001 VND)")
    void testBaseFare_MinPlus() {
        double result = calculator.calculateBusFare(30, 10001);
        assertEquals(10001, result);
    }

    @Test
    @DisplayName("BaseFare_MaxMinus (999,999 VND)")
    void testBaseFare_MaxMinus() {
        double result = calculator.calculateBusFare(30, 999999);
        assertEquals(999999, result);
    }

    @Test
    @DisplayName("BaseFare_Max (1,000,000 VND)")
    void testBaseFare_Max() {
        double result = calculator.calculateBusFare(30, 1000000);
        assertEquals(1000000, result);
    }

    @Test
    @DisplayName("Invalid Age (age < 0)")
    void testInvalidAgeLow() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(-1, 50000));
    }

    @Test
    @DisplayName("Invalid Age (age > 120)")
    void testInvalidAgeHigh() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(121, 50000));
    }

    @Test
    @DisplayName("Invalid BaseFare (baseFare < 10,000)")
    void testInvalidBaseFareLow() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(30, 9999));
    }

    @Test
    @DisplayName("Invalid BaseFare (baseFare > 1,000,000)")
    void testInvalidBaseFareHigh() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateBusFare(30, 1000001));
    }
}
