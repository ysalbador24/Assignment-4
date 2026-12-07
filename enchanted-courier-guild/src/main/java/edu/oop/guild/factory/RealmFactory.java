package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;

// sets up abstract creation methods for the Sky and Underground realm factories to use

public interface RealmFactory {
	
	Creature createCourier(); // create either TunnelMole creature or SkyDragon creature
	
	PackageSeal createSeal(); // create SkyRibbonSeal or GlowStoneSeal
}
