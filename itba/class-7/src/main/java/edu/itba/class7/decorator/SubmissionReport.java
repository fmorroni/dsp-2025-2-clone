package edu.itba.class7.decorator;

public record SubmissionReport(String content, String report) {

	public static SubmissionReport from(Submission submission) {
		return new SubmissionReport(submission.content(), "Report for submission: " + submission.title());
	}

	public SubmissionReport appendToReport(String reportLine) {
		return new SubmissionReport(this.content, this.report + "\n" + reportLine);
	}
}
