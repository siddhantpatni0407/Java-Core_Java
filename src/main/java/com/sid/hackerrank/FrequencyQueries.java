package com.sid.hackerrank;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** HackerRank: Frequency Queries. Expected O(Q) time and O(Q) space. */
public class FrequencyQueries {
    public static List<Integer> freqQuery(int[][] queries) {
        if (queries == null) throw new IllegalArgumentException("Queries must not be null");
        Map<Integer, Integer> valueFrequency = new HashMap<>();
        Map<Integer, Integer> frequencyCount = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for (int[] query : queries) {
            if (query == null || query.length != 2)
                throw new IllegalArgumentException("Each query must have two integers");
            int operation = query[0], value = query[1];
            if (operation == 1 || operation == 2) {
                int oldFrequency = valueFrequency.getOrDefault(value, 0);
                if (operation == 2 && oldFrequency == 0) continue;
                if (oldFrequency > 0) adjust(frequencyCount, oldFrequency, -1);
                int newFrequency = operation == 1 ? oldFrequency + 1 : oldFrequency - 1;
                if (newFrequency == 0) valueFrequency.remove(value);
                else {
                    valueFrequency.put(value, newFrequency);
                    adjust(frequencyCount, newFrequency, 1);
                }
            } else if (operation == 3) {
                result.add(frequencyCount.getOrDefault(value, 0) > 0 ? 1 : 0);
            } else {
                throw new IllegalArgumentException("Unsupported operation: " + operation);
            }
        }
        return result;
    }

    private static void adjust(Map<Integer, Integer> counts, int frequency, int delta) {
        int updated = counts.getOrDefault(frequency, 0) + delta;
        if (updated == 0) counts.remove(frequency);
        else counts.put(frequency, updated);
    }

    public static void main(String[] args) {
        int[][] queries = {{1,5},{1,6},{3,2},{1,10},{1,10},{1,6},{2,5},{3,2}};
        System.out.println(freqQuery(queries)); // [1, 1]
    }
}
