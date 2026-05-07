import app.Calculation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculationTest {

//    @Test
//    void addShouldReturnSum() {
//        assertEquals(5.0, Calculation.add(2.0, 3.0));
//    }
//
//    @Test
//    void subShouldReturnDifference() {
//        assertEquals(1.5, Calculation.sub(4.5, 3.0));
//    }
//
//    @Test
//    void mulShouldReturnProduct() {
//        assertEquals(12.0, Calculation.mul(3.0, 4.0));
//    }

    @Test
    void divShouldReturnQuotient() {
        assertEquals(2.5, Calculation.div(5.0, 2.0));
    }

    @Test
    void divShouldThrowWhenDividingByZero() {
        assertThrows(ArithmeticException.class, () -> Calculation.div(10.0, 0.0));
    }
}
