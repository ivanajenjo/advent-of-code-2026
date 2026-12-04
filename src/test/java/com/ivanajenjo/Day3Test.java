package com.ivanajenjo;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class Day3Test {

    @Test
    void part1TestData() {
        String input = """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
                """;
        Day3.part1(input);
    }

    @Test
    void part1RealData() throws IOException {
        String input = new ClassPathResource("day3.txt").getContentAsString(StandardCharsets.UTF_8);

        Day3.part1(input);
    }

    @Test
    void part2TestData(){
        String input = """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
                """;
        Day3.part2(input);
    }

    @Test
    void part2RealData() throws IOException {
        String input = new ClassPathResource("day3.txt").getContentAsString(StandardCharsets.UTF_8);

        Day3.part2(input);
    }
}