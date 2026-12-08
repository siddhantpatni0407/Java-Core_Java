package com.sid.interview_questions;
import java.util.Arrays;

/** Find median; for even-sized arrays, average the two middle values. */
public class FindMedian {
    public static double findMedian(int[] numbers) {
        if(numbers==null || numbers.length==0)
            throw new IllegalArgumentException("Input array must not be null or empty");
        int[] sorted=Arrays.copyOf(numbers,numbers.length);
        Arrays.sort(sorted);
        int middle=sorted.length/2;
        if(sorted.length%2==1) return sorted[middle];
        return ((long)sorted[middle-1]+sorted[middle])/2.0;
    }
    public static void main(String[] args) {
        System.out.println("Median: "+findMedian(new int[]{7,1,3,5,9}));
        System.out.println("Median: "+findMedian(new int[]{7,1,3,5}));
    }
}
