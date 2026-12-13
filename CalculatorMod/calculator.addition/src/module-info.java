/**
 * @author manana
 **/

module calculator.addition {

    requires calculator.spi;

    provides com.calculator.spi.Operation with com.calculator.addition.Addition;

}