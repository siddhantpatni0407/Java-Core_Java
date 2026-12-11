package com.sid.java21.features.preview;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.StructuredTaskScope;
/** Java 21 preview: run independent HTTP requests in one structured task scope (JEP 453).
 * Compile/run with --enable-preview --release 21.
 */
@SuppressWarnings("preview")
public class ConcurrentAPICallsExample {
 public static void main(String[] args) throws Exception {
  HttpClient client=HttpClient.newHttpClient();
  try(var scope=new StructuredTaskScope.ShutdownOnFailure()) {
   var first=scope.fork(()->fetch(client,"https://jsonplaceholder.typicode.com/posts/1"));
   var second=scope.fork(()->fetch(client,"https://jsonplaceholder.typicode.com/posts/2"));
   scope.join();
   scope.throwIfFailed();
   System.out.println("First response: "+first.get());
   System.out.println("Second response: "+second.get());
  }
 }
 private static String fetch(HttpClient client,String url) throws Exception {
  HttpRequest request=HttpRequest.newBuilder(URI.create(url)).GET().build();
  return client.send(request,HttpResponse.BodyHandlers.ofString()).body();
 }
}