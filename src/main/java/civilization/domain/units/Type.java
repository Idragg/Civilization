package civilization.domain.units;

public enum Type {
    APOSTLE("Apostle"),
    ARCHAEOLOGIST("Archaeologist"),
    BUILDER("Builder"),
    INQUISITOR("Inquisitor"),
    MISSIONARY("Missionary"),
    NATURALIST("Naturalist"),
    SETTLER("Settler"),
    SPY("Spy"),
    TRADER("Trader"),

    ARCHER("Archer"),
    ARTILLERY("Artillery"),
    AT_CREW("AT Crew"),
    BOMBARD("Bombard"),
    CATAPULT("Catapult"),
    CAVALRY("Cavalry"),
    CROSSBOWMAN("Crossbowman"),
    FIELD_CANNON("Field Cannon"),
    HEAVY_CHARIOT("Heavy Chariot"),
    HELICOPTER("Helicopter"),
    HORSEMAN("Horseman"),
    INFANTRY("Infantry"),
    KNIGHT("Knight"),
    MACHINE_GUN("Machine Gun"),
    MECHANIZED_INFANTRY("Mechanized Infantry"),
    MODERN_ARMOR("Modern Armor"),
    MODERN_AT("Modern AT"),
    MUSKETMAN("Musketman"),
    PIKEMAN("Pikeman"),
    RANGER("Ranger"),
    ROCKET_ARTILLERY("Rocket Artillery"),
    SCOUT("Scout"),
    SLINGER("Slinger"),
    SPEARMAN("Spearman"),
    SWORDSMAN("Swordsman"),
    TANK("Tank"),
    WARRIOR("Warrior"),

    AIRCRAFT_CARRIER("Aircraft Carrier"),
    BATTLESHIP("Battleship"),
    CARAVEL("Caravel"),
    DESTROYER("Destroyer"),
    FRIGATE("Frigate"),
    GALLEY("Galley"),
    IRONCLAD("Ironclad"),
    MISSILE_CRUISER("Missile Cruiser"),
    NUCLEAR_SUBMARINE("Nuclear Submarine"),
    PRIVATEER("Privateer"),
    QUADRIREME("Quadrireme"),
    SUBMARINE("Submarine"),

    BIPLANE("Biplane"),
    BOMBER("Bomber"),
    FIGHTER("Fighter"),
    JET_BOMBER("Jet Bomber"),
    JET_FIGHTER("Jet Fighter"),

    BATTERING_RAM("Battering Ram"),
    MEDIC("Medic"),
    MILITARY_ENGINEER("Military Engineer"),
    MOBILE_SAM("Mobile SAM"),
    OBSERVATION_BALLOON("Observation Balloon"),
    SIEGE_TOWER("Siege Tower");

    private final String label;

    Type(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}