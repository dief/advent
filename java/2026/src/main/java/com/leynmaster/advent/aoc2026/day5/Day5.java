package com.leynmaster.advent.aoc2026.day5;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.TreeSet;
import java.util.function.IntUnaryOperator;

public class Day5 {
//    private static final IntUnaryOperator[] BUTTONS = {
//            add(9), multiply(9), divide(2), transform(1, 9), octal(), backspace()
//    };
    private static final IntUnaryOperator[] BUTTONS = {
            transform(0, 7), multiply(7), transform(1, 9), multiply(6), add(1), add(6), divide(3), backspace(), octal()
    };
    private final Logger logger = LoggerFactory.getLogger(getClass());
    private final Set<Integer> results = new TreeSet<>();

    void main() {
        logger.info("Starting");
        pressButtons(0, 0, 3, false);
        logger.info("Part 1: {}", sumResults());
        results.clear();
        pressButtons(0, 0, 5000, true);
        logger.info("Part 2: {}", sumResults());
    }

    private void pressButtons(int input, int steps, int maxPresses, boolean cache) {
        boolean seen = results.contains(input);
        results.add(input);
        if (!(cache && seen) && steps < maxPresses) {
            int nextSteps = steps + 1;
            for (IntUnaryOperator button : BUTTONS) {
                int result = button.applyAsInt(input);
                pressButtons(result > 9999 ? input : result, nextSteps, maxPresses, cache);
            }
        }
    }

    private int sumResults() {
        int sum = 0;
        for (int result : results) {
            sum += result;
        }
        return sum;
    }

    private static IntUnaryOperator add(int number) {
        return input -> input == 0 ? number : input * 10 + number;
    }

    private static IntUnaryOperator multiply(int number) {
        return input -> input * number;
    }

    private static IntUnaryOperator divide(int number) {
        return input -> input / number;
    }

    private static IntUnaryOperator transform(int start, int end) {
        char startChar = (char)(start + 48);
        char endChar = (char)(end + 48);
        return input -> {
            String str = String.valueOf(input);
            String result = "";
            for (int i = 0; i < str.length(); i++) {
                char next = str.charAt(i);
                result += next == startChar ? endChar : next;
            }
            return Integer.parseInt(result);
        };
    }

    private static IntUnaryOperator octal() {
        return input -> Integer.parseInt(Integer.toOctalString(input));
    }

    private static IntUnaryOperator backspace() {
        return divide(10);
    }
}
