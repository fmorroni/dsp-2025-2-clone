package edu.itba.class7.lazy;

public record Action(String description, boolean needsAuthentication, Runnable task) {

	public void execute() {
		System.out.println("Starting action: " + this.description);
		this.task.run();
		System.out.println("Finished action: " + this.description);
	}
}
