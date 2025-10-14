package edu.itba.class8.exchange.http;

public interface HttpClient {
	<T> HttpResponse<T> get(HttpRequest<T> request);
}
