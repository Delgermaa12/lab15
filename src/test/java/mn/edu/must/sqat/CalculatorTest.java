package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: 0-ээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(0, 5));
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоонууд")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("multiply: int overflow")
    void multiplyOverflowThrows() {
        assertThrows(ArithmeticException.class,
                () -> calc.multiply(Integer.MAX_VALUE, 2));
        assertThrows(ArithmeticException.class,
                () -> calc.multiply(Integer.MIN_VALUE, -1));
        assertEquals(Integer.MAX_VALUE,
                calc.multiply(Integer.MAX_VALUE, 1));
    }

    @Test
    @DisplayName("divide: энгийн тохиолдол")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: таслагдах хуваалт")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    @DisplayName("divide: 0-д хуваах")
    void divideByZeroThrows() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", ex.getMessage());
    }

    @Test
    @DisplayName("divide: MIN_VALUE / -1 overflow")
    void divideMinValueByMinusOneThrows() {
        assertThrows(ArithmeticException.class,
                () -> calc.divide(Integer.MIN_VALUE, -1));
        assertEquals(Integer.MIN_VALUE,
                calc.divide(Integer.MIN_VALUE, 1));
    }

    @Test
    @DisplayName("percentOf: энгийн хувь")
    void percentOfBasic() {
        assertEquals(50.0, calc.percentOf(1, 2), 0.0001);
    }

    @Test
    @DisplayName("percentOf: давтагдах бутархай")
    void percentOfFractionalResult() {
        assertEquals(33.3333, calc.percentOf(1, 3), 0.0001);
    }

    @Test
    @DisplayName("percentOf: сөрөг хувь")
    void percentOfNegativeValue() {
        assertEquals(-50.0, calc.percentOf(-1, 2), 0.0001);
        assertEquals(-50.0, calc.percentOf(1, -2), 0.0001);
    }

    @Test
    @DisplayName("percentOf: хоёр оролт сөрөг")
    void percentOfBothInputsNegative() {
        assertEquals(50.0, calc.percentOf(-1, -2), 0.0001);
    }

    @Test
    @DisplayName("percentOf: 0 хуваарь")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(4, 0), 0.0001);
    }
}
