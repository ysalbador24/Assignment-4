package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

/** Strategy pattern: one interface, many interchangeable pricing algorithms. */
public interface DeliveryCostStrategy {
    int estimateCoins(DeliveryRequest request);
}
