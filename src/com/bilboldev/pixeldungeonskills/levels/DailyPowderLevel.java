package com.bilboldev.pixeldungeonskills.levels;

import com.bilboldev.pixeldungeonskills.actors.hero.Hero;
import com.bilboldev.pixeldungeonskills.items.Bomb;
import com.bilboldev.pixeldungeonskills.items.Heap;
import com.bilboldev.pixeldungeonskills.items.potions.PotionOfRejuvenation;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;
import com.bilboldev.pixeldungeonskills.windows.WndMessage;
import java.util.ArrayList;

public class DailyPowderLevel extends DailyAdventureLevel {
    public final int[] barricades = new int[3], stores = new int[3];

    @Override protected boolean build() {
        buildRooms(9, 2);
        ArrayList<Integer> rooms = sideRooms();
        for (int i = 0; i < stores.length; i++) {
            stores[i] = chambers.get(takeRoom(rooms)).center;
            for (int dy = -1; dy <= 1; dy++) {
                for (int dx = -1; dx <= 1; dx++) {
                    if (dx != 0 || dy != 0) map[stores[i] + dy * WIDTH + dx] = Terrain.WALL;
                }
            }
            barricades[i] = stores[i] + WIDTH;
            map[barricades[i]] = Terrain.BARRICADE;
        }
        turnLimit = 850;
        return true;
    }
    @Override protected void createMobs() {
        station(0, startRoom);
        super.createMobs();
    }
    @Override protected void createItems() {
        super.createItems();
        Bomb bombs = new Bomb();
        bombs.quantity(4);
        drop(bombs, entrance);
        for (int cell : stores) {
            drop(armoryItem(), cell);
            drop(new PotionOfRejuvenation(), cell);
            heaps.get(cell).type = Heap.Type.CHEST;
        }
    }
    private int opened() {
        int count = 0;
        for (int cell : barricades) if (map[cell] != Terrain.BARRICADE) count++;
        return count;
    }
    @Override public boolean complete() { return opened() == 3; }
    @Override public String objective() { return Messages.get("daily.powder_progress", opened(), 3); }
    @Override public String details() { return objective() + "\n\n" + Messages.get("daily.powder_rules"); }
    @Override public String stationName(int slot) { return Messages.get("daily.powder_magazine"); }
    @Override public int stationFrame(int slot) { return 2; }
    @Override public void interact(Hero hero, int slot) {
        if (hero.belongings.getItem(Bomb.class) != null) {
            GameScene.show(new WndMessage(Messages.get("daily.powder_have_bombs")));
            return;
        }
        operate(hero, slot, Messages.get("daily.powder_resupply"), Messages.get("daily.powder_take"), 3, () -> {
            Bomb bombs = new Bomb();
            bombs.quantity(3);
            drop(bombs, hero.pos).sprite.drop();
        });
    }
    @Override public String doorName(int cell) {
        for (int barrier : barricades) if (cell == barrier && map[cell] == Terrain.BARRICADE)
            return Messages.get("daily.powder_barricade");
        return super.doorName(cell);
    }
    @Override public String doorDescription(int cell) {
        for (int barrier : barricades) if (cell == barrier && map[cell] == Terrain.BARRICADE)
            return Messages.get("daily.powder_rules");
        return super.doorDescription(cell);
    }
}
