package edu.itba.class7.optional;

import edu.itba.class7.model.User;
import edu.itba.class7.thirdparty.UserRepository;

public class OptionalMain {

	public static void main(String[] args) {
		final var userService = new UserService(new UserRepository());
		final var user = userService.findUserByIdOptional(2L);
		user.ifPresent(u -> System.out.println("User found: " + u.getProfilePictureUrl()));
		final var pictureUrl = user.map(User::getProfilePictureUrl).orElse("No picture");
		final var isValid = isValidUrl(pictureUrl);
		System.out.println("IsValidUrl: " + isValid);
	}

	private static boolean isValidUrl(String profilePictureUrl) {
		return profilePictureUrl.startsWith("http://") || profilePictureUrl.startsWith("https://");
	}

}
