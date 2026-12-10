package com.ivanajenjo;

import java.util.List;
import java.util.stream.Stream;

public class Day8 {

    static void part1(String input) {
        ProgramParams programParams = parseParams(input);
        String passwordBuilder = buildPassword(programParams);

        String realPassword = passwordBuilder.substring(programParams.passwordStart() - 1, programParams.passwordStart() + programParams.passwordLength() - 1);
        System.out.println("Password: " + realPassword);
    }

    private static String buildPassword(ProgramParams programParams) {
        boolean isContinue = true;
        StringBuilder password = new StringBuilder();
        int step = 0;

        while (isContinue){
            if (step == 0){
                password.append(programParams.seed());
            }  else {
                password.append(buildStep(password.toString(), step));
            }
            step++;

            if (password.length() >= programParams.passwordLength() + programParams.passwordStart()){
                isContinue = false;
            }
        }
        return password.toString();
    }

    private static String buildStep(String password, int step) {
        String substringStep = password.substring(step - 1, step + step - 1);
        return new StringBuilder(substringStep).reverse().toString();
    }

    static void part2(String input) {
        // TODO
    }

    private static ProgramParams parseParams(String input) {
        List<String> lines = input.lines().toList();
        String seedString = lines.get(0);
        String[] seedParts = seedString.split(": ");
        String seed = seedParts[1];

        String passwordStartString = lines.get(1);
        String[] passwordStartParts = passwordStartString.split(": ");
        Integer passwordStart = Integer.parseInt(passwordStartParts[1]);

        String passwordLengthString = lines.get(2);
        String[] passwordLengthParts = passwordLengthString.split(": ");
        Integer passwordLength = Integer.parseInt(passwordLengthParts[1]);

        return new ProgramParams(seed, passwordStart, passwordLength);
    }
}

record ProgramParams(String seed, Integer passwordStart, Integer passwordLength) {}
