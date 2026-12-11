package com.sid.java21.features.preview;
import java.lang.ScopedValue;
/** Java 21 preview: Scoped Values (JEP 446).
 * Compile/run with --enable-preview --release 21.
 */
@SuppressWarnings("preview")
public class ScopedValuesExample {
 private static final ScopedValue<String> REQUEST_ID=ScopedValue.newInstance();
 public static void main(String[] args) {
  ScopedValue.where(REQUEST_ID,"request-123").run(ScopedValuesExample::handleRequest);
 }
 private static void handleRequest(){System.out.println("Request ID: "+REQUEST_ID.get());}
}