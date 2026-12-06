package com.bilboldev.pixeldungeonskills.levels;

import com.bilboldev.pixeldungeonskills.actors.mobs.DailyCourier;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import java.util.ArrayList;

public class DailyManhuntLevel extends DailyAdventureLevel {
    public final int[] route = new int[3];
    private DailyCourier courier;

    @Override protected boolean build() {
        buildRooms(8, 1);
        ArrayList<Integer> rooms = sideRooms();
        route[0] = chambers.get(takeRoom(rooms)).center;
        route[1] = chambers.get(takeRoom(rooms)).center;
        route[2] = exit;
        for (int i = 0; i < 2; i++) map[route[i]] = Terrain.SIGN;
        for (int cell : route) mapped[cell] = true;
        turnLimit = 650;
        return true;
    }

    @Override protected void createMobs() {
        courier = new DailyCourier();
        int nearest = -1;
        int[] reach = distances(entrance);
        for (int room : sideRooms()) if (nearest < 0
                || reach[chambers.get(room).center] < reach[chambers.get(nearest).center]) nearest = room;
        place(courier, nearest);
        super.createMobs();
    }
    @Override public boolean complete() { return courier != null && !courier.isAlive(); }
    @Override public String objective() { return Messages.get("daily.manhunt_objective"); }
    @Override public String details() { return Messages.get("daily.manhunt_rules"); }
    @Override public String doorName(int cell) {
        for (int i = 0; i < 2; i++) if (cell == route[i]) return Messages.get("daily.manhunt_post", i + 1);
        return super.doorName(cell);
    }
    @Override public String doorDescription(int cell) {
        for (int i = 0; i < 2; i++) if (cell == route[i]) return details();
        return super.doorDescription(cell);
    }
}
