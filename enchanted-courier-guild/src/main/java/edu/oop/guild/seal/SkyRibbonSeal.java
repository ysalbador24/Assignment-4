package edu.oop.guild.seal;

public class SkyRibbonSeal implements PackageSeal {

	@Override
	public String apply(String label) {
		if (label == null) { // reject NULL labels
			throw new NullPointerException();
		}
		
		if (label.isBlank()) {
			throw new IllegalArgumentException();
		}
		
		return "☁ " + label + " ☁"; // sky label + label name
	}

	@Override
	public int durability() {
		
		return 7; // checks for given durability from test
	}
	
}
