package com.leynmaster.advent.aoc2022.day19;

import com.leynmaster.advent.utils.input.NumberUtils;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day19 {
//    private static final String INPUT = "../../inputs/2022/day19/test-1.txt";
    private static final String INPUT = "../../inputs/2022/day19/input.txt";
    private static final int PART_2_BLUEPRINTS = 3;
    private final Logger logger = LoggerFactory.getLogger(getClass());
    private final Map<CacheKey, Integer> cache = new HashMap<>();

    void main() throws IOException {
        List<Blueprint> blueprints = new ArrayList<>();
        for (String line : FileUtils.readLines(new File(INPUT), StandardCharsets.UTF_8)) {
            int[] nums = NumberUtils.parseInts(line);
            blueprints.add(new Blueprint(nums[0], nums[1], nums[2], nums[3], nums[4], nums[5], nums[6]));
        }
        State initialState = new State(0, 0, 0, 0, 0, 1, 0, 0, 0);
        int total = 0;
        logger.info("Starting");
        for (Blueprint blueprint : blueprints) {
            cache.clear();
            total += blueprint.number() * maxGeodes(blueprint, initialState, 24);
        }
        logger.info("Part 1: {}", total);
        total = 1;
        for (int i = 0; i < PART_2_BLUEPRINTS; i++) {
            cache.clear();
            int max = maxGeodes(blueprints.get(i), initialState, 32);
            total *= max;
        }
        logger.info("Part 2: {}", total);
    }

    private int maxGeodes(Blueprint blueprint, State state, int maxMinutes) {
        CacheKey key = new CacheKey(state, blueprint, maxMinutes - state.minutes());
        if (cache.containsKey(key)) {
            return cache.get(key);
        }
        int nextMinutes = state.minutes() + 1;
        if (nextMinutes > maxMinutes) {
            return 0;
        }
        int max = iterate(blueprint, state, maxMinutes, nextMinutes);
        cache.put(key, max);
        return max;
    }

    private int iterate(Blueprint blueprint, State state, int maxMinutes, int nextMinutes) {
        int nextOre = state.ore() + state.oreRobots();
        int nextClay = state.clay() + state.clayRobots();
        int nextObsidian = state.obsidian() + state.obsidianRobots();
        int nextGeodes = state.geodes() + state.geodeRobots();
        int max = state.geodeRobots() + maxGeodes(blueprint, new State(nextMinutes,
                nextOre, nextClay, nextObsidian, nextGeodes,
                state.oreRobots(), state.clayRobots(), state.obsidianRobots(), state.geodeRobots()), maxMinutes);
        if (blueprint.oreRobot(state)) {
            max = Math.max(max, state.geodeRobots() + maxGeodes(blueprint, new State(nextMinutes,
                    nextOre - blueprint.oreCost(), nextClay, nextObsidian, nextGeodes,
                    state.oreRobots() + 1, state.clayRobots(), state.obsidianRobots(), state.geodeRobots()), maxMinutes));
        }
        if (blueprint.clayRobot(state)) {
            max = Math.max(max, state.geodeRobots() + maxGeodes(blueprint, new State(nextMinutes,
                    nextOre - blueprint.clayCost(), nextClay, nextObsidian, nextGeodes,
                    state.oreRobots(), state.clayRobots() + 1, state.obsidianRobots(), state.geodeRobots()), maxMinutes));
        }
        if (blueprint.obsidianRobot(state)) {
            max = Math.max(max, state.geodeRobots() + maxGeodes(blueprint, new State(nextMinutes,
                    nextOre - blueprint.obsidianOre(), nextClay - blueprint.obsidianClay(), nextObsidian, nextGeodes,
                    state.oreRobots(), state.clayRobots(), state.obsidianRobots() + 1, state.geodeRobots()), maxMinutes));
        }
        if (blueprint.geodeRobot(state)) {
            max = Math.max(max, state.geodeRobots() + maxGeodes(blueprint, new State(nextMinutes,
                    nextOre - blueprint.geodeOre(), nextClay, nextObsidian - blueprint.geodeObsidian(), nextGeodes,
                    state.oreRobots(), state.clayRobots(), state.obsidianRobots(), state.geodeRobots() + 1), maxMinutes));
        }
        return max;
    }

    record State(int minutes, int ore, int clay, int obsidian, int geodes,
                 int oreRobots, int clayRobots, int obsidianRobots, int geodeRobots) {
    }

    private record CacheKey(int minutes, int ore, int clay, int obsidian,
                            int oreRobots, int clayRobots, int obsidianRobots, int geodeRobots) {
        CacheKey(State state, Blueprint blueprint, int remaining) {
            this(state.minutes(),
                    normalize(state.ore(), state.oreRobots(), blueprint.maxOre(), remaining),
                    normalize(state.clay(), state.clayRobots(), blueprint.obsidianClay(), remaining),
                    normalize(state.obsidian(), state.obsidianRobots(), blueprint.geodeObsidian(), remaining),
                    state.oreRobots(), state.clayRobots(), state.obsidianRobots(), state.geodeRobots());
        }

        private static int normalize(int amount, int robots, int cost, int remaining) {
            return Math.min(amount, cost * remaining - robots * (remaining - 1));
        }
    }
}
