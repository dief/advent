package com.leynmaster.advent.aoc2022.day18;

import com.leynmaster.advent.utils.input.NumberUtils;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Day18 {
//    private static final String INPUT = "../../inputs/2022/day18/test-1.txt";
    private static final String INPUT = "../../inputs/2022/day18/input.txt";
    private final Logger logger = LoggerFactory.getLogger(getClass());
    private final Set<ThreeDCoordinate> cubes = new HashSet<>();
    private final Set<ThreeDCoordinate> visited = new HashSet<>();
    private int maxX = -1;
    private int maxY = -1;
    private int maxZ = -1;

    void main() throws IOException {
        for (String line : FileUtils.readLines(new File(INPUT), StandardCharsets.UTF_8)) {
            int[] nums = NumberUtils.parseInts(line);
            ThreeDCoordinate cube = new ThreeDCoordinate(nums[0], nums[1], nums[2]);
            cubes.add(cube);
            maxX = Math.max(maxX, cube.x() + 2);
            maxY = Math.max(maxY, cube.y() + 2);
            maxZ = Math.max(maxZ, cube.z() + 2);
        }
        logger.info("Starting");
        logger.info("Part 1: {}", checkAdjacent());
        logger.info("Part 2: {}", floodFill());
    }

    private int checkAdjacent() {
        List<ThreeDCoordinate> cubeList = new ArrayList<>(cubes);
        int adjacent = 0;
        for (int i = 0; i < cubeList.size() - 1; i++) {
            for (int j = i + 1; j < cubeList.size(); j++) {
                if (adjacent(cubeList.get(i), cubeList.get(j))) {
                    adjacent++;
                }
            }
        }
        return cubes.size() * 6 - adjacent * 2;
    }

    private int floodFill() {
        LinkedList<ThreeDCoordinate> queue = new LinkedList<>();
        ThreeDCoordinate start = new ThreeDCoordinate(-1, -1, -1);
        queue.push(start);
        visited.add(start);
        int contacts = 0;
        while (!queue.isEmpty()) {
            ThreeDCoordinate next = queue.pop();
            contacts += visit(queue, new ThreeDCoordinate(next.x() - 1, next.y(), next.z()));
            contacts += visit(queue, new ThreeDCoordinate(next.x() + 1, next.y(), next.z()));
            contacts += visit(queue, new ThreeDCoordinate(next.x(), next.y() - 1, next.z()));
            contacts += visit(queue, new ThreeDCoordinate(next.x(), next.y() + 1, next.z()));
            contacts += visit(queue, new ThreeDCoordinate(next.x(), next.y(), next.z() - 1));
            contacts += visit(queue, new ThreeDCoordinate(next.x(), next.y(), next.z() + 1));
        }
        return contacts;
    }

    private int visit(LinkedList<ThreeDCoordinate> queue, ThreeDCoordinate coordinate) {
        if (cubes.contains(coordinate)) {
            return 1;
        }
        if (!visited.contains(coordinate) && coordinate.x() > -2 && coordinate.x() < maxX
                && coordinate.y() > -2 && coordinate.y() < maxY && coordinate.z() > -2 && coordinate.z() < maxZ) {
            queue.push(coordinate);
            visited.add(coordinate);
        }
        return 0;
    }

    private static boolean adjacent(ThreeDCoordinate cube1, ThreeDCoordinate cube2) {
        int diff = 0;
        diff += Math.abs(cube1.x() - cube2.x());
        diff += Math.abs(cube1.y() - cube2.y());
        diff += Math.abs(cube1.z() - cube2.z());
        return diff < 2;
    }

    private record ThreeDCoordinate(int x, int y, int z) { }
}
