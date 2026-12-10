package com.ivanajenjo;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Day8Test {

    @Test
    void part1TestData() {
        String input = """
                Seed: abcde
                Password start: 60
                Password length: 8
                """;
        Day8.part1(input);
    }

    @Test
    void part1RealData() throws IOException {
        String input = new ClassPathResource("day8.txt").getContentAsString(StandardCharsets.UTF_8);
        Day8.part1(input);
    }

    @Test
    void part2TestData() {
        String input = """
                Seed: abcde
                Password start: 60
                Password length: 8
                """;
        Day8.part2(input);
    }

    @Test
    void part2RealData() throws IOException {
        String input = new ClassPathResource("day8.txt").getContentAsString(StandardCharsets.UTF_8);
        Day8.part2(input);
    }
}
