package edu.itba.class8.exchange.domain.http;

import lombok.Builder;

@Builder
public record HttpResponse<T>(T data, int statusCode, String statusMessage) {
	public static <T> HttpResponse<T> error(final T data, final String message) {
		return new HttpResponse<>(data, 500, message);
	}
}
