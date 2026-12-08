package com.sid.hackerrank;

import java.util.Arrays;

/**
 * HackerRank: Left Rotation.
 * Rotates an array left by d positions.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N) for the returned array.
 */
public class LeftRotation {

    public static int[] rotateLeft(int[] values, int rotations) {
        if (values == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        if (values.length == 0) {
            return new int[0];
        }

        int shift = Math.floorMod(rotations, values.length);
        int[] rotated = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            rotated[i] = values[(i + shift) % values.length];
        }
        return rotated;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(rotateLeft(values, 2)));
    }
}
