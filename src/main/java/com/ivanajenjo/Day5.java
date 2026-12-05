package com.ivanajenjo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day5 {


    static void part1(String input, int iterations) {
        List<Button> buttons = parseButtons(input);
        Set<Long> seen = explore(buttons, iterations);
        seen.stream().reduce(Long::sum).ifPresent(System.out::println);
    }

    static void part2(String input) {
        List<Button> buttons = parseButtons(input);
        List<Button> cappedButtons = new ArrayList<>();
        for (Button button : buttons) {
            cappedButtons.add(new Capped(button));
        }
        Set<Long> seen = explore(cappedButtons, Integer.MAX_VALUE);
        seen.stream().reduce(Long::sum).ifPresent(System.out::println);
    }

    static List<Button> parseButtons(String input){
        List<String> buttonStrings = new ArrayList<>();

        Matcher matcher = Pattern.compile("\\[(.*?)]").matcher(input);
        while (matcher.find()) {
            buttonStrings.add(matcher.group(1));
        }

        List<Button> buttons = new ArrayList<>();
        for (String buttonString : buttonStrings) {
            buttons.add(parseButton(buttonString));
        }
        return buttons;
    }

    static Button parseButton(String buttonString) {
        if (buttonString.equals("oct")){
            return new Oct();
        } else if (buttonString.equals("bksp")) {
            return new Backspace();
        } else if (buttonString.startsWith("*")) {
            return new Multiplier(Long.parseLong(buttonString.substring(1)));
        } else if (buttonString.startsWith("/")) {
            return new Divider(Long.parseLong(buttonString.substring(1)));
        } else if (buttonString.contains("->")) {
            String[] parts = buttonString.split("->");
            return new Replacer(Long.parseLong(parts[0]), Long.parseLong(parts[1]));
        } else {
            return new Appender(Long.parseLong(buttonString));
        }
    }

    static Set<Long> explore(List<Button> buttons, long iterations) {
        Set<Long> seen = new HashSet<>();
        seen.add(0L);
        Set<Long> frontier = new HashSet<>();
        frontier.add(0L);

        for (int i = 0; i < iterations && !frontier.isEmpty(); i++) {
            Set<Long> nextFrontier = new HashSet<>();
            for (long value : frontier) {
                for (Button button : buttons) {
                    long newValue = button.press(value);
                    if (!seen.contains(newValue)) {
                        seen.add(newValue);
                        nextFrontier.add(newValue);
                    }
                }
            }
            frontier = nextFrontier;
        }
        return seen;
    }
}

interface Button {
    long press(long value);
}

class Appender implements Button {
    private final long increment;

    Appender(long increment) {
        this.increment = increment;
    }

    @Override
    public long press(long currentValue) {
        StringBuilder sb = new StringBuilder();
        sb.append(currentValue);
        sb.append(increment);
        return Long.parseLong(sb.toString());
    }
}

class Multiplier implements Button {
    private final long multiplier;

    Multiplier(long multiplier) {
        this.multiplier = multiplier;
    }

    @Override
    public long press(long currentValue) {
        return currentValue * multiplier;
    }
}

class Divider implements Button {
    private final long divider;

    Divider(long divider) {
        this.divider = divider;
    }

    @Override
    public long press(long currentValue) {
        return currentValue / divider;
    }
}

class Replacer implements Button {
    private final long from;
    private final long to;

    Replacer(long from, long to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public long press(long currentValue) {
        String currentValueStr = String.valueOf(currentValue);
        String fromStr = String.valueOf(from);
        String toStr = String.valueOf(to);

        String replacedValueStr = currentValueStr.replace(fromStr, toStr);
        return Long.parseLong(replacedValueStr);
    }
}

class Oct implements Button {

    @Override
    public long press(long currentValue) {
        return Long.parseLong(Long.toOctalString(currentValue));
    }
}

class Backspace implements Button {

    @Override
    public long press(long currentValue) {
        String currentValueStr = String.valueOf(currentValue);
        if (currentValueStr.length() <= 1) {
            return 0;
        }
        String newValueStr = currentValueStr.substring(0, currentValueStr.length() - 1);
        return Long.parseLong(newValueStr);
    }
}

class Capped implements Button {
    private static final long MAX_DISPLAY = 9999;

    private final Button button;

    Capped(Button button) {
        this.button = button;
    }

    @Override
    public long press(long currentValue) {
        long result = button.press(currentValue);
        return result <= MAX_DISPLAY ? result : currentValue;
    }
}