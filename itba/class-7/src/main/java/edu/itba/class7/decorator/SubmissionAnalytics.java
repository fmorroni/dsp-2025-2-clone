package edu.itba.class7.decorator;

import java.util.Arrays;

public final class SubmissionAnalytics {

	public static SubmissionReport checkPlagiarism(SubmissionReport report) {
		System.out.println("-> Running plagiarism check");
		final var isPlagiarized = report.content().toLowerCase().contains("copy paste from wikipedia");
		return report.appendToReport(isPlagiarized ? "FAIL: High similarity found." : "PASS: Original content.");
	}

	public static SubmissionReport calculateReadability(SubmissionReport report) {
		System.out.println("-> Calculating readability");
		final var wordCount = Arrays.stream(report.content().split("\\s+")).count();
		final var score = 100 - (wordCount / 10);
		return report.appendToReport(String.format("SCORE: %d (Target: >60 for general audience)", Math.max(0, score)));
	}

	public static SubmissionReport analyzeKeywords(SubmissionReport report) {
		System.out.println("-> Analyzing keywords");
		final long keywordCount = Arrays.stream(report.content().toLowerCase().split("\\s+"))
				.filter(word -> word.equals("java") || word.equals("pattern")).count();
		return report.appendToReport(String.format("INFO: Found %d relevant keywords.", keywordCount));
	}
}