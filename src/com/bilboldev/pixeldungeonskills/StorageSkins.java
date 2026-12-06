package com.bilboldev.pixeldungeonskills;

import com.bilboldev.noosa.Image;
import com.bilboldev.pixeldungeonskills.messages.Messages;

public final class StorageSkins {
    public static final int COUNT = 5;
    private static final String SELECTED = "selected_storage_skin";

    private StorageSkins() { }

    public static boolean available() {
        return SupporterEntitlements.tier() > 0;
    }

    public static int selected() {
        int skin = Preferences.INSTANCE.getInt(SELECTED, 0);
        return available() && skin >= 1 && skin <= COUNT ? skin : 0;
    }

    public static void choose(int skin) {
        if (skin < 0 || skin > COUNT || skin != 0 && !available()) return;
        Preferences.INSTANCE.put(SELECTED, skin);
    }

    public static String name(int skin) {
        return Messages.get("storage_skins.name_" + skin);
    }

    public static Image image(int skin) {
        if (skin == 0) return new Image(Assets.TERRAIN_SEWERS, 80, 0, 16, 16);
        if (skin < 1 || skin > COUNT) throw new IllegalArgumentException("Unknown storage skin");
        return new Image(Assets.STORAGE_SKINS, (skin - 1) * 16, 0, 16, 16);
    }
}
