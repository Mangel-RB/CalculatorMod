package com.calculator.sqrt;


import com.calculator.spi.Operation;

/**
 * @author manana
 **/

public class Sqrt implements Operation {

    @Override
    public String getName() {
        return "\\";
    }

    @Override
    public int execute(int base, int exponent) {

        if(exponent == 0) throw new IllegalArgumentException("El exponente no puede ser 0.");
        if(base < 0 && exponent % 2 == 0) throw new IllegalArgumentException("Nose puede hacer de un número negativo.");
        if(exponent < 0) return (int) -Math.pow(-base, 1.0/exponent);

        return (int) Math.round(Math.pow(base, 1.0/exponent));
    }
}
