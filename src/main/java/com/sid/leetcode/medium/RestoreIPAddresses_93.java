package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 93 - Restore IP Addresses
 *
 * Problem definition:
 * Insert three dots into a string of digits to form every valid IPv4 address obtainable without changing digit order.
 *
 * Input:
 * A string s containing decimal digits.
 *
 * Expected output:
 * Return all valid restored IPv4 addresses in any order.
 *
 * Rules and constraints:
 * An IPv4 address contains exactly four decimal segments. Each segment is from 0 through 255 and cannot have leading zeroes unless the segment is exactly 0. Each digit must be used once.
 *
 * Example:
 * s = "25525511135"
 * ["255.255.11.135", "255.255.111.35"].
 *
 * Solution overview:
 * Backtrack over segment lengths of one to three digits, pruning invalid ranges and leading zeroes. The search is bounded by the four-segment structure.
 *
 * Problem link:
 * https://leetcode.com/problems/restore-ip-addresses/
 */
public class RestoreIPAddresses_93 {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.length() < 4 || s.length() > 12)
            return result;
        backtrack(s, 0, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int index, int parts, List<String> current, List<String> out) {
        int remaining = s.length() - index, slots = 4 - parts;
        if (remaining < slots || remaining > slots * 3)
            return;
        if (parts == 4) {
            if (index == s.length())
                out.add(String.join(".", current));
            return;
        }
        for (int length = 1; length <= 3 && index + length <= s.length(); length++) {
            String part = s.substring(index, index + length);
            if (part.length() > 1 && part.charAt(0) == '0')
                break;
            int value = Integer.parseInt(part);
            if (value > 255)
                break;
            current.add(part);
            backtrack(s, index + length, parts + 1, current, out);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(new RestoreIPAddresses_93().restoreIpAddresses("25525511135"));
    }
}
