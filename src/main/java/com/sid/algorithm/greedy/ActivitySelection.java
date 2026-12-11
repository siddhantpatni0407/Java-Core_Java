package com.sid.algorithm.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/** Select the maximum number of mutually compatible activities. O(n log n) due to sorting. */
public class ActivitySelection {
    public record Activity(int start, int finish) {}

    public static List<Activity> select(Activity[] activities) {
        Activity[] sorted = Arrays.copyOf(activities, activities.length);
        Arrays.sort(sorted, Comparator.comparingInt(Activity::finish));
        List<Activity> selected = new ArrayList<>();
        int lastFinish = Integer.MIN_VALUE;
        for (Activity activity : sorted) {
            if (activity.start() >= lastFinish) {
                selected.add(activity);
                lastFinish = activity.finish();
            }
        }
        return selected;
    }

    public static void main(String[] args) {
        Activity[] activities = {new Activity(1, 2), new Activity(3, 4),
                new Activity(0, 6), new Activity(5, 7), new Activity(8, 9)};
        System.out.println(select(activities));
    }
}
