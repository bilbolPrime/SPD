package com.bilboldev.pixeldungeonskills.levels;

import com.bilboldev.pixeldungeonskills.DailyRun;
import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.actors.hero.Hero;
import com.bilboldev.pixeldungeonskills.actors.mobs.npcs.DailyStation;
import com.bilboldev.pixeldungeonskills.effects.Speck;
import com.bilboldev.pixeldungeonskills.effects.CellEmitter;
import com.bilboldev.pixeldungeonskills.items.Heap;
import com.bilboldev.pixeldungeonskills.items.potions.Potion;
import com.bilboldev.pixeldungeonskills.items.potions.PotionOfHealing;
import com.bilboldev.pixeldungeonskills.items.potions.PotionOfPurity;
import com.bilboldev.pixeldungeonskills.items.potions.PotionOfFrost;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;
import com.bilboldev.pixeldungeonskills.sprites.CharSprite;
import com.bilboldev.pixeldungeonskills.sprites.ThiefSprite;
import com.bilboldev.pixeldungeonskills.windows.WndMessage;
import java.util.ArrayList;

public class DailyApothecaryLevel extends DailyAdventureLevel {
    private final boolean[] cured = new boolean[3];
    private final int[] supplyRooms = new int[3], deadlines = {420, 580, 740};

    @Override protected boolean build() {
        buildRooms(12, 1);
        ArrayList<Integer> rooms = sideRooms();
        for (int i = 0; i < supplyRooms.length; i++) supplyRooms[i] = takeRoom(rooms);
        turnLimit = 800;
        return true;
    }
    @Override protected void createMobs() {
        for (int i = 0; i < 3; i++) {
            DailyStation patient = new DailyStation(i);
            patient.pos = freeCell(startRoom);
            mobs.add(patient);
        }
        super.createMobs();
    }
    private Potion remedy(int patient) {
        return patient == 0 ? new PotionOfHealing() : patient == 1 ? new PotionOfPurity() : new PotionOfFrost();
    }
    @Override protected void createItems() {
        super.createItems();
        for (int i = 0; i < supplyRooms.length; i++) {
            int cell = freeCell(supplyRooms[i]);
            drop(remedy(i), cell);
            heaps.get(cell).type = Heap.Type.CHEST;
        }
    }
    @Override public void updateEvent() {
        if (!current(Dungeon.hero)) return;
        for (int i = 0; i < cured.length; i++) if (!cured[i] && DailyRun.turns() >= deadlines[i]) {
            DailyRun.fail("daily.apothecary_lost");
            return;
        }
    }
    private int saved() {
        int count = 0;
        for (boolean patient : cured) if (patient) count++;
        return count;
    }
    @Override public boolean complete() { return saved() == 3; }
    @Override public String objective() { return Messages.get("daily.apothecary_progress", saved(), 3); }
    @Override public String details() {
        StringBuilder text = new StringBuilder(objective());
        for (int i = 0; i < cured.length; i++) text.append("\n\n").append(stationName(i)).append(": ")
                .append(cured[i] ? Messages.get("daily.apothecary_cured")
                        : Messages.get("daily.apothecary_needs", (Object)remedy(i).identify().name(), Math.max(0, deadlines[i] - DailyRun.turns())));
        return text.toString();
    }
    @Override public String stationName(int slot) { return Messages.get("daily.apothecary_patient_" + slot); }
    @Override public String stationDescription(int slot) {
        return cured[slot] ? Messages.get("daily.apothecary_cured")
                : Messages.get("daily.apothecary_needs", (Object)remedy(slot).identify().name(), Math.max(0, deadlines[slot] - DailyRun.turns()));
    }
    @Override public CharSprite stationSprite(int slot) { return new ThiefSprite(); }
    @Override public void interact(Hero hero, int slot) {
        if (cured[slot]) {
            GameScene.show(new WndMessage(stationDescription(slot)));
            return;
        }
        Class<? extends Potion> type = remedy(slot).getClass();
        if (hero.belongings.getItem(type) == null) {
            GameScene.show(new WndMessage(stationDescription(slot)));
            return;
        }
        operate(hero, slot, stationDescription(slot), Messages.get("daily.apothecary_give"), 1, () -> {
            Potion potion = hero.belongings.getItem(type);
            if (potion == null || cured[slot]) return;
            potion.detach(hero.belongings.backpack);
            cured[slot] = true;
            CellEmitter.center(stationCell(slot)).burst(Speck.factory(Speck.HEALING), 8);
            if (complete()) DailyRun.finish(true);
        });
    }
}
