package com.bilboldev.pixeldungeonskills.actors.mobs.npcs;

import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.actors.buffs.Buff;
import com.bilboldev.pixeldungeonskills.levels.DailyAdventureLevel;
import com.bilboldev.pixeldungeonskills.messages.Message;
import com.bilboldev.pixeldungeonskills.sprites.CharSprite;
import com.bilboldev.pixeldungeonskills.sprites.DailyStationSprite;

public class DailyStation extends NPC {
    public final int slot;

    public DailyStation(int slot) {
        this.slot = slot;
        noLoot();
        spriteClass = DailyStationSprite.class;
    }

    private DailyAdventureLevel level() {
        return Dungeon.level instanceof DailyAdventureLevel ? (DailyAdventureLevel)Dungeon.level : null;
    }

    @Override public CharSprite sprite() {
        DailyAdventureLevel level = level();
        return level == null ? new DailyStationSprite() : level.stationSprite(slot);
    }
    @Override public Message nameMessage() {
        return level() == null ? Message.empty() : Message.local(level().stationName(slot));
    }
    @Override public String displayName() { return nameMessage().toString(); }
    @Override public String description() { return level() == null ? "" : level().stationDescription(slot); }
    @Override public void interact() {
        DailyAdventureLevel level = level();
        if (level != null) level.interact(Dungeon.hero, slot);
    }
    @Override protected boolean act() {
        spend(TICK);
        return true;
    }
    @Override public void damage(int damage, Object source) {}
    @Override public void add(Buff buff) {}
    @Override public boolean reset() { return true; }
}
