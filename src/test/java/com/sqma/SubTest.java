package com.sqma;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SubTest {

    @Test
    void testSubBasic() {
        Calculator calculator = new Calculator();
        assertEquals(6, calculator.sub(10, 4));
    }
}
