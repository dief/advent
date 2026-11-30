package com.leynmaster.advent.aoc2022.day19;

final class Blueprint {
    private final int number;
    private final int oreCost;
    private final int clayCost;
    private final int obsidianOre;
    private final int obsidianClay;
    private final int geodeOre;
    private final int geodeObsidian;
    private final int maxOre;

    Blueprint(int number, int oreCost, int clayCost, int obsidianOre, int obsidianClay,
              int geodeOre, int geodeObsidian) {
        this.number = number;
        this.oreCost = oreCost;
        this.clayCost = clayCost;
        this.obsidianOre = obsidianOre;
        this.obsidianClay = obsidianClay;
        this.geodeOre = geodeOre;
        this.geodeObsidian = geodeObsidian;
        this.maxOre = max(oreCost, clayCost, obsidianOre(), geodeOre());
    }

    public int number() {
        return number;
    }

    public int oreCost() {
        return oreCost;
    }

    public int clayCost() {
        return clayCost;
    }

    public int obsidianOre() {
        return obsidianOre;
    }

    public int obsidianClay() {
        return obsidianClay;
    }

    public int geodeOre() {
        return geodeOre;
    }

    public int geodeObsidian() {
        return geodeObsidian;
    }

    public int maxOre() {
        return maxOre;
    }

    public boolean oreRobot(Day19.State state) {
        return state.oreRobots() < maxOre() && state.ore() >= oreCost();
    }

    public boolean clayRobot(Day19.State state) {
        return state.clayRobots() < obsidianClay() && state.ore() >= clayCost();
    }

    public boolean obsidianRobot(Day19.State state) {
        return state.obsidianRobots() < geodeObsidian()
                && state.ore() >= obsidianOre() && state.clay() >= obsidianClay();
    }

    public boolean geodeRobot(Day19.State state) {
        return state.ore() >= geodeOre() && state.obsidian() >= geodeObsidian();
    }

    private static int max(int... numbers) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            max = Math.max(max, numbers[i]);
        }
        return max;
    }
}
