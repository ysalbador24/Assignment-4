package edu.oop.guild.factory;

import java.util.Objects;

import edu.oop.guild.model.RealmType;

public class RealmFactoryProvider {

	public RealmFactory forRealm(RealmType realmType) {
		
		Objects.requireNonNull(realmType); // reject a missing realm
		
		if (realmType == RealmType.SKY) {
			return new SkyRealmFactory();
		}
		return new UndergroundRealmFactory();
	}
}