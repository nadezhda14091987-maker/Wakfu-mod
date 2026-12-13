package com.example.wakfumod.race;

public enum PlayerRace {
    NONE("none", "Не выбрана"),
    IOP("iop", "Иоп"),
    CRA("cra", "Кра"),
    ENUTROF("enutrof", "Энутроф");

    private final String id;
    private final String displayName;

    PlayerRace(String id, String displayName) {
        this.id = id;
        this.displayName = displayName;
    }

    public String getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static PlayerRace fromId(String id) {
        for (PlayerRace race : values()) {
            if (race.id.equals(id)) {
                return race;
            }
        }
        return NONE;
    }
}
