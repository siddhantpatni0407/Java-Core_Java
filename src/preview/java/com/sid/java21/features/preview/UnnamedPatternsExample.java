package com.sid.java21.features.preview;
/** Java 21 preview: unnamed patterns and variables (JEP 443).
 * Compile/run with --enable-preview --release 21.
 */
@SuppressWarnings("preview")
public class UnnamedPatternsExample {
 record Point(int x,int y) {}
 static String describe(Object value) {
  return switch(value) {
   case Point(int x, _) -> "Point on x="+x;
   case String _ -> "A string";
   default -> "Other";
  };
 }
 public static void main(String[] args) {
  System.out.println(describe(new Point(10,20)));
  System.out.println(describe("Java"));
 }
}