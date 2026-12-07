package edu.oop.guild.notification;

public class LegacyOwlScroll {

	public String dispatchScroll(String realm, String message) {
	
		if (realm == null || message == null) {
			throw new IllegalArgumentException();
		}
		
		return "Owl scroll sent to " + realm + ": " + message;
		
	}

}
