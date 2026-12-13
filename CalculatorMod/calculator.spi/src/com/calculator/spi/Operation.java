package com.calculator.spi;

/**
 * @author manana
 **/

public interface Operation {

    abstract String getName();
    abstract int execute(int a, int b);
}
