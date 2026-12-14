package com.leynmaster.advent.aoc2026.day4;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Day4 {
//    private static final String INPUT = "../../inputs/2026/day4/test-1.txt";
//    private static final String INPUT = "../../inputs/2026/day4/test-2.txt";
    private static final String INPUT = "../../inputs/2026/day4/input.txt";
    private final Logger logger = LoggerFactory.getLogger(getClass());

    void main() throws IOException {
        String input = FileUtils.readFileToString(new File(INPUT), StandardCharsets.UTF_8).trim();
        logger.info("Starting");
        int total = 0;
        for (String line : input.split("\\R")) {
            total += minCycle(line);
        }
        logger.info("Part 1: {}", total);
        logger.info("Part 2: {}", minCycle(input.replaceAll("\\R", "")));
    }

    private int minCycle(String barcode) {
        for (int i = 1; i < barcode.length(); i++) {
            if (isCycle(barcode, i)) {
                return i;
            }
        }
        return barcode.length();
    }

    private static boolean isCycle(String barcode, int size) {
        for (int i = 0; i < size; i++) {
            if (isNotCycle(barcode, size, i)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isNotCycle(String barcode, int size, int index) {
        char lastChar = barcode.charAt(index);
        for (int j = size + index; j < barcode.length(); j += size) {
            char nextChar = barcode.charAt(j);
            if (nextChar != lastChar && lastChar != '?' && nextChar != '?') {
                return true;
            }
            if (nextChar != '?') {
                lastChar = nextChar;
            }
        }
        return false;
    }
}
