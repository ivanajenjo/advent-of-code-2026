package com.ivanajenjo;

import java.util.List;
import java.util.Map;

public class Day1 {

    public static void part1(List<Integer> input) {
        Map<Integer,Integer> count = input.stream()
                .collect(java.util.stream.Collectors.toMap(
                        i -> i,
                        i -> 1,
                        Integer::sum
                ));

        System.out.println("Count of numbers: " + count);

        List<Integer> orderedByFrequence = count.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey).toList();

        Integer threeFirstMultiply = orderedByFrequence.stream().limit(3).reduce(1, (a, b) -> a * b);

        System.out.println("Three first multiply: " + threeFirstMultiply);
    }

    public static void part2(List<Integer> input) {
        Map<Integer,Integer> count = input.stream()
                .collect(java.util.stream.Collectors.toMap(
                        i -> i,
                        i -> 1,
                        Integer::sum
                ));

        System.out.println("Count of numbers: " + count);

        List<Integer> orderedByFrequence = count.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .map(Map.Entry::getKey).toList();

        Integer threeLastMultiply = orderedByFrequence.stream().limit(3).reduce(1, (a, b) -> a * b);

        System.out.println("Three first multiply: " + threeLastMultiply);
    }
}
