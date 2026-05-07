package app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Calculation {
    private static final Logger logger = LoggerFactory.getLogger(Calculation.class);
    public static double add(double a ,double b){
        logger.trace("Adding {} and {}", a, b);
        return a+b;
    }
    public static double sub(double a ,double b){
        logger.trace("Subtracting {} and {}", a, b);
        return a-b;
    }
    public static double mul(double a ,double b){
        logger.trace("Multiplying {} and {}", a, b);
        return a*b;
    }
    public static double div(double a ,double b){
        logger.trace("Diving {} and {}", a, b);
        if(b == 0){
            logger.error("Division by zero");
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }
}

