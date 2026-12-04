package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

import java.util.Objects;

/**
 * Base class for every courier creature. Subclasses only supply their own data;
 * the shared rule for whether a creature can carry a request lives here once.
 */
public abstract class Creature {
    private final String name;
    private final int carryingCapacityKg;
    private final RealmType nativeRealm;

    protected Creature(String name, int carryingCapacityKg, RealmType nativeRealm) {
        this.name = name;
        this.carryingCapacityKg = carryingCapacityKg;
        this.nativeRealm = nativeRealm;
    }

    public String name() {
        return name;
    }

    public int carryingCapacityKg() {
        return carryingCapacityKg;
    }

    public RealmType nativeRealm() {
        return nativeRealm;
    }

    /** A creature can carry a request headed to its own realm that is within its weight limit. */
    public boolean canCarry(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return request.getDestinationRealm() == nativeRealm
                && request.getWeightKg() <= carryingCapacityKg;
    }
}
