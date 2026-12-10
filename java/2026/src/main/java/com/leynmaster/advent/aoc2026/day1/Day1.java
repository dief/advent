package com.leynmaster.advent.aoc2026.day1;

import com.leynmaster.advent.utils.input.NumberUtils;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.function.IntBinaryOperator;

public class Day1 {
//    private static final String INPUT = "../../inputs/2026/day1/test-1.txt";
    private static final String INPUT = "../../inputs/2026/day1/input.txt";
    private static final int MAX = 1000;
    private final Logger logger = LoggerFactory.getLogger(getClass());
    private final int[] counters = new int[MAX];

    void main() throws IOException {
        logger.info("Starting");
        for (int part : NumberUtils.parseInts(FileUtils.readFileToString(new File(INPUT), StandardCharsets.UTF_8))) {
            counters[part]++;
        }
        logger.info("Part 1: {}", topThree((position, check) -> check - position));
        logger.info("Part 2: {}", topThree((position, check) -> position - check));
    }

    private int topThree(IntBinaryOperator comparator) {
        int[] places = new int[3];
        Arrays.fill(places, -1);
        for (int i = 0; i < MAX; i++) {
            if (counters[i] > 0) {
                checkCounter(i, places, comparator);
            }
        }
        return places[0] * places[1] * places[2];
    }

    private void checkCounter(int position, int[] places, IntBinaryOperator comparator) {
        if (places[0] < 0 || comparator.applyAsInt(counters[position], counters[places[0]]) < 0) {
            places[2] = places[1];
            places[1] = places[0];
            places[0] = position;
        } else if (places[1] < 0 || comparator.applyAsInt(counters[position], counters[places[1]]) < 0) {
            places[2] = places[1];
            places[1] = position;
        } else if (places[2] < 0 || comparator.applyAsInt(counters[position], counters[places[2]]) < 0) {
            places[2] = position;
        }
    }
}
