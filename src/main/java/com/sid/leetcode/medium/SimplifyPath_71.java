package com.sid.leetcode.medium;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 71 - Simplify Path
 *
 * Problem definition:
 * Convert an absolute Unix-style file path into its canonical simplified form.
 *
 * Input:
 * An absolute path string path.
 *
 * Expected output:
 * Return the canonical path beginning with exactly one slash.
 *
 * Rules and constraints:
 * Repeated slashes are treated as one separator. A single dot means the current directory; two dots move to the parent directory when possible. Directory names containing other dot characters are ordinary names.
 *
 * Example:
 * path = "/home//foo/"
 * "/home/foo".
 *
 * Solution overview:
 * Split path components and use a stack to process normal names and parent-directory moves. O(N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/simplify-path/
 */
public class SimplifyPath_71 {
    public String simplifyPath(String path) {
        if (path == null)
            throw new IllegalArgumentException("Path must not be null");
        Deque<String> stack = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals("."))
                continue;
            if (part.equals("..")) {
                if (!stack.isEmpty())
                    stack.removeLast();
            } else stack.addLast(part);
        }
        return "/" + String.join("/", stack);
    }

    public static void main(String[] args) {
        System.out.println(new SimplifyPath_71().simplifyPath("/home//foo/"));
        // /home/foo
    }
}
