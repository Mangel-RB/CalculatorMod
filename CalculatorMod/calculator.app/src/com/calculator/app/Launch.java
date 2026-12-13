package com.calculator.app;
import com.calculator.operations.Calculator;
import com.calculator.internal.Validator;
import com.calculator.model.Result;
import com.calculator.spi.Operation;

import java.util.Optional;
import java.util.ServiceLoader;

/**
 * @author manana
 **/

public class Launch {
    public static void main(String[] args) {

        //region Res
/*

        */
/*System.out.println(Calculator.sumar(2,2));
        System.out.println(Calculator.calculate(2,4));
        Result res = Calculator.calculate(13,4);
        System.out.println(res);*//*


        Result res;

        if(args.length > 0) res = Calculator.calculate(10,10, args[0]);
        else res = Calculator.calculate(10,10);

        System.out.println(res.value());
*/

        //endregion

        Integer result = serviceExec(16, 4, "\\");

        if(result != null) System.out.println("Resultado: " + result);
        else System.out.println("No hay operación de este tipo.");
    }

    public static Integer serviceExec(int a, int b, String operationType){

        ServiceLoader<Operation> loader = ServiceLoader.load(Operation.class);

        for (Operation op : loader){
//            System.out.println(op.getName());
//            System.out.println(op.execute(4,13));
            if(op.getName().equals(operationType)) return op.execute(a, b);
        }
        return null;
    }

}
