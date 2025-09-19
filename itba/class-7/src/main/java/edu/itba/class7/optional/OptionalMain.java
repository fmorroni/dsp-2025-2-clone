package edu.itba.class7.optional;

import edu.itba.class7.thirdparty.UserRepository;

public class OptionalMain {

	public static void main(String[] args) {
		final var userService = new UserService(new UserRepository());
		final var user = userService.findUserById(2L);
		System.out.println(user.getProfilePictureUrl());
		final var isValid = isValidUrl(user.getProfilePictureUrl());
		System.out.println("IsValidUrl: " + isValid);
	}

	private static boolean isValidUrl(String profilePictureUrl) {
		return profilePictureUrl.startsWith("http://") || profilePictureUrl.startsWith("https://");
	}

}
