package edu.oop.guild.factory;

import edu.oop.guild.creature.CloudDragon;
import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.seal.SkyRibbonSeal;

// SkyRealmFactory in charge of CloudDragon creature using a SkyRibbonSeal

public class SkyRealmFactory implements RealmFactory {

	@Override
	public Creature createCourier() { // CloudDragon
		
		return new CloudDragon();
	}

	@Override
	public PackageSeal createSeal() { // SkyRibbon
				
		return new SkyRibbonSeal();
	} 
	
	
	

}
