package edu.itba.class7.thirdparty;

import edu.itba.class7.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserRepository {
	private static final Map<Long, User> users = new HashMap<>();

	static {
		users.put(1L, new User(1L, "Ada Lovelace", "https://example.com/ada.jpg"));
		users.put(2L, new User(2L, "Charles Babbage", null));
		users.put(3L, new User(3L, "Alan Turing", "https://example.com/alan.png"));
	}

	public User findById(Long id) {
		return users.get(id);
	}

	public List<User> getAllUsers() {
		return new ArrayList<>(users.values());
	}

	public User findUserAsync(Long id) {
		System.out.println("Trying to find the user with id " + id + " in the database...");
		try {
			Thread.sleep(2000);
		} catch (final InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		return users.get(id);
	}
}
