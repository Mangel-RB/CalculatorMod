/**
 * @author manana
 **/
open module calculator.operations {
//     opens com.calculator.operations to calculator.app, calculator.test;

     exports com.calculator.internal;
     exports com.calculator.operations;

     requires transitive calculator.model;
     requires static calculator.audit;
}