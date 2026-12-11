package com.sid.java21.features.preview;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
/** Java 21 preview: Foreign Function & Memory API (JEP 442).
 * Compile/run with --enable-preview --release 21.
 */
@SuppressWarnings("preview")
public class ForeignAPIExample {
 public static void main(String[] args) {
  try(Arena arena=Arena.ofConfined()) {
   MemorySegment memory=arena.allocate(ValueLayout.JAVA_INT);
   memory.set(ValueLayout.JAVA_INT,0,2021);
   System.out.println(memory.get(ValueLayout.JAVA_INT,0));
  }
 }
}