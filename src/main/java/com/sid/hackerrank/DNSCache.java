package com.sid.hackerrank;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Simulates URL lookups using an LRU DNS cache.
 * A cache hit costs cacheTime; a miss costs serverTime.
 * The returned list contains cumulative time after each lookup.
 */
public class DNSCache {

    public static List<Integer> getMinTime(int cacheSize, int cacheTime,
                                           int serverTime, List<String> urls) {
        if (cacheSize < 0 || cacheTime < 0 || serverTime < 0 || urls == null) {
            throw new IllegalArgumentException("Cache size, times and URLs must be valid");
        }

        Map<String, Boolean> cache = new LinkedHashMap<String, Boolean>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Boolean> eldest) {
                return size() > cacheSize;
            }
        };

        List<Integer> cumulativeTimes = new ArrayList<>();
        int totalTime = 0;

        for (String url : urls) {
            if (cache.containsKey(url)) {
                totalTime = Math.addExact(totalTime, cacheTime);
                cache.get(url); // Refresh access order for LRU.
            } else {
                totalTime = Math.addExact(totalTime, serverTime);
                if (cacheSize > 0) {
                    cache.put(url, Boolean.TRUE);
                }
            }
            cumulativeTimes.add(totalTime);
        }
        return cumulativeTimes;
    }

    public static void main(String[] args) {
        List<String> urls = List.of("a.com", "b.com", "a.com", "c.com", "b.com");
        System.out.println(getMinTime(2, 1, 5, urls));
    }
}
