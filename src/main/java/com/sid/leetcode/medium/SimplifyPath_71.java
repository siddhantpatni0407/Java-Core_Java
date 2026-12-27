package com.sid.leetcode.medium;
import java.util.ArrayDeque;
import java.util.Deque;

/** LeetCode 71 - Simplify Path. Uses a stack of canonical path components. */
public class SimplifyPath_71 {
    public String simplifyPath(String path) {
        if(path==null) throw new IllegalArgumentException("Path must not be null");
        Deque<String> stack=new ArrayDeque<>();
        for(String part:path.split("/")){
            if(part.isEmpty()||part.equals(".")) continue;
            if(part.equals("..")){if(!stack.isEmpty())stack.removeLast();}
            else stack.addLast(part);
        }
        return "/"+String.join("/",stack);
    }
    public static void main(String[] args) {
        System.out.println(new SimplifyPath_71().simplifyPath("/home//foo/")); // /home/foo
    }
}
