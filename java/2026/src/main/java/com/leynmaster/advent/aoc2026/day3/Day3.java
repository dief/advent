package com.leynmaster.advent.aoc2026.day3;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Day3 {
//    private static final String INPUT = "../../inputs/2026/day3/test-1.txt";
//    private static final String INPUT = "../../inputs/2026/day3/test-2.txt";
//    private static final String INPUT = "../../inputs/2026/day3/test-3.txt";
//    private static final String INPUT = "../../inputs/2026/day3/test-4.txt";
//    private static final String INPUT = "../../inputs/2026/day3/test-5.txt";
    private static final String INPUT = "../../inputs/2026/day3/input.txt";
    private final Logger logger = LoggerFactory.getLogger(getClass());

    void main() throws IOException {
        logger.info("Starting");
        for (String map : FileUtils.readFileToString(new File(INPUT), StandardCharsets.UTF_8).split("\\R\\R")) {
            Forest forest = new Forest(map);
            logger.info("Part 1: {}", forest.countSquares(false));
            logger.info("Part 2: {}", forest.countSquares(true));
        }
    }

    static class Forest {
        private final char[][] map;
        private final int height;
        private final int width;

        Forest(String mapString) {
            String[] lines = mapString.trim().split("\\R");
            height = lines.length;
            width = lines[0].length();
            map = new char[height][width];
            for (int i = 0; i < lines.length; i++) {
                map[i] = lines[i].toCharArray();
            }
        }

        int countSquares(boolean includeRotated) {
            int count = 0;
            for (int i = 0; i < height - 1; i++) {
                for (int j = 0; j < width - 1; j++) {
                    if (map[i][j] == '#') {
                        count += countSquares(i, j, includeRotated);
                    }
                }
            }
            return count;
        }

        private int countSquares(int row, int col, boolean includeRotated) {
            if (!includeRotated) {
                return countSquares(row, col, row);
            }
            int count = 0;
            for (int i = row; i < height; i++) {
                count += countSquares(row, col, i);
            }
            return count;
        }

        private int countSquares(int row, int col, int endRow) {
            int count = 0;
            for (int j = col + 1; j < width; j++) {
                if (map[endRow][j] == '#' && checkSquare(row, col, endRow, j)) {
                    count++;
                }
            }
            return count;
        }

        private boolean checkSquare(int startRow, int startCol, int endRow, int endCol) {
            int rowDiff = endRow - startRow;
            int colDiff = endCol - startCol;
            return isTree(startRow + colDiff, startCol - rowDiff) && isTree(endRow + colDiff, endCol - rowDiff);
        }

        private boolean isTree(int row, int col) {
            return row >= 0 && row < height && col >= 0 && col < width && map[row][col] == '#';
        }
    }
}
