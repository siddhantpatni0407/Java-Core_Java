package com.sid.leetcode.medium;

/** LeetCode 79 - Word Search. DFS explores adjacent cells and backtracks after each path. */
public class WordSearch_79 {
    public boolean exist(char[][] board,String word) {
        if(word==null)return false;
        if(word.isEmpty())return true;
        if(board==null||board.length==0)return false;
        int cols=board[0].length;
        for(char[] row:board)if(row==null||row.length!=cols)throw new IllegalArgumentException("Board must be rectangular");
        boolean[][] visited=new boolean[board.length][cols];
        for(int r=0;r<board.length;r++)for(int c=0;c<cols;c++)
            if(search(board,word,0,r,c,visited))return true;
        return false;
    }
    private boolean search(char[][] board,String word,int index,int r,int c,boolean[][] seen) {
        if(index==word.length())return true;
        if(r<0||r>=board.length||c<0||c>=board[0].length||seen[r][c]||board[r][c]!=word.charAt(index))return false;
        seen[r][c]=true;
        boolean found=search(board,word,index+1,r+1,c,seen)||search(board,word,index+1,r-1,c,seen)
                ||search(board,word,index+1,r,c+1,seen)||search(board,word,index+1,r,c-1,seen);
        seen[r][c]=false;
        return found;
    }
    public static void main(String[] args) {
        char[][] b={{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
        System.out.println(new WordSearch_79().exist(b,"ABCCED")); // true
    }
}
