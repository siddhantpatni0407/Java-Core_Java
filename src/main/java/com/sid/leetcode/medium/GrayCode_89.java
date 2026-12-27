package com.sid.leetcode.medium;
import java.util.ArrayList;
import java.util.List;

/** LeetCode 89 - Gray Code. Builds reflected binary Gray-code sequence. */
public class GrayCode_89 {
    public List<Integer> grayCode(int n) {
        if(n<0||n>16)throw new IllegalArgumentException("n must be between 0 and 16");
        List<Integer> result=new ArrayList<>();result.add(0);
        for(int bit=0;bit<n;bit++){
            int prefix=1<<bit;
            for(int i=result.size()-1;i>=0;i--)result.add(prefix|result.get(i));
        }
        return result;
    }
    public static void main(String[] args) {System.out.println(new GrayCode_89().grayCode(2));}
}
