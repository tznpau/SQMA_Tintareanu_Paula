package com.sqma;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MulTest {

    @Test
    void testMulBasic() {
        Calculator calculator = new Calculator();
        assertEquals(21, calculator.mul(3, 7));
    }
}
