package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MultiplicationTest {

    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals("15.0", service.addition(5, 3));
        assertEquals("-8.0", service.addition(-2, 4));
        assertEquals("6.0", service.addition(-2, -3));

    }
}
