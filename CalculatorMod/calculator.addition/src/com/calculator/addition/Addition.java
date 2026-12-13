package com.calculator.addition;

import com.calculator.spi.Operation;

/**
 * @author manana
 **/

public class Addition implements Operation {

    @Override
    public String getName() {
        return "+";
    }

    @Override
    public int execute(int a, int b) {
        return a + b;
    }
}
