package com.ivanajenjo;

import java.util.*;

public class Day6 {

    static void part1(String input){
        Map<Integer, Set<Integer>> graph = parseGraph(input);

        List<Integer> corners = graph.entrySet().stream()
                .filter(e -> e.getValue().size() == 2)
                .map(Map.Entry::getKey)
                .toList();

        List<Map<Integer, Integer>> distances = corners.stream()
                .map(c -> bfs(graph, c))
                .toList();

        List<Integer> centers = graph.keySet().stream()
                .filter(node -> distances.stream()
                        .map(d -> d.get(node))
                        .distinct()
                        .count() == 1)
                .toList();
        System.out.println(centers.get(0));
    }

    static Map<Integer, Set<Integer>> parseGraph(String input){
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        for (String line : input.split("\n")) {
            String[] split = line.split("-", 2);
            Integer headConnection = Integer.parseInt(split[0]);
            graph.computeIfAbsent(headConnection, k -> new HashSet<>());

            for (String tailConnection : split[1].split(",")) {
                int other = Integer.parseInt(tailConnection.strip());
                graph.computeIfAbsent(headConnection, k -> new HashSet<>()).add(other);
                graph.computeIfAbsent(other, k -> new HashSet<>()).add(headConnection);
            }
        }
        return graph;
    }

    static Map<Integer, Integer> bfs(Map<Integer, Set<Integer>> graph, int start) {
        Map<Integer, Integer> dist = new HashMap<>();
        Deque<Integer> queue = new ArrayDeque<>();
        dist.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int next : graph.get(current)) {
                if (!dist.containsKey(next)) {
                    dist.put(next, dist.get(current) + 1);
                    queue.add(next);
                }
            }
        }
        return dist;
    }
}
