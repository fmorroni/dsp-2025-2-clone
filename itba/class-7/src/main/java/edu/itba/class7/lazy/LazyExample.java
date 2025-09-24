package edu.itba.class7.lazy;

import edu.itba.class7.model.User;
import edu.itba.class7.thirdparty.UserRepository;

import java.util.function.Supplier;

public class LazyExample {

	static void perform(Action action, Supplier<User> userSupplier) {
		if (action.needsAuthentication()) {
			final var user = userSupplier.get();
			user.execute(action);
		} else {
			action.execute();
		}
	}

	public static void main(String[] args) {
		final var userRepository = new UserRepository();
		final var action = new Action("Sample Action", true, () -> System.out.println("Sample task..."));
		final var action2 = new Action("Sample Anonymous Action", false, () -> System.out.println("Sample task..."));

		perform(action, () -> userRepository.findUserAsync(1L));
		perform(action2, () -> userRepository.findUserAsync(12L));
	}
}
