package com.calculator.app;

//import com.calculator.operations.Calculator;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/**
 * @author manana
 **/
public class ReflectionDemo {

    public static void main(String[] args) throws Exception {
//        Calculator calc = new Calculator();
//        Class <?> classCalc = calc.getClass();

        Class<?> classCalc = Class.forName("com.calculator.operations.Calculator");

        Object calc = classCalc.getDeclaredConstructor().newInstance();

        Field field = classCalc.getDeclaredField("version");
        field.setAccessible(true);

        System.out.println(field.get(calc));

        field.set(calc, "2.0");

        System.out.println(field.get(calc));
    }
}
