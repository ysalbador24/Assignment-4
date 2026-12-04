package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

/** Underground Realm courier: digs through tunnels with lighter loads. */
public class TunnelMole extends Creature {
    public TunnelMole() {
        super("Grumble the Tunnel Mole", 30, RealmType.UNDERGROUND);
    }
}
