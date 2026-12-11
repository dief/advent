package com.leynmaster.advent.aoc2026.day2;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Day2 {
    private static final String INPUT = "../../inputs/2026/day2/input.txt";
//    private static final String PROGRAM = "roygbv";
//    private static final String PROGRAM = "vbgyor";
//    private static final String PROGRAM = "vvvvvv";
//    private static final String PROGRAM = "rybryb";
//    private static final String PROGRAM = "vrvbvg";
//    private static final String PROGRAM = "groovyyoyo";
//    private static final String PROGRAM = "roygbvroygbvroygbv";
    private final Logger logger = LoggerFactory.getLogger(getClass());
    private final Map<Character, Integer> positionMap = new HashMap<>();
    private final Map<Character, Integer> positionCount = new HashMap<>();

    void main() throws IOException {
//        String program = PROGRAM;
        String program = FileUtils.readFileToString(new File(INPUT), StandardCharsets.UTF_8).trim();
        positionMap.put('r', 0);
        positionMap.put('o', 1);
        positionMap.put('y', 2);
        positionMap.put('g', 3);
        positionMap.put('b', 4);
        positionMap.put('v', 5);

        positionCount.put('r', 0);
        positionCount.put('o', 0);
        positionCount.put('y', 0);
        positionCount.put('g', 0);
        positionCount.put('b', 0);
        positionCount.put('v', 0);
        for (int i = 0; i < program.length(); i++) {
            char next = program.charAt(i);
            positionCount.put(next, positionCount.get(next) + 1);
        }
        logger.info("Starting");
        logger.info("Part 1: {}", runProgram(program));
        logger.info("Part 2: {}", rearrangedProgram());
    }

    private int runProgram(String program) {
        int position = 0;
        int traveled = 0;
        for (int i = 0; i < program.length(); i++) {
            int next = next(position, program.charAt(i));
            traveled += next - position;
            position = next % 6;
        }
        return traveled;
    }

    private int rearrangedProgram() {
        int position = 0;
        int traveled = 0;
        while (positionCount.values().stream().anyMatch(count -> count > 0)) {
            int best = bestNext(position);
            traveled += best - position;
            position = best % 6;

        }
        return traveled;
    }

    private int bestNext(int position) {
        char maxChar = '\0';
        int maxNext = 0;
        for (Map.Entry<Character, Integer> entry : positionCount.entrySet()) {
            if (entry.getValue() > 0) {
                int next = next(position, entry.getKey());
                if (next > maxNext) {
                    maxChar = entry.getKey();
                    maxNext = next;
                }
            }
        }
        positionCount.put(maxChar, positionCount.get(maxChar) - 1);
        return maxNext;
    }

    private int next(int position, char next) {
        int nextPosition = positionMap.get(next);
        if (nextPosition <= position) {
            nextPosition += 6;
        }
        return nextPosition;
    }
}
