package edu.itba.class11.exchange.httpclient;

import com.google.gson.Gson;
import edu.itba.class11.exchange.domain.com.http.HttpClient;
import edu.itba.class11.exchange.domain.com.http.HttpRequest;
import edu.itba.class11.exchange.domain.com.http.HttpResponse;
import kong.unirest.core.Unirest;
import kong.unirest.core.UnirestException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@ConditionalOnProperty(name = "http.client", havingValue = "unirest", matchIfMissing = true)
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
