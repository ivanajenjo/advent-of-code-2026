package com.ivanajenjo;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Day4 {

    static void part1(String input) {
       input.lines()
                .map(Day4::minPeriod)
                .reduce(Integer::sum)
                .ifPresent(System.out::println)
        ;
    }

    static void part2(String input) {
        String oneLiner = input.lines().collect(Collectors.joining());
        int minPeriod = minPeriod(oneLiner);
        System.out.println("Min period: " + minPeriod);
    }

    static int minPeriod(String line) {
        int length = line.length();

        outer:
        for (int i = 1; i < length; i++) {
            char[] slot = new char[i];
            for (int j = 0; j < length; j++) {
                char c = line.charAt(j);
                if (c == '?') {
                    continue;
                }
                int k = j % i;
                if (slot[k] == 0) {
                    slot[k] = c;
                } else if (slot[k] != c) {
                    continue outer;
                }
            }
            return i;
        }
        return length;
    }
}
