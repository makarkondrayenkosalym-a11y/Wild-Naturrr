package com.makarkondrayenkosalym.wildnature.entity;

public enum WildSpecies {
    CROCODILE("crocodile"),
    BROWN_BEAR("brown_bear"),
    MOOSE("moose"),
    SHARK("shark"),
    OTTER("otter"),
    WILD_BOAR("wild_boar"),
    LYNX("lynx"),
    DEER("deer"),
    BEAVER("beaver"),
    EAGLE("eagle");

    private final String id;

    WildSpecies(String id) {
        this.id = id;
    }

    public String id() {
        return id;
    }
}
