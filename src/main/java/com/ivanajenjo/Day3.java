package com.ivanajenjo;

public class Day3 {
    static void part1(String input){
        int squares = 0;

        int forestHeight = input.split("\n").length;
        int forestWidth = input.split("\n")[0].length();

        boolean[][] forest = new boolean[forestHeight][forestWidth];

        for (int i = 0; i < forestHeight; i++) {
            String row = input.split("\n")[i];
            for (int j = 0; j < forestWidth; j++) {
                forest[i][j] = row.charAt(j) == '#';
            }
        }

        for (int i = 0; i < forestHeight; i++){
            for (int j = 0; j < forestWidth; j++){
                if (!forest[i][j])
                    continue;
                for (int d = 1; i + d < forestHeight; d++) {
                    if (isTree(forest, i, j + d) &&
                    isTree(forest, i + d, j) &&
                    isTree(forest, i+d, j+d)){
                        squares++;
                    }
                }
            }
        }
        System.out.println(squares);
    }

    static void part2(String input){
        int squares = 0;

        int forestHeight = input.split("\n").length;
        int forestWidth = input.split("\n")[0].length();

        boolean[][] forest = new boolean[forestHeight][forestWidth];

        for (int i = 0; i < forestHeight; i++) {
            String row = input.split("\n")[i];
            for (int j = 0; j < forestWidth; j++) {
                forest[i][j] = row.charAt(j) == '#';
            }
        }

        for (int i = 0; i < forestHeight; i++){
            for (int j = 0; j < forestWidth; j++){
                for (int d = 1; i + d < forestHeight && j + d < forestWidth; d++) {
                    for (int k = 0; k < d; k++) {
                        if (isTree(forest, i, j + k) &&
                                isTree(forest, i + k, j + d) &&
                                isTree(forest, i + d, j + d - k) &&
                                isTree(forest, i + d - k, j)){
                            squares++;
                        }
                    }
                }
            }
        }
        System.out.println(squares);
    }

    static boolean isTree(boolean[][] forest, int i, int j){
        return i >= 0 && i < forest.length && j >= 0 && j < forest[i].length && forest[i][j];
    }
}
