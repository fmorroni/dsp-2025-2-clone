package edu.itba.class11.exchange.httpclient;

import edu.itba.class11.exchange.domain.com.http.HttpClient;
import edu.itba.class11.exchange.domain.com.http.HttpRequest;
import edu.itba.class11.exchange.domain.com.http.HttpResponse;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "http.client", havingValue = "resttemplate")
public class RestTemplateHttpClient implements HttpClient {

  private RestTemplate restTemplate;

  private final RestTemplateBuilder restTemplateBuilder;

  @PostConstruct
  void initRestTemplate() {
    this.restTemplate = this.restTemplateBuilder.build();
  }

  @Override
  public <T> HttpResponse<T> get(final HttpRequest<T> request) {
    log.info("GET using RestTemplate request to: {}", request.endpoint());
    final var headers = new HttpHeaders(MultiValueMap.fromSingleValue(request.headers()));
    final var requestEntity = new HttpEntity<>(headers);
    final var url = UriComponentsBuilder.fromUriString(request.endpoint())
        .queryParams(MultiValueMap.fromSingleValue(request.stringParams())).encode().toUriString();

    try {
      final var responseEntity = this.restTemplate.exchange(url, HttpMethod.GET, requestEntity,
          request.responseType());
      if (responseEntity.getStatusCode().isError()) {
        log.error("Error code {} calling {} in RestTemplate as HTTP client", responseEntity.getStatusCode(),
            url);
        return HttpResponse.error(request.onError(), responseEntity.getStatusCode().toString());
      }
      return HttpResponse.<T>builder().data(responseEntity.getBody())
          .statusMessage(responseEntity.getStatusCode().toString()).build();
    } catch (final RestClientResponseException e) {
      log.error("Error calling {} in RestTemplate as HTTP client", url, e);
      return HttpResponse.error(request.onError(), e.getMessage());
    }
  }
}
