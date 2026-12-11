package com.sid.algorithm.recursion;

import java.util.ArrayList;
import java.util.List;

/** Generate the power set of an integer array using recursive include/exclude decisions. */
public class GenerateSubsets {
    public static List<List<Integer>> subsets(int[] values) {
        List<List<Integer>> result = new ArrayList<>();
        generate(0, values, new ArrayList<>(), result);
        return result;
    }

    private static void generate(int index, int[] values, List<Integer> current,
                                 List<List<Integer>> result) {
        if (index == values.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        generate(index + 1, values, current, result);
        current.add(values[index]);
        generate(index + 1, values, current, result);
        current.remove(current.size() - 1);
    }

    public static void main(String[] args) {
        System.out.println(subsets(new int[]{1, 2, 3}));
    }
}
