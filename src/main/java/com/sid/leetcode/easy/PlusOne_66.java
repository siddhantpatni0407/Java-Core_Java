package com.sid.leetcode.easy;

/** LeetCode 66 - Plus One. Adds one from the least significant digit. */
public class PlusOne_66 {
    public int[] plusOne(int[] digits) {
        if(digits==null||digits.length==0) throw new IllegalArgumentException("Digits required");
        int[] result=digits.clone();
        for(int i=result.length-1;i>=0;i--){
            if(result[i]<0||result[i]>9) throw new IllegalArgumentException("Each value must be a digit");
            if(result[i]<9){result[i]++;return result;}
            result[i]=0;
        }
        int[] expanded=new int[result.length+1];
        expanded[0]=1;
        return expanded;
    }
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(new PlusOne_66().plusOne(new int[]{9,9,9}))); // [1,0,0,0]
    }
}
