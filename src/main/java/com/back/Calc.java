package com.back;

import java.util.Arrays;

public class Calc {
    protected static int run(String expression) {
        String[] stringNumbersForSum = expression.split(" \\+ ");
        String[] stringNumbersForDifference = expression.split(" - ");
        if (stringNumbersForSum.length > 1) {
            int[] numbers = Arrays.stream(stringNumbersForSum).mapToInt(Integer::parseInt).toArray();
            return numbers[0] + numbers[1];
        } else {
            int[] numbers = Arrays.stream(stringNumbersForDifference).mapToInt(Integer::parseInt).toArray();
            return numbers[0] - numbers[1];
        }
    }
}
