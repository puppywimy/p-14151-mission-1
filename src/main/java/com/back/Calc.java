package com.back;

import java.util.Arrays;

public class Calc {
    protected static int run(String expression) {
        return Arrays.stream(expression.split(" \\+ ")).mapToInt(Integer::parseInt).sum();
    }
}
