package edu.itba.class7.optional;

import edu.itba.class7.optional.model.User;

import java.util.HashMap;
import java.util.Map;

class UserRepository {
	private static final Map<Long, User> users = new HashMap<>();

	static {
		users.put(1L, new User(1L, "AdaLovelace", "https://example.com/ada.jpg"));
		users.put(2L, new User(2L, "CharlesBabbage", null));
	}

	public User findById(Long id) {
		return users.get(id);
	}
}
