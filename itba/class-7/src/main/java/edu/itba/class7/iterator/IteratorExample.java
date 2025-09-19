package edu.itba.class7.iterator;

import edu.itba.class7.thirdparty.UserRepository;

public class IteratorExample {
	public static void main(String[] args) {
		final var repository = new UserRepository();
		final var users = repository.getAllUsers();
		for (final var user : users) {
			System.out.println(user);
		}

		for (int i = 0; i < users.size(); i++) {
			System.out.println(users.get(i));
		}

	}
}
