package edu.itba.class8.exchange;

import edu.itba.class8.exchange.application.exchangerate.ExchangeApiConfig;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;

public abstract class IntegrationTest {

	protected MockWebServer mockWebServer;

	protected ExchangeApiConfig exchangeApiConfig;

	@BeforeEach
	void setUp() throws IOException {
		this.mockWebServer = new MockWebServer();
		this.mockWebServer.start(65432);
		this.exchangeApiConfig = new ExchangeApiConfig(this.mockWebServer.url("/").toString(), "dummyApiKey");
	}

	@AfterEach
	void tearDown() throws IOException {
		this.mockWebServer.shutdown();
	}

}
