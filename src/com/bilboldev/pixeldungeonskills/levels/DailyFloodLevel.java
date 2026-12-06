package com.bilboldev.pixeldungeonskills.levels;

import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.actors.Char;
import com.bilboldev.pixeldungeonskills.actors.hero.Hero;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;
import com.bilboldev.pixeldungeonskills.windows.WndMessage;
import java.util.ArrayList;
import java.util.Arrays;

public class DailyFloodLevel extends DailyAdventureLevel {
    private final boolean[] closed = new boolean[3];
    private final int[] sluiceRooms = new int[3], channel = new int[LENGTH];

    @Override protected boolean build() {
        buildRooms(7, 0);
        Arrays.fill(channel, -1);
        ArrayList<Integer> rooms = sideRooms();
        for (int i = 0; i < sluiceRooms.length; i++) sluiceRooms[i] = takeRoom(rooms);
        for (int cell = 0; cell < LENGTH; cell++) {
            if (!open(cell) || cell == entrance || cell == exit) continue;
            int nearest = 0;
            for (int i = 1; i < sluiceRooms.length; i++)
                if (distance(cell, chambers.get(sluiceRooms[i]).center)
                        < distance(cell, chambers.get(sluiceRooms[nearest]).center)) nearest = i;
            channel[cell] = nearest;
            map[cell] = Terrain.WATER;
        }
        turnLimit = 800;
        return true;
    }

    @Override protected void createMobs() {
        for (int i = 0; i < sluiceRooms.length; i++) station(i, sluiceRooms[i]);
        super.createMobs();
    }

    @Override public void press(int cell, Char ch) {
        super.press(cell, ch);
        if (ch instanceof Hero && current((Hero)ch) && channel[cell] >= 0 && !closed[channel[cell]] && !ch.flying)
            ((Hero)ch).spend(.5f);
    }

    private int closedCount() {
        int count = 0;
        for (boolean gate : closed) if (gate) count++;
        return count;
    }
    @Override public boolean complete() { return closedCount() == 3; }
    @Override public String objective() { return Messages.get("daily.flood_progress", closedCount(), 3); }
    @Override public String details() { return objective() + "\n\n" + Messages.get("daily.flood_current"); }
    @Override public String stationName(int slot) { return Messages.get("daily.flood_sluice", slot + 1); }
    @Override public String stationDescription(int slot) {
        return Messages.get(closed[slot] ? "daily.flood_drained" : "daily.flood_current");
    }
    @Override public int stationFrame(int slot) { return closed[slot] ? 1 : 0; }
    @Override public void interact(Hero hero, int slot) {
        if (closed[slot]) {
            GameScene.show(new WndMessage(stationDescription(slot)));
            return;
        }
        operate(hero, slot, Messages.get("daily.flood_prompt"), Messages.get("daily.flood_close"), 2, () -> {
            closed[slot] = true;
            for (int cell = 0; cell < LENGTH; cell++) if (channel[cell] == slot && water[cell])
                Level.set(cell, Terrain.EMPTY);
            refreshStation(slot);
            GameScene.updateMap();
            Dungeon.observe();
        });
    }
}
