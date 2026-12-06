package com.bilboldev.pixeldungeonskills.sprites;

import com.bilboldev.noosa.TextureFilm;
import com.bilboldev.pixeldungeonskills.Assets;

public class DailyStationSprite extends MobSprite {
    public DailyStationSprite() { this(0); }

    public DailyStationSprite(int frame) {
        texture(Assets.DAILY_OBJECTS);
        TextureFilm frames = new TextureFilm(texture, 16, 16);
        idle = new Animation(1, true);
        idle.frames(frames, frame);
        run = idle.clone();
        attack = idle.clone();
        attack.looped = false;
        zap = attack.clone();
        die = attack.clone();
        play(idle);
    }

    public void frame(int frame) {
        TextureFilm frames = new TextureFilm(texture, 16, 16);
        idle.frames(frames, frame);
        play(idle, true);
    }
}
