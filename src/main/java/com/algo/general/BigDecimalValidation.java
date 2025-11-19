package main.java.com.algo.general;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalValidation {
    public static void main(String[] args) {
        BigDecimal value = new BigDecimal(4.59);
        System.out.println(value.setScale(1, RoundingMode.HALF_UP));
    }
}
