package edu.itba.class4.call;

import edu.itba.class4.call.model.Call;
import edu.itba.class4.call.model.PhoneNumber;
import edu.itba.class4.call.model.cost.CallCostCalculatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CallTest {
	private Call localCall;
	private Call nationalCall;
	private Call internationalCall;
	@Mock
	private CallCostCalculatorService calculatorService;

	@BeforeEach
	void setUp() {
		final var localOrigin = PhoneNumber.builder().countryCode(54).areaCode(11).number(388477183).build();
		final var localDestination = PhoneNumber.builder().countryCode(54).areaCode(11).number(373213).build();
		final var nationalDestination = PhoneNumber.builder().countryCode(54).areaCode(351).number(49963523).build();
		final var internationalDestination = PhoneNumber.builder().countryCode(39).areaCode(73).number(97766354)
				.build();

		this.localCall = Call.builder().origin(localOrigin).destination(localDestination)
				.callCostCalculatorService(this.calculatorService).build();
		this.nationalCall = Call.builder().origin(localOrigin).destination(nationalDestination)
				.callCostCalculatorService(this.calculatorService).build();
		this.internationalCall = Call.builder().origin(localOrigin).destination(internationalDestination)
				.callCostCalculatorService(this.calculatorService).build();
	}

	@Test
	void calculateCostOfLocalCall() {
		when(this.calculatorService.calculateCost(this.localCall)).thenReturn(0.2);
		final double localCost = this.localCall.calculateCost();
		assertThat(localCost, is(0.2));
	}

	@Test
	void calculateCostOfNationalCall() {
		when(this.calculatorService.calculateCost(this.nationalCall)).thenReturn(0.5);
		final double nationalCost = this.nationalCall.calculateCost();
		assertThat(nationalCost, is(0.5));
	}

	@Test
	void calculateCostOfInternationalCall() {
		when(this.calculatorService.calculateCost(this.internationalCall)).thenReturn(1.0);
		final double internationalCost = this.internationalCall.calculateCost();
		assertThat(internationalCost, is(1.0));
	}

	@Test
	void isLocalReturnsTrueWhenCallIsLocal() {
		assertThat(this.localCall.isLocal(), is(true));
	}

	@Test
	void isLocalReturnsFalseWhenCallIsNational() {
		assertThat(this.nationalCall.isLocal(), is(false));
	}

	@Test
	void isLocalReturnsFalseWhenCallIsInternational() {
		assertThat(this.internationalCall.isLocal(), is(false));
	}

	@Test
	void isNationalReturnsTrueWhenCallIsNational() {
		assertThat(this.nationalCall.isNational(), is(true));
	}

	@Test
	void isInternationalReturnsTrueWhenCallIsInternational() {
		assertThat(this.internationalCall.isInternational(), is(true));
	}
}