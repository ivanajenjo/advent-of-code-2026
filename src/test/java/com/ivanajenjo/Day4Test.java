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

    @Test
    void part2TestData() {
        String input = """
                rro??
                ?g
                ?g???
                ??r?????
                ??g?
                ??
                yy?v?o
                ???v
                b?g??
                ?y??v?or
                ????r?o
                ??
                ?????
                ?r??v?r""";
        Day4.part2(input);
    }

    @Test
    void part2RealData() throws IOException {
        String input = new ClassPathResource("day4.txt").getContentAsString(StandardCharsets.UTF_8);
        Day4.part2(input);
    }
}
