package com.sid.java21.features.preview;
import static java.lang.StringTemplate.STR;
/** Java 21 preview: String Templates (JEP 430, first preview).
 * Compile/run with --enable-preview --release 21. String Templates were later withdrawn,
 * so this is a historical preview example, not a supported final Java feature.
 */
@SuppressWarnings("preview")
public class StringTemplatesExample {
 public static void main(String[] args) {
  String name="Java";
  int version=21;
  String message=STR."Welcome to \{name} \{version}";
  System.out.println(message);
 }
}