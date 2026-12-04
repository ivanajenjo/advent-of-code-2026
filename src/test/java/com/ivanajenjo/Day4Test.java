package com.ivanajenjo;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Day4Test {


    @Test
    void part1TestData() {
        String input = "rgbrgbrgbr";
        Day4.part1(input);
    }

    @Test
    void part1RealData() throws IOException {
        String input = new ClassPathResource("day4.txt").getContentAsString(StandardCharsets.UTF_8);
        Day4.part1(input);
    }
}
