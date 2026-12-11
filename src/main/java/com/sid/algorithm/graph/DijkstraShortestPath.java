package com.sid.algorithm.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/** Dijkstra shortest paths for a directed, non-negative weighted graph. */
public class DijkstraShortestPath {
    private record Edge(int destination, int weight) {}
    private record NodeDistance(int node, long distance) {}

    public static long[] shortestPaths(int vertices, int[][] edges, int source) {
        if (vertices <= 0 || source < 0 || source >= vertices) {
            throw new IllegalArgumentException("Invalid vertex count or source");
        }
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            if (edge[2] < 0) throw new IllegalArgumentException("Dijkstra requires non-negative weights");
            graph.get(edge[0]).add(new Edge(edge[1], edge[2]));
        }

        long[] distance = new long[vertices];
        Arrays.fill(distance, Long.MAX_VALUE);
        distance[source] = 0;
        PriorityQueue<NodeDistance> queue =
                new PriorityQueue<>(java.util.Comparator.comparingLong(NodeDistance::distance));
        queue.offer(new NodeDistance(source, 0));

        while (!queue.isEmpty()) {
            NodeDistance current = queue.poll();
            if (current.distance() != distance[current.node()]) continue;
            for (Edge edge : graph.get(current.node())) {
                long candidate = current.distance() + edge.weight();
                if (candidate < distance[edge.destination()]) {
                    distance[edge.destination()] = candidate;
                    queue.offer(new NodeDistance(edge.destination(), candidate));
                }
            }
        }
        return distance;
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}, {2, 3, 5}};
        System.out.println(Arrays.toString(shortestPaths(4, edges, 0)));
    }
}
