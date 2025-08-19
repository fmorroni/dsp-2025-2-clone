package edu.itba.class1.exchange;

import java.util.Map;

public interface HttpClient {

	HttpResponse get(String url, Map<String, Object> queryParams, Map<String, String> headers);
}
