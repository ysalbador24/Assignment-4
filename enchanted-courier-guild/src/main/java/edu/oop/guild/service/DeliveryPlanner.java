package edu.oop.guild.service;

import java.util.Objects;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

public class DeliveryPlanner {

	// RealmFactoryProvider, selects the factory needed for delivery
	
	private RealmFactory factory;
	private DeliveryCostStrategy deliveryCostStrategy;
	private GuildLog log = GuildLog.getInstance();
	
	public DeliveryPlanner(RealmFactory factory, DeliveryCostStrategy deliveryCostStrategy, GuildLog log) {
		
		this.factory = Objects.requireNonNull(factory);
		this.deliveryCostStrategy = Objects.requireNonNull(deliveryCostStrategy);
		this.log = Objects.requireNonNull(log);
		
	}

	public DeliveryPlan plan(DeliveryRequest request) {
		// create courier and seal, store them
		// check whether delivery is possible
		Objects.requireNonNull(request); 
		
		Creature courier = factory.createCourier();
		PackageSeal seal = factory.createSeal();
		
		if (!courier.canCarry(request)) { // ensuring request is valid within weight limit and correct realm
			throw new IllegalStateException();
		}
		
		String sealedLabel = seal.apply(
				request.getPackageType().label() + " to " + 
				request.getDestinationRealm().displayName()
		);
		
		int priceInCoins = deliveryCostStrategy.estimateCoins(request);
		
		DeliveryPlan deliveryPlan = new DeliveryPlan(request, courier, sealedLabel, priceInCoins);
		
		log.record(deliveryPlan.summary());
		
		return deliveryPlan;
	}

	
	
}




