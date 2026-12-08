package com.sid.interview_questions;
import java.util.Arrays;

/** Calculate prefix sums using Java 8 Arrays.parallelPrefix(). */
public class CumulativeSum {
    public static int[] calculateCumulativeSum(int[] numbers) {
        if(numbers==null) throw new IllegalArgumentException("Input array must not be null");
        int[] result=Arrays.copyOf(numbers,numbers.length);
        Arrays.parallelPrefix(result,Integer::sum);
        return result;
    }
    public static void main(String[] args) {
        int[] numbers={1,2,3,4,5};
        System.out.println("Cumulative sum: "+Arrays.toString(calculateCumulativeSum(numbers)));
    }
}
