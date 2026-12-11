package com.sid.data_structure.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Problem: Represent an undirected graph with an adjacency list and traverse it
 * using Breadth-First Search (BFS) and Depth-First Search (DFS).
 *
 * BFS/DFS time complexity: O(V + E); adjacency-list space: O(V + E).
 */
public class GraphTraversal {

    private final Map<Integer, Set<Integer>> adjacencyList = new LinkedHashMap<>();

    public void addVertex(int vertex) {
        adjacencyList.computeIfAbsent(vertex, ignored -> new LinkedHashSet<>());
    }

    public void addEdge(int first, int second) {
        addVertex(first);
        addVertex(second);
        adjacencyList.get(first).add(second);
        adjacencyList.get(second).add(first);
    }

    public List<Integer> breadthFirstSearch(int start) {
        if (!adjacencyList.containsKey(start)) {
            return List.of();
        }

        List<Integer> traversal = new ArrayList<>();
        Set<Integer> visited = new LinkedHashSet<>();
        Deque<Integer> queue = new ArrayDeque<>();

        visited.add(start);
        queue.addLast(start);

        while (!queue.isEmpty()) {
            int vertex = queue.removeFirst();
            traversal.add(vertex);

            for (int neighbor : adjacencyList.get(vertex)) {
                if (visited.add(neighbor)) {
                    queue.addLast(neighbor);
                }
            }
        }
        return traversal;
    }

    public List<Integer> depthFirstSearch(int start) {
        if (!adjacencyList.containsKey(start)) {
            return List.of();
        }

        List<Integer> traversal = new ArrayList<>();
        Set<Integer> visited = new LinkedHashSet<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int vertex = stack.pop();
            if (!visited.add(vertex)) {
                continue;
            }
            traversal.add(vertex);

            List<Integer> neighbors = new ArrayList<>(adjacencyList.get(vertex));
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                if (!visited.contains(neighbors.get(i))) {
                    stack.push(neighbors.get(i));
                }
            }
        }
        return traversal;
    }

    public static void main(String[] args) {
        GraphTraversal graph = new GraphTraversal();
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(2, 5);
        graph.addEdge(3, 6);

        System.out.println("BFS from 1: " + graph.breadthFirstSearch(1));
        System.out.println("DFS from 1: " + graph.depthFirstSearch(1));
    }
}
