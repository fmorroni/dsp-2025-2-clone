package edu.itba.class11.exchange.domain.com.http;

public interface HttpClient {
  <T> HttpResponse<T> get(HttpRequest<T> request);
}
