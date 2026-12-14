package civilization.domain.units;

public enum Type {
    // Civilian en religious units
    APOSTLE("Apostle", "Apostle_Civ6.png"),
    ARCHAEOLOGIST("Archaeologist", "Archaeologist_Civ6.png"),
    BUILDER("Builder", "Builder_Civ6.png"),
    INQUISITOR("Inquisitor", "Inquisitor_Civ6.png"),
    MISSIONARY("Missionary", "Missionary_Civ6.png"),
    NATURALIST("Naturalist", "Naturalist_Civ6.png"),
    SETTLER("Settler", "Settler_Civ6.png"),
    SPY("Spy", "Spy_Civ6.png"),
    TRADER("Trader", "Trader_Civ6.png"),

    // Land units
    ARCHER("Archer", "Archer_Civ6.png"),
    ARTILLERY("Artillery", "Artillery_Civ6.png"),
    AT_CREW("AT Crew", "At_crew_Civ6.png"),
    BARBARIAN_HORSE_ARCHER("Barbarian Horse Archer", "Barbarian_horse_archer_Civ6.png"),
    BARBARIAN_HORSEMAN("Barbarian Horseman", "Barbarian_horseman_Civ6.png"),
    BOMBARD("Bombard", "Bombard_Civ6.png"),
    CATAPULT("Catapult", "Catapult_Civ6.png"),
    CAVALRY("Cavalry", "Cavalry_Civ6.png"),
    CROSSBOWMAN("Crossbowman", "Crossbowman_Civ6.png"),
    FIELD_CANNON("Field Cannon", "Field_cannon_Civ6.png"),
    HEAVY_CHARIOT("Heavy Chariot", "Heavy_chariot_Civ6.png"),
    HELICOPTER("Helicopter", "Helicopter_Civ6.png"),
    INFANTRY("Infantry", "Infantry_Civ6.png"),
    KNIGHT("Knight", "Knight_Civ6.png"),
    MACHINE_GUN("Machine Gun", "Machine_gun_Civ6.png"),
    MECHANIZED_INFANTRY("Mechanized Infantry", "Mechanized_infantry_Civ6.png"),
    MODERN_ARMOR("Modern Armor", "Modern_armor_Civ6.png"),
    MODERN_AT("Modern AT", "Modern_at_Civ6.png"),
    MUSKETMAN("Musketman", "Musketman_Civ6.png"),
    PIKEMAN("Pikeman", "Pikeman_Civ6.png"),
    RANGER("Ranger", "Ranger_Civ6.png"),
    ROCKET_ARTILLERY("Rocket Artillery", "Rocket_artillery_Civ6.png"),
    SCOUT("Scout", "Scout_Civ6.png"),
    SLINGER("Slinger", "Slinger_Civ6.png"),
    SPEARMAN("Spearman", "Spearman_Civ6.png"),
    SWORDSMAN("Swordsman", "Swordsman_Civ6.png"),
    TANK("Tank", "Tank_Civ6.png"),
    WARRIOR("Warrior", "Warrior_Civ6.png"),

    // Naval units
    AIRCRAFT_CARRIER("Aircraft Carrier", "Aircraft_carrier_Civ6.png"),
    BATTLESHIP("Battleship", "Battleship_Civ6.png"),
    CARAVEL("Caravel", "Caravel_Civ6.png"),
    DESTROYER("Destroyer", "Destroyer_Civ6.png"),
    FRIGATE("Frigate", "Frigate_Civ6.png"),
    GALLEY("Galley", "Galley_Civ6.png"),
    IRONCLAD("Ironclad", "Ironclad_Civ6.png"),
    MISSILE_CRUISER("Missile Cruiser", "Missile_cruiser_Civ6.png"),
    NUCLEAR_SUBMARINE("Nuclear Submarine", "Nuclear_submarine_Civ6.png"),
    PRIVATEER("Privateer", "Privateer_Civ6.png"),
    QUADRIREME("Quadrireme", "Quadrireme_Civ6.png"),
    SUBMARINE("Submarine", "Submarine_Civ6.png"),

    // Air units
    BIPLANE("Biplane", "Biplane_Civ6.png"),
    BOMBER("Bomber", "Bomber_Civ6.png"),
    FIGHTER("Fighter", "Fighter_Civ6.png"),
    JET_BOMBER("Jet Bomber", "Jet_bomber_Civ6.png"),
    JET_FIGHTER("Jet Fighter", "Jet_fighter_Civ6.png"),

    // Support units
    BATTERING_RAM("Battering Ram", "Battering_ram_Civ6.png"),
    MEDIC("Medic", "Medic_Civ6.png"),
    MILITARY_ENGINEER("Military Engineer", "Military_engineer_Civ6.png"),
    MOBILE_SAM("Mobile SAM", "Mobile_sam_Civ6.png"),
    OBSERVATION_BALLOON("Observation Balloon", "Observation_balloon_Civ6.png"),
    SIEGE_TOWER("Siege Tower", "Siege_tower_Civ6.png"),

    // Unique units
    AMERICAN_P51("American P-51", "American_p51_Civ6.png"),
    AMERICAN_ROUGH_RIDER("American Rough Rider", "American_rough_rider_Civ6.png"),
    AZTEC_EAGLE_WARRIOR("Aztec Eagle Warrior", "Aztec_eagle_warrior_Civ6.png"),
    BRAZILIAN_MINAS_GERAES("Brazilian Minas Geraes", "Brazilian_minas_geraes_Civ6.png"),
    CHINESE_CROUCHING_TIGER("Chinese Crouching Tiger", "Chinese_crouching_tiger_Civ6.png"),
    EGYPTIAN_CHARIOT_ARCHER("Egyptian Chariot Archer", "Egyptian_chariot_archer_Civ6.png"),
    ENGLISH_REDCOAT("English Redcoat", "English_redcoat_Civ6.png"),
    ENGLISH_SEADOG("English Sea Dog", "English_seadog_Civ6.png"),
    FRENCH_GARDE_IMPERIALE("French Garde Impériale", "French_garde_imperiale_Civ6.png"),
    GERMAN_UBOAT("German U-Boat", "German_uboat_Civ6.png"),
    INDIAN_VARU("Indian Varu", "Indian_varu_Civ6.png"),
    JAPANESE_SAMURAI("Japanese Samurai", "Japanese_samurai_Civ6.png"),
    KONGO_SHIELD_BEARER("Kongo Shield Bearer", "Kongo_shield_bearer_Civ6.png"),
    NORWEGIAN_BERSERKER("Norwegian Berserker", "Norwegian_berserker_Civ6.png"),
    NORWEGIAN_LONGSHIP("Norwegian Longship", "Norwegian_longship_Civ6.png"),
    ROMAN_LEGION("Roman Legion", "Roman_legion_Civ6.png"),
    SPANISH_CONQUISTADOR("Spanish Conquistador", "Spanish_conquistador_Civ6.png");

    private final String label;
    private final String imageFile;

    Type(String label, String imageFile) {
        this.label = label;
        this.imageFile = imageFile;
    }

    public String getLabel() {
        return label;
    }

    public String getImageFile() {
        return imageFile;
    }

    @Override
    public String toString() {
        return label;
    }
}