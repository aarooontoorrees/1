
package com.calculator.service;

public class CalculatorService {

    public int factorial(double n) {

        if (n % 1 != 0) throw new RuntimeException("n no es natural");
        if (n < 0) throw new RuntimeException("n negativo");

        int r = 1;

        for(int i = 2; i <= n; i++){
            r *= i;
        }

        return r;
    }

    public double power(double base, double exp){

        if (exp % 1 != 0 || exp < 0)
            throw new RuntimeException("exponente no natural");

        if(base == 0 && exp == 0)
            throw new RuntimeException("0^0 indefinido");

        double r = base;

        for(int i=1;i<exp;i++){
            r *= base;
        }

        return r;
    }

    public double circumference(double r){
        return 2 * Math.PI * r;
    }

}
