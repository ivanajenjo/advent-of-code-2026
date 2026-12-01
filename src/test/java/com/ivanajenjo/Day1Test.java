package com.ivanajenjo;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

class Day1Test {

    @Test
    void part1TestData() {
        String input = """
                57
                57
                55
                57
                76
                78
                57
                45
                43
                78
                43
                76
                43
                78
                57
                45
                57
                76
                43
                43
                76
                """;

        List<Integer> numbers = input.lines()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .toList();

        Day1.part1(numbers);
    }

    @Test
    void part1RealData() throws IOException {

        String input = new ClassPathResource("day1.txt").getContentAsString(StandardCharsets.UTF_8);

        List<Integer> numbers = input.lines()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .toList();

        Day1.part1(numbers);
    }

    @Test
    void part2TestData() {
        String input = """
                57
                57
                55
                57
                76
                78
                57
                45
                43
                78
                43
                76
                43
                78
                57
                45
                57
                76
                43
                43
                76
                """;

        List<Integer> numbers = input.lines()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .toList();

        Day1.part2(numbers);
    }

    @Test
    void part2RealData() throws IOException {

        String input = new ClassPathResource("day1.txt").getContentAsString(StandardCharsets.UTF_8);

        List<Integer> numbers = input.lines()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .toList();

        Day1.part2(numbers);
    }

}