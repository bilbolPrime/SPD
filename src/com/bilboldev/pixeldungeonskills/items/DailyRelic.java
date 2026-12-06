package com.bilboldev.pixeldungeonskills.items;

import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.sprites.ItemSpriteSheet;

public class DailyRelic extends Item {
    {
        image = ItemSpriteSheet.AMULET;
        unique = true;
        stackable = false;
    }
    @Override public String name() { return Messages.get("daily.cargo_relic"); }
    @Override public String info() { return Messages.get("daily.cargo_rules"); }
    @Override public boolean isIdentified() { return true; }
    @Override public boolean isUpgradable() { return false; }
    @Override public int price() { return 0; }
}
