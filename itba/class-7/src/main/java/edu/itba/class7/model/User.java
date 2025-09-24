package edu.itba.class7.model;

import edu.itba.class7.lazy.Action;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.net.URL;

@Getter
@AllArgsConstructor
@ToString
public class User {
	private final long id;
	private final String name;
	private String profilePictureUrl = "";

	public User(long id, String name) {
		this.id = id;
		this.name = name;
	}

	void setProfilePicture(URL profilePictureUrl) {
		this.profilePictureUrl = profilePictureUrl.toString();
	}

	public void execute(Action action) {
		action.execute();
	}
}
