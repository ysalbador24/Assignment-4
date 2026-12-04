package edu.oop.guild.model;

import edu.oop.guild.creature.Creature;

import java.util.Objects;

/** The finished, immutable result of planning a delivery. */
public final class DeliveryPlan {
    private final DeliveryRequest request;
    private final Creature courier;
    private final String sealedLabel;
    private final int priceInCoins;

    public DeliveryPlan(DeliveryRequest request, Creature courier, String sealedLabel, int priceInCoins) {
        this.request = Objects.requireNonNull(request, "request must not be null");
        this.courier = Objects.requireNonNull(courier, "courier must not be null");
        this.sealedLabel = Objects.requireNonNull(sealedLabel, "sealedLabel must not be null");
        if (priceInCoins < 0) {
            throw new IllegalArgumentException("priceInCoins must not be negative");
        }
        this.priceInCoins = priceInCoins;
    }

    public DeliveryRequest getRequest() {
        return request;
    }

    public Creature getCourier() {
        return courier;
    }

    public String getSealedLabel() {
        return sealedLabel;
    }

    public int getPriceInCoins() {
        return priceInCoins;
    }

    /** One-line description used by the guild log and by notifications. */
    public String summary() {
        return courier.name() + " delivers " + sealedLabel + " for " + priceInCoins + " coins";
    }
}
