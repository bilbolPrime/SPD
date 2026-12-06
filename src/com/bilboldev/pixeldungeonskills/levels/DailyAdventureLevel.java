package com.bilboldev.pixeldungeonskills.levels;

import com.bilboldev.noosa.audio.Sample;
import com.bilboldev.pixeldungeonskills.Assets;
import com.bilboldev.pixeldungeonskills.DailyRun;
import com.bilboldev.pixeldungeonskills.Difficulties;
import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.actors.Actor;
import com.bilboldev.pixeldungeonskills.actors.hero.Hero;
import com.bilboldev.pixeldungeonskills.actors.mobs.DailyFoe;
import com.bilboldev.pixeldungeonskills.actors.mobs.Mob;
import com.bilboldev.pixeldungeonskills.actors.mobs.Monk;
import com.bilboldev.pixeldungeonskills.actors.mobs.Scorpio;
import com.bilboldev.pixeldungeonskills.actors.mobs.Succubus;
import com.bilboldev.pixeldungeonskills.actors.mobs.Warlock;
import com.bilboldev.pixeldungeonskills.actors.mobs.npcs.DailyStation;
import com.bilboldev.pixeldungeonskills.items.Heap;
import com.bilboldev.pixeldungeonskills.items.food.Food;
import com.bilboldev.pixeldungeonskills.items.potions.PotionOfHealing;
import com.bilboldev.pixeldungeonskills.items.potions.PotionOfMana;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;
import com.bilboldev.pixeldungeonskills.sprites.CharSprite;
import com.bilboldev.pixeldungeonskills.sprites.DailyStationSprite;
import com.bilboldev.pixeldungeonskills.windows.WndMessage;
import com.bilboldev.pixeldungeonskills.windows.WndOptions;
import com.bilboldev.utils.Random;
import com.bilboldev.utils.Callback;
import java.util.ArrayList;
import java.util.Arrays;

public abstract class DailyAdventureLevel extends DailyLevel {
    protected final ArrayList<Chamber> chambers = new ArrayList<>();
    protected int theme, startRoom, exitRoom;
    private boolean operating;

    protected static class Chamber {
        final int x, y, width, height, center;
        Chamber(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            center = x + width / 2 + (y + height / 2) * WIDTH;
        }
    }

    protected void buildRooms(int event, int region) {
        scenario = event;
        theme = region;
        feeling = Feeling.NONE;
        viewDistance = region == 5 ? 6 : 8;
        Arrays.fill(map, Terrain.WALL);
        chambers.clear();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int width = Random.IntRange(5, 8), height = Random.IntRange(5, 8);
                Chamber room = new Chamber(1 + col * 10 + Random.Int(10 - width),
                        1 + row * 10 + Random.Int(10 - height), width, height);
                chambers.add(room);
                for (int y = room.y; y < room.y + height; y++) {
                    for (int x = room.x; x < room.x + width; x++) {
                        map[x + y * WIDTH] = Terrain.EMPTY;
                    }
                }
            }
        }
        startRoom = Random.Int(chambers.size());
        entrance = chambers.get(startRoom).center;
        boolean[] joined = new boolean[chambers.size()];
        boolean[][] linked = new boolean[chambers.size()][chambers.size()];
        joined[startRoom] = true;
        for (int count = 1; count < chambers.size(); count++) {
            int from = -1, to = -1, best = Integer.MAX_VALUE;
            for (int a = 0; a < chambers.size(); a++) {
                if (!joined[a]) continue;
                for (int b = 0; b < chambers.size(); b++) {
                    if (joined[b]) continue;
                    int cost = distance(chambers.get(a).center, chambers.get(b).center) + Random.Int(7);
                    if (cost < best) {
                        from = a;
                        to = b;
                        best = cost;
                    }
                }
            }
            passage(chambers.get(from).center, chambers.get(to).center);
            linked[from][to] = linked[to][from] = true;
            joined[to] = true;
        }
        for (int i = 0; i < 3; i++) {
            int a = Random.Int(chambers.size()), b = Random.Int(chambers.size());
            if (a != b && !linked[a][b]) {
                passage(chambers.get(a).center, chambers.get(b).center);
                linked[a][b] = linked[b][a] = true;
            }
        }
        int[] reach = distances(entrance);
        exitRoom = startRoom;
        for (int i = 0; i < chambers.size(); i++) {
            if (reach[chambers.get(i).center] > reach[chambers.get(exitRoom).center]) exitRoom = i;
        }
        exit = goal = chambers.get(exitRoom).center;
        map[entrance] = Terrain.ENTRANCE;
        map[exit] = Terrain.EXIT;
        turnLimit = 700;
    }

    private void passage(int from, int to) {
        int x = from % WIDTH, y = from / WIDTH;
        boolean across = Random.Int(2) == 0;
        while (x != to % WIDTH || y != to / WIDTH) {
            if (x != to % WIDTH && (across || y == to / WIDTH)) {
                x += Integer.signum(to % WIDTH - x);
            } else {
                y += Integer.signum(to / WIDTH - y);
            }
            map[x + y * WIDTH] = Terrain.EMPTY;
        }
    }

    protected ArrayList<Integer> sideRooms() {
        ArrayList<Integer> rooms = new ArrayList<>();
        for (int i = 0; i < chambers.size(); i++) if (i != startRoom && i != exitRoom) rooms.add(i);
        return rooms;
    }

    protected int takeRoom(ArrayList<Integer> rooms) { return rooms.remove(Random.Int(rooms.size())); }

    protected boolean open(int cell) {
        return cell >= 0 && cell < LENGTH && (Terrain.flags[map[cell]] & Terrain.PASSABLE) != 0;
    }

    protected int freeCell(int room) {
        ArrayList<Integer> cells = new ArrayList<>();
        Chamber chamber = chambers.get(room);
        for (int y = chamber.y; y < chamber.y + chamber.height; y++) {
            for (int x = chamber.x; x < chamber.x + chamber.width; x++) {
                int cell = x + y * WIDTH;
                if (!open(cell) || cell == entrance || cell == exit || heaps.get(cell) != null) continue;
                boolean occupied = false;
                for (Mob mob : mobs) {
                    if (mob.pos == cell && mob.isAlive()) {
                        occupied = true;
                        break;
                    }
                }
                if (!occupied && (Dungeon.hero == null || Dungeon.hero.pos != cell)) cells.add(cell);
            }
        }
        return cells.isEmpty() ? -1 : cells.get(Random.Int(cells.size()));
    }

    protected void station(int slot, int room) {
        DailyStation station = new DailyStation(slot);
        int center = chambers.get(room).center;
        station.pos = center == entrance || center == exit ? freeCell(room) : center;
        mobs.add(station);
    }

    protected int stationCell(int slot) {
        for (Mob mob : mobs) if (mob instanceof DailyStation && ((DailyStation)mob).slot == slot) return mob.pos;
        return -1;
    }

    protected void refreshStation(int slot) {
        for (Mob mob : mobs) {
            if (mob instanceof DailyStation && ((DailyStation)mob).slot == slot
                    && mob.sprite instanceof DailyStationSprite) {
                ((DailyStationSprite)mob.sprite).frame(stationFrame(slot));
            }
        }
    }

    protected Mob foe() {
        switch (theme) {
            case 0: return new DailyFoe(Random.Int(2));
            case 1: return new DailyFoe(2 + Random.Int(2));
            case 2: return new DailyFoe(8 + Random.Int(3));
            case 3: return new DailyFoe(Random.Int(2) == 0 ? 11 : 9);
            case 4: return Random.Int(2) == 0 ? new Monk() : new Warlock();
            default: return Random.Int(2) == 0 ? new Succubus() : new Scorpio();
        }
    }

    protected void place(Mob mob, int room) {
        int cell = freeCell(room);
        if (cell < 0) return;
        mob.pos = cell;
        mob.noRewards();
        mobs.add(mob);
    }

    @Override protected void createMobs() {
        for (int i = 0; i < chambers.size(); i++) {
            if (i == startRoom) continue;
            int count = theme >= 4 ? 1 : Random.IntRange(1, 2);
            for (int n = 0; n < count; n++) place(foe(), i);
        }
    }

    @Override protected void createItems() {
        ArrayList<Integer> rooms = sideRooms();
        for (int i = 0; i < 3; i++) {
            int cell = freeCell(takeRoom(rooms));
            if (cell < 0) continue;
            drop(i == 0 ? new PotionOfHealing() : new PotionOfMana(), cell);
            drop(new Food(), cell);
            if (i == 0) drop(armoryItem(), cell);
            heaps.get(cell).type = Heap.Type.CHEST;
        }
    }

    protected boolean current(Hero hero) {
        return DailyRun.active() && !DailyRun.finished() && Dungeon.level == this
                && hero != null && hero == Dungeon.hero && hero.isAlive();
    }

    protected boolean nearStation(Hero hero, int slot) {
        for (Mob mob : mobs) if (mob instanceof DailyStation && ((DailyStation)mob).slot == slot)
            return Level.adjacent(hero.pos, mob.pos);
        return false;
    }

    protected void operate(Hero hero, int slot, String prompt, String action, float turns, Runnable effect) {
        if (!current(hero) || operating || !nearStation(hero, slot)) return;
        GameScene.show(new WndOptions(stationName(slot), prompt, action, Messages.get("daily.rescue_leave")) {
            @Override protected void onSelect(int index) {
                if (index != 0 || !current(hero) || operating || !nearStation(hero, slot)) return;
                operating = true;
                hero.busy();
                hero.spend(turns);
                Callback complete = () -> {
                    operating = false;
                    if (current(hero)) {
                        effect.run();
                        Sample.INSTANCE.play(Assets.SND_UNLOCK);
                    }
                    if (hero.sprite != null) hero.sprite.idle();
                    hero.next();
                };
                if (hero.sprite != null) hero.sprite.operate(stationCell(slot), complete);
                else complete.call();
            }
        });
    }

    public void depart(Hero hero) {
        if (!current(hero)) return;
        if (hero.pos != exit || !complete()) {
            GameScene.show(new WndMessage(details()));
            return;
        }
        GameScene.show(new WndOptions(DailyRun.title(DailyRun.day()), Messages.get("daily.adventure_depart"),
                Messages.get("daily.hoard_depart"), Messages.get("daily.rescue_leave")) {
            @Override protected void onSelect(int index) {
                if (index == 0 && current(hero) && hero.pos == exit && complete()) DailyRun.finish(true);
            }
        });
    }

    public abstract String objective();
    public String details() { return objective(); }
    public String progress() { return objective(); }
    public abstract boolean complete();
    public void updateEvent() {}
    public void interact(Hero hero, int slot) {}
    public String stationName(int slot) { return DailyRun.title(DailyRun.day()); }
    public String stationDescription(int slot) { return details(); }
    public int stationFrame(int slot) { return 0; }
    public CharSprite stationSprite(int slot) { return new DailyStationSprite(stationFrame(slot)); }
    public int[] warningCells() { return new int[0]; }

    @Override public String doorName(int cell) {
        if (cell == exit) return Messages.get("daily.adventure_exit");
        if (cell == entrance) return Messages.get("daily.adventure_entrance");
        return null;
    }
    @Override public String doorDescription(int cell) {
        return cell == entrance || cell == exit ? details() : null;
    }
    @Override public boolean insideBossRoom(int cell) { return false; }
    @Override public int randomRespawnCell() {
        int chosen = -1, count = 0;
        for (int cell = 0; cell < LENGTH; cell++) if (open(cell) && Actor.findChar(cell) == null
                && Random.Int(++count) == 0) chosen = cell;
        return chosen;
    }
    @Override public String tilesTex() {
        switch (theme) {
            case 0: return Difficulties.is3d ? Assets.TILES_SEWERS_3D : Assets.TILES_SEWERS;
            case 1: return Difficulties.is3d ? Assets.TILES_PRISON_3D : Assets.TILES_PRISON;
            case 2: return Difficulties.is3d ? Assets.TILES_CAVES_3D : Assets.TILES_CAVES;
            case 3: return Difficulties.is3d ? Assets.TILES_ICE_CAVES_3D : Assets.TILES_ICE_CAVES;
            case 4: return Difficulties.is3d ? Assets.TILES_CITY_3D : Assets.TILES_CITY;
            default: return Difficulties.is3d ? Assets.TILES_HALLS_3D : Assets.TILES_HALLS;
        }
    }
    @Override public String waterTex() {
        switch (theme) {
            case 0: return Assets.WATER_SEWERS;
            case 1: return Assets.WATER_PRISON;
            case 2: return Assets.WATER_CAVES;
            case 3: return Assets.WATER_ICE_CAVES;
            case 4: return Assets.WATER_CITY;
            default: return Assets.WATER_HALLS;
        }
    }
}
