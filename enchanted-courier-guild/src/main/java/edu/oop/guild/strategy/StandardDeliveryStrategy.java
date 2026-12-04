package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

/** Everyday pricing: base fee + per-kg + per-league, with a small fragile surcharge. */
public class StandardDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 10;
    private static final int PER_KG = 1;
    private static final int PER_LEAGUE = 2;
    private static final int FRAGILE_FEE = 5;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int cost = BASE_FEE + PER_KG * request.getWeightKg() + PER_LEAGUE * request.getDistanceLeagues();
        return request.isFragile() ? cost + FRAGILE_FEE : cost;
    }
}
