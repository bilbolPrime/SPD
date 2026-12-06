package com.bilboldev.pixeldungeonskills.levels;

import com.bilboldev.pixeldungeonskills.DailyRun;
import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.actors.buffs.Frostbite;
import com.bilboldev.pixeldungeonskills.actors.hero.Hero;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;
import com.bilboldev.pixeldungeonskills.windows.WndMessage;
import com.bilboldev.utils.Random;
import java.util.ArrayList;

public class DailyColdRoadLevel extends DailyAdventureLevel {
    private static final int MAX_WARMTH = 35;
    private final int[] fireRooms = new int[5];
    private final boolean[] lit = {true, false, false, false, false};
    private float warmth = MAX_WARMTH, nextCold, lastTurn;

    @Override protected boolean build() {
        buildRooms(10, 3);
        fireRooms[0] = startRoom;
        ArrayList<Integer> rooms = sideRooms();
        for (int i = 1; i < fireRooms.length; i++) fireRooms[i] = takeRoom(rooms);
        for (int cell = 0; cell < LENGTH; cell++) if (map[cell] == Terrain.EMPTY
                && Random.Int(5) == 0) map[cell] = Terrain.WATER;
        turnLimit = 700;
        return true;
    }
    @Override protected void createMobs() {
        for (int i = 0; i < fireRooms.length; i++) station(i, fireRooms[i]);
        super.createMobs();
    }
    @Override public void updateEvent() {
        if (!current(Dungeon.hero)) return;
        float now = DailyRun.elapsedTurns(), elapsed = now - lastTurn;
        if (elapsed <= 0) return;
        lastTurn = now;
        boolean sheltered = false;
        for (int i = 0; i < lit.length; i++) if (lit[i] && Level.distance(Dungeon.hero.pos, stationCell(i)) <= 2)
            sheltered = true;
        warmth = sheltered ? MAX_WARMTH : Math.max(0, warmth - elapsed);
        if (warmth > 0) nextCold = now + 4;
        else if (now >= nextCold) {
            nextCold = now + 4;
            Dungeon.hero.damage(3, Frostbite.class);
        }
    }
    @Override public boolean complete() { return true; }
    @Override public String objective() {
        return Messages.get(warmth < 15 ? "daily.cold_warning" : "daily.cold_objective");
    }
    @Override public String details() {
        return Messages.get("daily.cold_warmth", (int)Math.ceil(warmth), MAX_WARMTH) + "\n\n" + Messages.get("daily.cold_rules");
    }
    @Override public String stationName(int slot) { return Messages.get("daily.cold_fire"); }
    @Override public String stationDescription(int slot) { return Messages.get(lit[slot] ? "daily.cold_lit" : "daily.cold_unlit"); }
    @Override public int stationFrame(int slot) { return lit[slot] ? 4 : 3; }
    @Override public void interact(Hero hero, int slot) {
        if (lit[slot]) {
            GameScene.show(new WndMessage(stationDescription(slot)));
            return;
        }
        operate(hero, slot, Messages.get("daily.cold_unlit"), Messages.get("daily.cold_light"), 1, () -> {
            lit[slot] = true;
            warmth = MAX_WARMTH;
            refreshStation(slot);
        });
    }
}
