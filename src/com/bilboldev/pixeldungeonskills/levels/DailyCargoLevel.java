package com.bilboldev.pixeldungeonskills.levels;

import com.bilboldev.pixeldungeonskills.DailyRun;
import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.actors.Actor;
import com.bilboldev.pixeldungeonskills.actors.mobs.Mob;
import com.bilboldev.pixeldungeonskills.items.DailyRelic;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;
import com.bilboldev.utils.Random;
import java.util.ArrayList;

public class DailyCargoLevel extends DailyAdventureLevel {
    public int relicCell;
    private float nextCall, warningDue;
    private int[] warnings = new int[0];

    @Override protected boolean build() {
        buildRooms(13, 5);
        relicCell = exit;
        map[relicCell] = Terrain.PEDESTAL;
        exit = entrance;
        map[exit] = Terrain.EXIT;
        turnLimit = 750;
        return true;
    }
    @Override protected void createItems() {
        super.createItems();
        drop(new DailyRelic(), relicCell);
    }
    private boolean carrying() {
        return Dungeon.hero != null && Dungeon.hero.belongings.getItem(DailyRelic.class) != null;
    }
    @Override public boolean complete() { return carrying(); }
    @Override public String objective() { return Messages.get(carrying() ? "daily.cargo_return" : "daily.cargo_find"); }
    @Override public String details() { return objective() + "\n\n" + Messages.get("daily.cargo_rules"); }
    @Override public int[] warningCells() { return warnings; }
    @Override public void updateEvent() {
        if (!current(Dungeon.hero)) return;
        float now = DailyRun.elapsedTurns();
        if (!carrying()) {
            nextCall = now + 24;
            warnings = new int[0];
            return;
        }
        if (warnings.length > 0) {
            if (now < warningDue) return;
            for (int cell : warnings) if (open(cell) && Actor.findChar(cell) == null) {
                Mob enemy = foe();
                enemy.pos = cell;
                enemy.noRewards();
                enemy.state = enemy.HUNTING;
                GameScene.add(enemy, 1);
            }
            warnings = new int[0];
            return;
        }
        if (now < nextCall) return;
        nextCall = now + 24;
        int alive = 0;
        for (Mob enemy : mobs) if (enemy.hostile && enemy.isAlive()) alive++;
        if (alive >= 14) return;
        ArrayList<Integer> candidates = new ArrayList<>();
        int[] reach = distances(Dungeon.hero.pos);
        for (int cell = 0; cell < LENGTH; cell++) if (open(cell) && reach[cell] >= 6 && reach[cell] <= 12
                && Actor.findChar(cell) == null && cell != exit && heaps.get(cell) == null) candidates.add(cell);
        int count = Math.min(14 - alive, Math.min(2, candidates.size()));
        warnings = new int[count];
        for (int i = 0; i < count; i++) warnings[i] = candidates.remove(Random.Int(candidates.size()));
        warningDue = now + 2;
    }
}
