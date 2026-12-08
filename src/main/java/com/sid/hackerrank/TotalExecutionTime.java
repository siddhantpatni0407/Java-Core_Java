package com.sid.hackerrank;

import java.util.Arrays;
import java.util.List;

/**
 * Calculates the sum of individual task durations.
 * Overlapping tasks are counted separately.
 */
public class TotalExecutionTime {

    public static class Task {
        private final int startTime;
        private final int endTime;

        public Task(int startTime, int endTime) {
            if (endTime < startTime) {
                throw new IllegalArgumentException("End time cannot be before start time");
            }
            this.startTime = startTime;
            this.endTime = endTime;
        }

        public int getDuration() {
            return endTime - startTime;
        }
    }

    public static long getTotalExecutionTime(List<Task> tasks) {
        if (tasks == null) {
            throw new IllegalArgumentException("Tasks must not be null");
        }
        return tasks.stream().mapToLong(Task::getDuration).sum();
    }

    public static void main(String[] args) {
        List<Task> tasks = Arrays.asList(
                new Task(1, 5),
                new Task(2, 7),
                new Task(4, 9)
        );
        System.out.println("Total task execution time: " + getTotalExecutionTime(tasks));
    }
}
