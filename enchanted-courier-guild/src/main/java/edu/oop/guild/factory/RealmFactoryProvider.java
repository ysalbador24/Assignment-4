package edu.oop.guild.factory;

import edu.oop.guild.model.RealmType;

public class RealmFactoryProvider {

	public RealmFactory forRealm(RealmType realmType) {
		
		RealmFactory skyFactory = new SkyRealmFactory();
		RealmFactory undergroundFactory = new UndergroundRealmFactory();
		
		if (realmType == null) { 
			throw new NullPointerException();
		} else if (realmType == RealmType.SKY) {
			return skyFactory;
			
		} else if (realmType == RealmType.UNDERGROUND) {
			return undergroundFactory;
		}
		
		throw new IllegalArgumentException();
	}
}