package edu.itba.class7.optional.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.net.URL;

@Getter
@AllArgsConstructor
public class User {
	private final long id;
	private final String name;
	private String profilePictureUrl;

	public User(long id, String name) {
		this.id = id;
		this.name = name;
	}

	void setProfilePicture(URL profilePictureUrl) {
		this.profilePictureUrl = profilePictureUrl.toString();
	}
}
