package edu.itba.class11.exchange.domain.com.http;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record HttpResponse<T>(T data, int statusCode, String statusMessage) {
  public static <T> HttpResponse<T> error(final T data, final String message) {
    return new HttpResponse<>(data, HttpStatus.INTERNAL_SERVER_ERROR.value(), message);
  }
}
