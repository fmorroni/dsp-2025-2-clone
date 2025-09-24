package edu.itba.class7.decorator;

public class DecoratorExample {
	public static void main(String[] args) {
		final var submission = new Submission("12345", "My Assignment", "This is the content of my assignment.");
		final var wikipediaSubmission = new Submission("67890", "Wikipedia Article",
				"This is a Wikipedia article content, copy paste from wikipedia");
		final var javaSubmission = new Submission("67890", "Java Patterns Article",
				"This is an article about java patterns. Decorator, Singleton, Factory, Observer, Strategy. "
						+ "Other useful patterns are Adapter, Facade, Proxy, Command, Chain of Responsibility.");

		final var submissionProcessor = new SubmissionProcessor(SubmissionAnalytics::analyzeKeywords,
				SubmissionAnalytics::calculateReadability, SubmissionAnalytics::checkPlagiarism);
		System.out.println(submissionProcessor.process(wikipediaSubmission));
		System.out.println(submissionProcessor.process(javaSubmission));
		System.out.println(submissionProcessor.process(submission));

	}
}
