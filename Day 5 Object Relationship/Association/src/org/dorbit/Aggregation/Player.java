package org.dorbit.Aggregation;

public class Player {
    private String name;
    private String sports;

    public Player(String name, String sports) {
        this.name = name;
        this.sports = sports;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSports() {
        return sports;
    }

    public void setSports(String sports) {
        this.sports = sports;
    }
}
