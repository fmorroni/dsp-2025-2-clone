package edu.itba.class8.exchange.infrastructure;

import com.google.gson.Gson;
import edu.itba.class8.exchange.domain.http.HttpClient;
import edu.itba.class8.exchange.domain.http.HttpRequest;
import edu.itba.class8.exchange.domain.http.HttpResponse;
import kong.unirest.core.Unirest;
import kong.unirest.core.UnirestException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UniRestHttpClient implements HttpClient {

	@Override
	public <T> HttpResponse<T> get(final HttpRequest<T> request) {
		log.info("GET using Unirest request to: {}", request.endpoint());
		try {
			final var jsonResponse = Unirest.get(request.endpoint()).queryString(request.params())
					.headers(request.headers()).asJson();
			if (jsonResponse.getStatus() != 200) {
				return HttpResponse.error(request.onError(), jsonResponse.getStatusText());
			}
			final var typedResponse = new Gson().fromJson(jsonResponse.getBody().toString(), request.responseType());
			return HttpResponse.<T>builder().data(typedResponse).statusCode(jsonResponse.getStatus())
					.statusMessage(jsonResponse.getStatusText()).build();
		} catch (final UnirestException e) {
			return HttpResponse.error(request.onError(), e.getMessage());
		}
	}
}
