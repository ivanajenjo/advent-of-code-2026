package com.ivanajenjo;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Day7Test {

    @Test
    void part1TestData() {
        String input = """
                A is at 10606,13707
                B is +17,-161 from A
                C is -91,+60 from D
                E is at 10379,13888
                G is +0,-0 from H
                SHOVEL is between F and C
                F is at 9960,13817
                D is between E and B
                """;
        Day7.part1(input);
    }

    @Test
    void part1RealData() throws IOException {
        String input = new ClassPathResource("day7.txt").getContentAsString(StandardCharsets.UTF_8);
        Day7.part1(input);
    }

    @Test
    void part2TestData() {
        String input = """
                """;
        Day7.part2(input);
    }

    @Test
    void part2RealData() throws IOException {
        String input = new ClassPathResource("day7.txt").getContentAsString(StandardCharsets.UTF_8);
        Day7.part2(input);
    }
}
