/**
 * @author manana
 **/

module calculator.sqrt {
     requires calculator.spi;

     provides com.calculator.spi.Operation with com.calculator.sqrt.Sqrt;
}