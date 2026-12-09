package com.leynmaster.advent.utils.input;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberUtils {
    private static final Pattern NUMBER = Pattern.compile("-?\\d+");

    public static int[] parseInts(String input) {
        Matcher matcher = NUMBER.matcher(input);
        List<Integer> list = new ArrayList<>();
        while (matcher.find()) {
            list.add(Integer.parseInt(matcher.group()));
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static long[] parseLongs(String input) {
        Matcher matcher = NUMBER.matcher(input);
        List<Long> list = new ArrayList<>();
        while (matcher.find()) {
            list.add(Long.parseLong(matcher.group()));
        }
        return list.stream().mapToLong(Long::longValue).toArray();
    }

    private NumberUtils() { }
}
