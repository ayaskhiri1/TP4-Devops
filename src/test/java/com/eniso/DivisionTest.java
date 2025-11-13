package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DivisionTest {

    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals("4.0", service.addition(8, 2));
        assertEquals("-2.0", service.addition(-6, 3));
        assertEquals("3.0", service.addition(-6, -2));

    }
}
