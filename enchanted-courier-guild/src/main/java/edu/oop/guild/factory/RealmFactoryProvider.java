package edu.oop.guild.factory;

import edu.oop.guild.model.RealmType;

public class RealmFactoryProvider {

	public RealmFactory forRealm(RealmType realmType) {
		
		RealmFactory skyFactory = new SkyRealmFactory();
		RealmFactory undergroundFactory = new UndergroundRealmFactory();
		
		switch (realmType) {
			case SKY:
				return skyFactory;
			case UNDERGROUND:
				return undergroundFactory;
			default:
				throw new IllegalArgumentException();
			
		}
	}
}