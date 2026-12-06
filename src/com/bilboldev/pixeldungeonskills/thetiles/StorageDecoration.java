package com.bilboldev.pixeldungeonskills.thetiles;

import com.bilboldev.noosa.Group;
import com.bilboldev.noosa.Image;
import com.bilboldev.pixeldungeonskills.Assets;
import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.StorageSkins;
import com.bilboldev.pixeldungeonskills.levels.Terrain;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;

public final class StorageDecoration extends Group {
    private final Image overhead = new Image(Assets.STORAGE_SKINS);
    private final Image upright = new Image(Assets.STORAGE_SKINS);
    private int skin = -1;

    public StorageDecoration() {
        overhead.frame(0, 0, 16, 16);
        upright.frame(0, 16, 16, 16);
        add(overhead);
        visible = false;
    }

    @Override public void update() {
        super.update();
        int selected = StorageSkins.selected();
        if (selected != skin) {
            skin = selected;
            if (skin > 0) {
                overhead.frame((skin - 1) * 16, 0, 16, 16);
                upright.frame((skin - 1) * 16, 16, 16, 16);
            }
            GameScene.updateMap();
        }
        int cell = Dungeon.level.storage;
        visible = skin > 0 && cell >= 0 && cell < Dungeon.level.map.length
                && Dungeon.level.map[cell] == Terrain.STORAGE;
        if (!visible) return;
        overhead.x = cell % Dungeon.level.width() * 16;
        overhead.y = cell / Dungeon.level.width() * 16;
    }

    public Image upright() {
        return visible ? upright : null;
    }

    @Override public void destroy() {
        upright.destroy();
        super.destroy();
    }
}
