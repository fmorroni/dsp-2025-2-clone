package edu.itba.class7.decorator;

import java.util.function.Function;
import java.util.stream.Stream;

public class SubmissionProcessor {

	private final Function<SubmissionReport, SubmissionReport> analyticsMethods;

	@SafeVarargs
	SubmissionProcessor(final Function<SubmissionReport, SubmissionReport>... analyticsMethods) {
		this.analyticsMethods = Stream.of(analyticsMethods).reduce(Function.identity(), Function::andThen);
	}

	SubmissionReport process(Submission submission) {
		final var report = SubmissionReport.from(submission);
		return this.analyticsMethods.apply(report);
	}
}
