package com.ivanajenjo;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Day5Test {
    @Test
    void part1TestData() {
        String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        Day5.part1(input, 3);
    }

    @Test
    void part1RealData() throws IOException {
        String input = new ClassPathResource("day5.txt").getContentAsString(StandardCharsets.UTF_8);
        Day5.part1(input, 3);
    }

    @Test
    void part2TestData() {
        String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        Day5.part2(input);
    }

    @Test
    void part2RealData() throws IOException {
        String input = new ClassPathResource("day5.txt").getContentAsString(StandardCharsets.UTF_8);
        Day5.part2(input);
    }


}

