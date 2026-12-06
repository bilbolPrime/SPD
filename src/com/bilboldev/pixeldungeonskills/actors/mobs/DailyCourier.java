package com.bilboldev.pixeldungeonskills.actors.mobs;

import com.bilboldev.pixeldungeonskills.DailyRun;
import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.actors.buffs.Sleep;
import com.bilboldev.pixeldungeonskills.levels.DailyManhuntLevel;
import com.bilboldev.pixeldungeonskills.messages.Message;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.sprites.ThiefSprite;

public class DailyCourier extends Mob {
    private int stop;
    private float departure = -1;
    private boolean resting;

    public DailyCourier() {
        spriteClass = ThiefSprite.class;
        HP = HT = 65;
        defenseSkill = 12;
        EXP = maxLvl = 0;
        noLoot = true;
    }
    @Override public Message nameMessage() { return Message.key("daily.manhunt_courier"); }
    @Override public String displayName() { return nameMessage().toString(); }
    @Override public String description() { return Messages.get("daily.manhunt_rules"); }

    @Override protected boolean act() {
        if (!(Dungeon.level instanceof DailyManhuntLevel) || !DailyRun.active() || DailyRun.finished()
                || !isAlive() || sprite == null) {
            spend(TICK);
            return true;
        }
        if (paralysed || buff(Sleep.class) != null) {
            spend(TICK);
            return true;
        }
        DailyManhuntLevel level = (DailyManhuntLevel)Dungeon.level;
        float now = DailyRun.elapsedTurns();
        if (departure < 0) departure = now + 20;
        if (now < departure) {
            spend(TICK);
            return true;
        }
        if (resting) {
            resting = false;
            if (++stop == level.route.length) {
                DailyRun.fail("daily.manhunt_escaped");
                spend(TICK);
                return true;
            }
        }
        if (pos == level.route[stop]) {
            resting = true;
            departure = now + (stop == level.route.length - 1 ? 20 : 12);
        } else {
            int from = pos;
            Dungeon.level.updateFieldOfView(this);
            if (getCloser(level.route[stop])) {
                spend(1.5f);
                return moveSprite(from, pos);
            }
        }
        spend(TICK);
        return true;
    }

    @Override public void die(Object cause) {
        super.die(cause);
        if (DailyRun.active() && Dungeon.level instanceof DailyManhuntLevel) DailyRun.finish(true);
    }
}
