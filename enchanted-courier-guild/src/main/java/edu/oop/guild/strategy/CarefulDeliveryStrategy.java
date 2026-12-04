package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * Extra-care pricing: a higher base fee plus a handling surcharge that depends on
 * how delicate the package type is.
 */
public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 20;
    private static final int PER_KG = 2;
    private static final int PER_LEAGUE = 2;

    private final Map<PackageType, Integer> handlingSurcharge = new EnumMap<>(PackageType.class);

    public CarefulDeliveryStrategy() {
        handlingSurcharge.put(PackageType.FOOD, 0);
        handlingSurcharge.put(PackageType.POTION, 5);
        handlingSurcharge.put(PackageType.ARTIFACT, 17);
    }

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return BASE_FEE
                + PER_KG * request.getWeightKg()
                + PER_LEAGUE * request.getDistanceLeagues()
                + handlingSurcharge.get(request.getPackageType());
    }
}
