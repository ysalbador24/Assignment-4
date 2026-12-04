package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

/** Rush pricing: higher base and per-unit rates, and a larger fragile surcharge. */
public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 25;
    private static final int PER_KG = 2;
    private static final int PER_LEAGUE = 4;
    private static final int FRAGILE_FEE = 10;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int cost = BASE_FEE + PER_KG * request.getWeightKg() + PER_LEAGUE * request.getDistanceLeagues();
        return request.isFragile() ? cost + FRAGILE_FEE : cost;
    }
}
