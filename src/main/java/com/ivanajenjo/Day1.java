package com.ivanajenjo;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 {

    public static void part1(List<Integer> input) {
        Map<Integer, Long> count = input.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Integer> orderedByFrequence = count.entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey).toList();

        Integer firstThreeMultiply = orderedByFrequence.stream().limit(3).reduce(1, (a, b) -> a * b);

        System.out.println("Result: " + firstThreeMultiply);
    }

    public static void part2(List<Integer> input) {
        Map<Integer, Long> count = input.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Integer> orderedByFrequence = count.entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue())
                .map(Map.Entry::getKey).toList();

        Long lastThreeMultiply = orderedByFrequence.stream()
                .limit(3)
                .mapToLong(Integer::longValue)
                .reduce(1L, (a, b) -> a * b);

        System.out.println("Result: " + lastThreeMultiply);
    }
}
