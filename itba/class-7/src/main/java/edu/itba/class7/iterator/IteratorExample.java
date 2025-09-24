package edu.itba.class7.iterator;

import edu.itba.class7.model.User;
import edu.itba.class7.thirdparty.UserRepository;

import java.util.Objects;

public class IteratorExample {
	public static void main(String[] args) {
		final var repository = new UserRepository();
		final var users = repository.getAllUsers();

		for (final var user : users) {
			System.out.println(user);
		}

		for (int i = 0; i < users.size(); i++) {
			System.out.println(users.get(i));
			if (users.get(i).getName().startsWith("A")) {
				break;
			}
		}

		final var iterator = users.iterator();
		while (iterator.hasNext()) {
			final var user = iterator.next();
			System.out.println(user);
			if (user.getName().startsWith("A")) {
				iterator.remove();
			}
		}

		users.removeIf(user -> user.getName().startsWith("A"));

		users.stream().map(User::getName).filter(Objects::nonNull).takeWhile(name -> name.startsWith("A"))
				.forEach(System.out::println);
	}
}
