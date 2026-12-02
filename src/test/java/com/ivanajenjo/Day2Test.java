package com.ivanajenjo;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

class Day2Test {

    @Test
    void part1TestData() {
        String input = "roygbv";

        System.out.println(Day2.part1(input));
    }

    @Test
    void part1RealData() throws IOException {
        String input = new ClassPathResource("day2.txt").getContentAsString(StandardCharsets.UTF_8);

        System.out.println(Day2.part1(input));
    }


    @Test
    void part2TestData() {
        String input = "vrvbvg";

        System.out.println(Day2.part2(input));
    }

    @Test
    void part2RealData() throws IOException {
        String input = new ClassPathResource("day2.txt").getContentAsString(StandardCharsets.UTF_8);

        System.out.println(Day2.part2(input));
    }

}