package edu.itba.class8.exchange.domain.http;

public interface HttpClient {
	<T> HttpResponse<T> get(HttpRequest<T> request);
}
