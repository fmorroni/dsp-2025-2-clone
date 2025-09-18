package edu.itba.class7.optional;

import edu.itba.class7.optional.model.User;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class UserService {
	private final UserRepository userRepository;

	public User findUserById(Long userId) {
		return this.userRepository.findById(userId);
	}

	public Optional<User> findUserByIdOptional(Long userId) {
		return Optional.ofNullable(this.userRepository.findById(userId));
	}
}
