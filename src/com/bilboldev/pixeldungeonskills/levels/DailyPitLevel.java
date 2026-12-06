package com.bilboldev.pixeldungeonskills.levels;

import com.bilboldev.pixeldungeonskills.DailyRun;
import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.actors.Actor;
import com.bilboldev.pixeldungeonskills.actors.hero.Hero;
import com.bilboldev.pixeldungeonskills.actors.mobs.Brute;
import com.bilboldev.pixeldungeonskills.actors.mobs.Golem;
import com.bilboldev.pixeldungeonskills.actors.mobs.Mob;
import com.bilboldev.pixeldungeonskills.actors.mobs.Monk;
import com.bilboldev.pixeldungeonskills.actors.mobs.Scorpio;
import com.bilboldev.pixeldungeonskills.actors.mobs.Spinner;
import com.bilboldev.pixeldungeonskills.actors.mobs.Warlock;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;
import com.bilboldev.pixeldungeonskills.sprites.BlacksmithSprite;
import com.bilboldev.pixeldungeonskills.sprites.CharSprite;
import com.bilboldev.pixeldungeonskills.windows.WndMessage;
import com.bilboldev.pixeldungeonskills.windows.WndOptions;
import com.bilboldev.utils.Random;
import java.util.ArrayList;

public class DailyPitLevel extends DailyAdventureLevel {
    private final int[][] offers = new int[4][2];
    private int rounds, rested = -1;
    private boolean fighting;

    @Override protected boolean build() {
        buildRooms(11, 4);
        for (int round = 0; round < offers.length; round++) {
            offers[round][0] = round < 2 ? Random.Int(2) * 2 : 2 + Random.Int(2) * 2;
            offers[round][1] = round < 2 ? 1 + Random.Int(2) * 2 : 3 + Random.Int(2) * 2;
        }
        Chamber pit = chambers.get(startRoom);
        for (int y = Math.max(1, pit.y - 1); y <= Math.min(30, pit.y + pit.height); y++) {
            for (int x = Math.max(1, pit.x - 1); x <= Math.min(30, pit.x + pit.width); x++) {
                if (map[x + y * WIDTH] == Terrain.WALL) map[x + y * WIDTH] = Terrain.EMPTY;
            }
        }
        turnLimit = 750;
        return true;
    }
    @Override protected void createMobs() { station(0, startRoom); }
    private Mob fighter(int kind) {
        switch (kind) {
            case 0: return new Brute();
            case 1: return new Spinner();
            case 2: return new Monk();
            case 3: return new Warlock();
            case 4: return new Golem();
            default: return new Scorpio();
        }
    }
    @Override public void updateEvent() {
        if (!current(Dungeon.hero) || !fighting) return;
        for (Mob mob : mobs) if (mob.hostile && mob.isAlive()) return;
        fighting = false;
        if (++rounds == offers.length) DailyRun.finish(true);
    }
    @Override public boolean complete() { return rounds == offers.length; }
    @Override public String objective() {
        return Messages.get(fighting ? "daily.pit_fight" : "daily.pit_progress", fighting ? rounds + 1 : rounds, 4);
    }
    @Override public String details() { return objective() + "\n\n" + Messages.get("daily.pit_rules"); }
    @Override public String stationName(int slot) { return Messages.get("daily.pit_master"); }
    @Override public CharSprite stationSprite(int slot) { return new BlacksmithSprite(); }
    @Override public void interact(Hero hero, int slot) {
        if (!current(hero) || complete()) return;
        if (fighting) {
            GameScene.show(new WndMessage(objective()));
            return;
        }
        int round = rounds;
        String left = fighter(offers[round][0]).displayName(), right = fighter(offers[round][1]).displayName();
        String[] choices = rested == round
                ? new String[]{left, right, Messages.get("daily.rescue_leave")}
                : new String[]{left, right, Messages.get("daily.pit_rest"), Messages.get("daily.rescue_leave")};
        GameScene.show(new WndOptions(stationName(slot), Messages.get("daily.pit_choose", round + 1, 2 + round / 2), choices) {
            @Override protected void onSelect(int index) {
                if (!current(hero) || rounds != round || fighting || !nearStation(hero, slot)) return;
                if (index == 2 && rested != round) {
                    rested = round;
                    int health = Math.min(hero.HT - hero.HP, Math.max(1, hero.HT / 5));
                    int mana = Math.min(hero.MMP - hero.MP, Math.max(1, hero.MMP / 5));
                    hero.HP += health;
                    hero.MP += mana;
                    hero.showRecovery(health, false);
                    hero.showRecovery(mana, true);
                    hero.spendAndNext(15);
                } else if (index == 0 || index == 1) {
                    for (int i = 0; i < 2 + round / 2; i++) {
                        int cell = fighterCell(hero);
                        if (cell < 0) break;
                        Mob mob = fighter(offers[round][index]);
                        mob.pos = cell;
                        mob.noRewards();
                        mob.state = mob.HUNTING;
                        GameScene.add(mob, 1);
                    }
                    fighting = true;
                    hero.spendAndNext(1);
                }
            }
        });
    }

    private int fighterCell(Hero hero) {
        Chamber pit = chambers.get(startRoom);
        ArrayList<Integer> cells = new ArrayList<>();
        for (int y = pit.y; y < pit.y + pit.height; y++) {
            for (int x = pit.x; x < pit.x + pit.width; x++) {
                int cell = x + y * WIDTH;
                if (open(cell) && Level.distance(cell, hero.pos) >= 3
                        && Actor.findChar(cell) == null) cells.add(cell);
            }
        }
        return cells.isEmpty() ? freeCell(startRoom) : cells.get(Random.Int(cells.size()));
    }
}
