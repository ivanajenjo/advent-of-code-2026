package com.ivanajenjo;

public class Day2 {

    static final String CICLE = "roygbv";

    static long part1(String programa) {
        int n = CICLE.length();
        int pos = 0; // empieza en rojo
        long total = 0;

        for (char c : programa.toCharArray()) {
            int destino = CICLE.indexOf(c);
            if (destino == -1) continue;
            int distancia = Math.floorMod(destino - pos, n);
            if (distancia == 0) distancia = n;
            total += distancia;
            pos = destino;
        }
        return total;
    }

    static long part2(String programa) {
        int n = CICLE.length();

        long[] cuenta = new long[n];
        long restantes = 0;
        for (char c : programa.toCharArray()) {
            int i = CICLE.indexOf(c);
            if (i == -1) continue;
            cuenta[i]++;
            restantes++;
        }

        int pos = 0;
        long total = 0;

        while (restantes > 0) {
            for (int d = n; d >= 1; d--) {
                int destino = (pos + d) % n;
                if (cuenta[destino] > 0) {
                    total += d + n * (cuenta[destino] - 1);
                    restantes -= cuenta[destino];
                    cuenta[destino] = 0;
                    pos = destino;
                    break;
                }
            }
        }
        return total;
    }
}
