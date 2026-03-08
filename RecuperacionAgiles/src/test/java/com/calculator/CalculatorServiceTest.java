
package com.calculator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.calculator.service.CalculatorService;

public class CalculatorServiceTest {

@Test
void factorialTest(){

CalculatorService calc = new CalculatorService();

assertEquals(120, calc.factorial(5));

}

@Test
void powerTest(){

CalculatorService calc = new CalculatorService();

assertEquals(8, calc.power(2,3));

}

}
