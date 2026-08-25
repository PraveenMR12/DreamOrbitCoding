package org.dorbit.Aggregation;

import java.util.ArrayList;
import java.util.List;

public class Country {
    private String name;
    private List<Player> player = new ArrayList<>();

    public Country(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Player> getPlayer() {
        return player;
    }

    public void setPlayer(List<Player> player) {
        this.player = player;
    }
}
