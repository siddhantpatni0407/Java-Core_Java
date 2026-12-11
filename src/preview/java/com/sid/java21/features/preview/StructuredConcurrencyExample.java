package com.sid.java21.features.preview;
import java.util.concurrent.StructuredTaskScope;
/** Java 21 preview: structured concurrency (JEP 453).
 * Compile/run with --enable-preview --release 21.
 */
@SuppressWarnings("preview")
public class StructuredConcurrencyExample {
 public static void main(String[] args) throws Exception {
  try(var scope=new StructuredTaskScope.ShutdownOnFailure()) {
   var first=scope.fork(()->{Thread.sleep(100);return 42;});
   var second=scope.fork(()->{Thread.sleep(150);return 58;});
   scope.join();
   scope.throwIfFailed();
   System.out.println("Sum: "+(first.get()+second.get()));
  }
 }
}