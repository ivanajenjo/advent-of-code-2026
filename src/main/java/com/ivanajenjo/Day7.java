package com.ivanajenjo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day7 {

    static void part1(String input) {
        List<Instruction> instructions = parseInstructions(input);
        System.out.println("Instructions Parsed");
        Map<String, Point> points = parsePointsAndSearch(instructions, "SHOVEL");
        System.out.println("Shovel found at: " + points.get("SHOVEL").x()
        + "," + points.get("SHOVEL").y());
    }

    static void part2(String input) {
        List<Instruction> instructions = parseInstructions(input);
        System.out.println("Instructions Parsed");
        Map<String, Point> points = parsePointsAndSearch(instructions, "X");
        System.out.println("X found at: " + points.get("X").x()
                + "," + points.get("X").y());
    }

    private static Map<String, Point> parsePointsAndSearch(List<Instruction> instructions, String target) {
        Map<String, Point> points = new HashMap<>();
        ArrayList<Instruction> pendingInstructions = new ArrayList<>(instructions);
        Boolean targetFound = false;

        int lastPendingSize = -1;

        while (!pendingInstructions.isEmpty() && !targetFound) {
            System.out.println("Pending Instructions: " + pendingInstructions.size());
            if (pendingInstructions.size() == lastPendingSize) {
                System.out.println("No progress made, stopping.");
                break;
            }
            lastPendingSize = pendingInstructions.size();

            List<Instruction> instructionsToRemove = new ArrayList<>();
            for (Instruction instruction : pendingInstructions) {
                switch (instruction.type()) {
                    case AT -> {
                        points.put(instruction.name(), new Point(instruction.name(), instruction.x(), instruction.y()));
                        instructionsToRemove.add(instruction);
                    }
                    case FROM -> {
                        Point referencePoint = points.get(instruction.reference1());
                        if (referencePoint != null) {
                            buildReferencedPoint(referencePoint.x() + instruction.x(), referencePoint.y() + instruction.y(), points, instruction, instructionsToRemove);
                        }
                    }
                    case BETWEEN -> {
                        Point referencePoint1 = points.get(instruction.reference1());
                        Point referencePoint2 = points.get(instruction.reference2());
                        if (referencePoint1 != null && referencePoint2 != null) {
                            buildReferencedPoint((referencePoint1.x() + referencePoint2.x()) / 2, (referencePoint1.y() + referencePoint2.y()) / 2, points, instruction, instructionsToRemove);
                        }
                    }
                }
            }
            pendingInstructions.removeAll(instructionsToRemove);
            if (points.get(target) != null) {
                    targetFound = true;
            }
        }
        return points;
    }

    private static void buildReferencedPoint(int referencePoint1, int referencePoint11, Map<String, Point> points, Instruction instruction, List<Instruction> instructionsToRemove) {
        int x = referencePoint1;
        int y = referencePoint11;
        points.put(instruction.name(), new Point(instruction.name(), x, y));
        instructionsToRemove.add(instruction);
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

record Point (String name, int x, int y) {
}