package edu.itba.class7.lazy;

import edu.itba.class7.model.User;

public class LazyExample {

	static void perform(Action action, User user) {
		if (action.needsAuthentication()) {
			user.execute(action);
		} else {
			action.execute();
		}
	}

	public static void main(String[] args) {
		final var userRepository = new edu.itba.class7.thirdparty.UserRepository();
		final var action = new Action("Sample Action", true, () -> System.out.println("Sample task..."));
		final var action2 = new Action("Sample Anonymous Action", false, () -> System.out.println("Sample task..."));
		final var user1 = userRepository.findUserAsync(1L);
		perform(action, user1);
		final var user12 = userRepository.findUserAsync(12L);
		perform(action2, user12);
	}
}
