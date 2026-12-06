package com.ivanajenjo;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Day6Test {

    @Test
    void part1TestData(){
        String input = """
                7-8
                6-9,8
                1-4,6
                5-7,6,2
                9-2,4
                3-1
                8-3"""
        ;

        Day6.part1(input);
    }

    @Test
    void part1RealData() throws IOException {
        String input = new ClassPathResource("day6.txt").getContentAsString(StandardCharsets.UTF_8);

        Day6.part1(input);
    }
}
