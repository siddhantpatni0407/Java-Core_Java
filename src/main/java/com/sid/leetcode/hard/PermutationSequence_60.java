package com.sid.leetcode.hard;

/** LeetCode 60 - Permutation Sequence. Uses factorial number-system indexing. */
public class PermutationSequence_60 {
    public String getPermutation(int n, int k) {
        if (n < 1 || n > 9) throw new IllegalArgumentException("n must be between 1 and 9");
        int[] factorial = new int[n+1];
        factorial[0]=1;
        for (int i=1;i<=n;i++) factorial[i]=factorial[i-1]*i;
        if (k < 1 || k > factorial[n]) throw new IllegalArgumentException("k is out of range");

        java.util.List<Integer> numbers = new java.util.ArrayList<>();
        for (int i=1;i<=n;i++) numbers.add(i);
        int index=k-1;
        StringBuilder result=new StringBuilder();
        for (int remaining=n;remaining>0;remaining--) {
            int block=factorial[remaining-1];
            int selected=index/block;
            result.append(numbers.remove(selected));
            index%=block;
        }
        return result.toString();
    }
    public static void main(String[] args) {
        System.out.println(new PermutationSequence_60().getPermutation(3,3)); // 213
    }
}
