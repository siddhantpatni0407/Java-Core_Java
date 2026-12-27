package com.sid.leetcode.hard;
import java.util.HashMap;
import java.util.Map;

/** LeetCode 76 - Minimum Window Substring. Sliding window with character counts. */
public class MinimumWindowSubstring_76 {
    public String minWindow(String s,String t) {
        if(s==null||t==null||t.isEmpty()||s.length()<t.length())return "";
        Map<Character,Integer> need=new HashMap<>();
        for(char ch:t.toCharArray())need.merge(ch,1,Integer::sum);
        int missing=t.length(),left=0,bestStart=0,bestLength=Integer.MAX_VALUE;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(need.containsKey(ch)){
                if(need.get(ch)>0)missing--;
                need.put(ch,need.get(ch)-1);
            }
            while(missing==0){
                int length=right-left+1;
                if(length<bestLength){bestLength=length;bestStart=left;}
                char remove=s.charAt(left++);
                if(need.containsKey(remove)){
                    need.put(remove,need.get(remove)+1);
                    if(need.get(remove)>0)missing++;
                }
            }
        }
        return bestLength==Integer.MAX_VALUE?"":s.substring(bestStart,bestStart+bestLength);
    }
    public static void main(String[] args) {
        System.out.println(new MinimumWindowSubstring_76().minWindow("ADOBECODEBANC","ABC")); // BANC
    }
}
