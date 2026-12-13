package com.calculator.operations;

import com.calculator.audit.Audit;
import com.calculator.internal.Validator;
import com.calculator.model.Result;

/**
 * @author manana
 **/
public class Calculator {

    private String version = "1.0";

    public static int sumar(int a, int b){
        if(!Validator.isPositive(a) || !Validator.isPositive(b)){
            throw new IllegalArgumentException();
        }
        return a + b;
    }

    public static Result calculate(int a, int b, String log){
        if(ModuleLayer.boot().findModule("calculator.audit").isPresent()){
        Audit.log(log);
        }else System.out.println("El módulo de auditoría no está disponible.");

        return new Result(sumar(a,b));
    }

    public static Result calculate(int a, int b){
        return new Result(sumar(a,b));
    }

    private String getSecret(){
        return "Secreto version: " + version + " -> Esto es un secreto.";
    }
}
