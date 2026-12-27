package com.sid.leetcode.hard;
import java.util.ArrayList;
import java.util.List;

/** LeetCode 68 - Text Justification. Greedily packs words then distributes spaces. */
public class TextJustification_68 {
    public List<String> fullJustify(String[] words,int maxWidth) {
        if(words==null||maxWidth<0) throw new IllegalArgumentException("Invalid input");
        List<String> result=new ArrayList<>();
        int i=0;
        while(i<words.length){
            int j=i+1,letters=words[i].length();
            while(j<words.length && letters+words[j].length()+(j-i)<=maxWidth){
                letters+=words[j].length();j++;
            }
            int gaps=j-i-1;
            StringBuilder line=new StringBuilder();
            if(j==words.length||gaps==0){
                for(int k=i;k<j;k++){
                    if(k>i) line.append(' ');
                    line.append(words[k]);
                }
                while(line.length()<maxWidth) line.append(' ');
            } else {
                int spaces=maxWidth-letters,each=spaces/gaps,extra=spaces%gaps;
                for(int k=i;k<j;k++){
                    line.append(words[k]);
                    if(k<j-1){
                        int count=each+(k-i<extra?1:0);
                        line.append(" ".repeat(count));
                    }
                }
            }
            result.add(line.toString());i=j;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(new TextJustification_68().fullJustify(new String[]{"This","is","an","example","of","text","justification."},16));
    }
}
