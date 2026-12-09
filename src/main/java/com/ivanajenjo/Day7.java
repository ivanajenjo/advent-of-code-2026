package com.ivanajenjo;

import java.util.List;

public class Day7 {

    static void part1(String input) {
        List<Instruction> instructions = parseInstructions(input);

        System.out.println("Instructions Parsed");
    }

    static void part2(String input) {
        // TODO
    }

    private static List<Instruction> parseInstructions(String input) {
        return input.lines()
                .map(String::strip)
                .filter(line -> !line.isEmpty())
                .map(Day7::parseInstruction)
                .toList();
    }

    private static Instruction parseInstruction(String line) {
        String[] split = line.split("is", 2);
        String name = split[0].strip();

        InstructionType type = parseInstructionType(split[1].strip());

        return buildInstructionWithNameAndType(name, type, split[1].strip());
    }

    private static Instruction buildInstructionWithNameAndType(String name, InstructionType type, String strip) {
        return switch (type) {
            case AT -> {
                String[] split = strip.split("at", 2);
                String[] coordinates = split[1].strip().split(",", 2);
                int x = Integer.parseInt(coordinates[0].strip());
                int y = Integer.parseInt(coordinates[1].strip());
                yield new Instruction(name, type, null, null, x, y);
            }
            case FROM -> {
                String[] split = strip.split("from", 2);
                String[] coordinates = split[0].strip().split(",", 2);
                int x = Integer.parseInt(coordinates[0].strip());
                int y = Integer.parseInt(coordinates[1].strip());
                String reference = split[1].strip();
                yield new Instruction(name, type, reference, null, x, y);
            }
            case BETWEEN -> {
                String[] split = strip.split("between", 2);
                String[] references = split[1].strip().split("and", 2);
                String reference1 = references[0].strip();
                String reference2 = references[1].strip();
                yield new Instruction(name, type, reference1, reference2, 0, 0);
            }
        };
    }

    private static InstructionType parseInstructionType(String instructionBody) {
        if (instructionBody.contains("at")) {
            return InstructionType.AT;
        } else if (instructionBody.contains("from")) {
            return InstructionType.FROM;
        } else if (instructionBody.contains("between")) {
            return InstructionType.BETWEEN;
        }
        return null;
    }

}

    enum InstructionType {
    AT,
    FROM,
    BETWEEN
}

record Instruction (String name, InstructionType type, String reference1, String reference2, int x, int y) {
    public Instruction(String name, InstructionType type, String reference1, String reference2, int x, int y) {
        this.name = name;
        this.type = type;
        this.reference1 = reference1;
        this.reference2 = reference2;
        this.x = x;
        this.y = y;
    }
}