/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */
package com.bilboldev.pixeldungeonskills.actors.hero;

import com.bilboldev.pixeldungeonskills.DailyRun;
import com.bilboldev.pixeldungeonskills.TutorialRun;
import com.bilboldev.pixeldungeonskills.JourneyRun;

import com.bilboldev.pixeldungeonskills.HeroSkins;
import com.bilboldev.pixeldungeonskills.actors.skills.skill4.Talent;

import com.bilboldev.pixeldungeonskills.actors.skills.skill4.RebornSkillTree;

import com.bilboldev.pixeldungeonskills.RebornChallenges;
import com.bilboldev.pixeldungeonskills.messages.Message;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import com.bilboldev.noosa.Camera;
import com.bilboldev.noosa.Game;
import com.bilboldev.noosa.audio.Sample;
import com.bilboldev.pixeldungeonskills.Assets;
import com.bilboldev.pixeldungeonskills.Badges;
import com.bilboldev.pixeldungeonskills.Bones;
import com.bilboldev.pixeldungeonskills.Dungeon;
import com.bilboldev.pixeldungeonskills.LocalCoop;
import com.bilboldev.pixeldungeonskills.Presentation;
import com.bilboldev.pixeldungeonskills.GamesInProgress;
import com.bilboldev.pixeldungeonskills.ResultDescriptions;
import com.bilboldev.pixeldungeonskills.actors.Actor;
import com.bilboldev.pixeldungeonskills.actors.Char;
import com.bilboldev.pixeldungeonskills.actors.buffs.Barkskin;
import com.bilboldev.pixeldungeonskills.actors.buffs.ArmorEvasion;
import com.bilboldev.pixeldungeonskills.actors.buffs.Bleeding;
import com.bilboldev.pixeldungeonskills.actors.buffs.Blindness;
import com.bilboldev.pixeldungeonskills.actors.buffs.Buff;
import com.bilboldev.pixeldungeonskills.actors.buffs.Burning;
import com.bilboldev.pixeldungeonskills.actors.buffs.Combo;
import com.bilboldev.pixeldungeonskills.actors.buffs.Cripple;
import com.bilboldev.pixeldungeonskills.actors.buffs.Fletching;
import com.bilboldev.pixeldungeonskills.actors.buffs.Fury;
import com.bilboldev.pixeldungeonskills.actors.buffs.GasesImmunity;
import com.bilboldev.pixeldungeonskills.actors.buffs.Hunger;
import com.bilboldev.pixeldungeonskills.actors.buffs.Hunting;
import com.bilboldev.pixeldungeonskills.actors.buffs.Invisibility;
import com.bilboldev.pixeldungeonskills.actors.buffs.Light;
import com.bilboldev.pixeldungeonskills.actors.buffs.ManaRegeneration;
import com.bilboldev.pixeldungeonskills.actors.buffs.SkillRecovery;
import com.bilboldev.pixeldungeonskills.actors.buffs.Ooze;
import com.bilboldev.pixeldungeonskills.actors.buffs.Paralysis;
import com.bilboldev.pixeldungeonskills.actors.buffs.Poison;
import com.bilboldev.pixeldungeonskills.actors.buffs.Regeneration;
import com.bilboldev.pixeldungeonskills.actors.buffs.Roots;
import com.bilboldev.pixeldungeonskills.actors.buffs.Charm;
import com.bilboldev.pixeldungeonskills.actors.buffs.Sleep;
import com.bilboldev.pixeldungeonskills.actors.buffs.Slow;
import com.bilboldev.pixeldungeonskills.actors.buffs.SnipersMark;
import com.bilboldev.pixeldungeonskills.actors.buffs.Vertigo;
import com.bilboldev.pixeldungeonskills.actors.buffs.Weakness;
import com.bilboldev.pixeldungeonskills.actors.mobs.Bestiary;
import com.bilboldev.pixeldungeonskills.actors.mobs.ColdGirl;
import com.bilboldev.pixeldungeonskills.actors.mobs.Mob;
import com.bilboldev.pixeldungeonskills.actors.mobs.npcs.HiredMerc;
import com.bilboldev.pixeldungeonskills.actors.mobs.npcs.NPC;
import com.bilboldev.pixeldungeonskills.actors.mobs.npcs.SummonedPet;
import com.bilboldev.pixeldungeonskills.actors.skills.CurrentSkills;
import com.bilboldev.pixeldungeonskills.actors.skills.Skill;
import com.bilboldev.pixeldungeonskills.actors.skills.skilltree.HuntressSkillTree;
import com.bilboldev.pixeldungeonskills.actors.skills.skilltree.MageSkillTree;
import com.bilboldev.pixeldungeonskills.actors.skills.skilltree.MercenarySkillTree;
import com.bilboldev.pixeldungeonskills.actors.skills.skilltree.NecromancerSkillTree;
import com.bilboldev.pixeldungeonskills.actors.skills.skilltree.RogueSkillTree;
import com.bilboldev.pixeldungeonskills.actors.skills.skilltree.SkillTree;
import com.bilboldev.pixeldungeonskills.actors.skills.skilltree.WarriorSkillTree;
import com.bilboldev.pixeldungeonskills.effects.CheckedCell;
import com.bilboldev.pixeldungeonskills.effects.Flare;
import com.bilboldev.pixeldungeonskills.effects.Pushing;
import com.bilboldev.pixeldungeonskills.effects.Speck;
import com.bilboldev.pixeldungeonskills.effects.Stab;
import com.bilboldev.pixeldungeonskills.items.Amulet;
import com.bilboldev.pixeldungeonskills.items.Ankh;
import com.bilboldev.pixeldungeonskills.items.DewVial;
import com.bilboldev.pixeldungeonskills.items.Dewdrop;
import com.bilboldev.pixeldungeonskills.items.Gold;
import com.bilboldev.pixeldungeonskills.items.Heap;
import com.bilboldev.pixeldungeonskills.items.Heap.Type;
import com.bilboldev.pixeldungeonskills.items.Item;
import com.bilboldev.pixeldungeonskills.items.EquipmentAttribute;
import com.bilboldev.pixeldungeonskills.items.KindOfWeapon;
import com.bilboldev.pixeldungeonskills.items.armor.Armor;
import com.bilboldev.pixeldungeonskills.items.armor.ArmorPrefix;
import com.bilboldev.pixeldungeonskills.items.keys.GoldenKey;
import com.bilboldev.pixeldungeonskills.items.keys.Key;
import com.bilboldev.pixeldungeonskills.items.keys.SkeletonKey;
import com.bilboldev.pixeldungeonskills.items.keys.IronKey;
import com.bilboldev.pixeldungeonskills.items.potions.Potion;
import com.bilboldev.pixeldungeonskills.items.potions.PotionOfMight;
import com.bilboldev.pixeldungeonskills.items.potions.PotionOfStrength;
import com.bilboldev.pixeldungeonskills.items.rings.RingOfAccuracy;
import com.bilboldev.pixeldungeonskills.items.rings.RingOfDetection;
import com.bilboldev.pixeldungeonskills.items.rings.RingOfElements;
import com.bilboldev.pixeldungeonskills.items.rings.RingOfEvasion;
import com.bilboldev.pixeldungeonskills.items.rings.RingOfHaste;
import com.bilboldev.pixeldungeonskills.items.rings.RingOfShadows;
import com.bilboldev.pixeldungeonskills.items.rings.RingOfThorns;
import com.bilboldev.pixeldungeonskills.items.scrolls.Scroll;
import com.bilboldev.pixeldungeonskills.items.scrolls.ScrollOfMagicMapping;
import com.bilboldev.pixeldungeonskills.items.scrolls.ScrollOfRecharging;
import com.bilboldev.pixeldungeonskills.items.scrolls.ScrollOfUpgrade;
import com.bilboldev.pixeldungeonskills.items.scrolls.ScrollOfEnchantment;
import com.bilboldev.pixeldungeonskills.items.wands.Wand;
import com.bilboldev.pixeldungeonskills.items.wands.WandOfMagicCasting;
import com.bilboldev.pixeldungeonskills.items.weapon.melee.MeleeWeapon;
import com.bilboldev.pixeldungeonskills.items.weapon.ice.GlacierCleaver;
import com.bilboldev.pixeldungeonskills.items.weapon.missiles.Arrow;
import com.bilboldev.pixeldungeonskills.items.weapon.missiles.MissileWeapon;
import com.bilboldev.pixeldungeonskills.levels.DailyLevel;
import com.bilboldev.pixeldungeonskills.levels.DailyMineLevel;
import com.bilboldev.pixeldungeonskills.levels.DailyHuntLevel;
import com.bilboldev.pixeldungeonskills.levels.DailySealLevel;
import com.bilboldev.pixeldungeonskills.levels.DailyOutpostLevel;
import com.bilboldev.pixeldungeonskills.levels.DailyHoardLevel;
import com.bilboldev.pixeldungeonskills.levels.DailyAdventureLevel;
import com.bilboldev.pixeldungeonskills.levels.Level;
import com.bilboldev.pixeldungeonskills.levels.Terrain;
import com.bilboldev.pixeldungeonskills.levels.features.AlchemyPot;
import com.bilboldev.pixeldungeonskills.levels.features.Chasm;
import com.bilboldev.pixeldungeonskills.levels.features.Sign;
import com.bilboldev.pixeldungeonskills.plants.Earthroot;
import com.bilboldev.pixeldungeonskills.scenes.GameScene;
import com.bilboldev.pixeldungeonskills.scenes.InterlevelScene;
import com.bilboldev.pixeldungeonskills.scenes.SurfaceScene;
import com.bilboldev.pixeldungeonskills.sprites.CharSprite;
import com.bilboldev.pixeldungeonskills.sprites.HeroSprite;
import com.bilboldev.pixeldungeonskills.ui.AttackIndicator;
import com.bilboldev.pixeldungeonskills.ui.BuffIndicator;
import com.bilboldev.pixeldungeonskills.ui.StatusPane;
import com.bilboldev.pixeldungeonskills.messages.Messages;
import com.bilboldev.pixeldungeonskills.utils.GLog;
import com.bilboldev.pixeldungeonskills.windows.WndMessage;
import com.bilboldev.pixeldungeonskills.windows.WndOptions;
import com.bilboldev.pixeldungeonskills.windows.WndResurrect;
import com.bilboldev.pixeldungeonskills.windows.WndStorage;
import com.bilboldev.pixeldungeonskills.windows.WndTradeItem;
import com.bilboldev.utils.Bundle;
import com.bilboldev.utils.Callback;
import com.bilboldev.utils.Random;
import com.bilboldev.pixeldungeonskills.network.PartySession;
import com.bilboldev.pixeldungeonskills.items.essences.Essence;
import com.bilboldev.pixeldungeonskills.actors.buffs.EssenceEffect;
public class Hero extends Char {
    public transient boolean tutorial;
    public int skillSystem = 3;
    public int skin;
    public int accessory;

    public String spritesheet() {
        return HeroSkins.sheet(heroClass, skin);
    }
    private int bonusHealth;
    private int bonusMana;
    private boolean restoringInventory;
    private final int[] essenceBonuses = new int[Essence.Type.values().length];
    private final int[] essenceSkills = new int[Talent.values().length];
    private int essenceBloodFraction;

    public int essenceBonus(Essence.Type type) {
        return Dungeon.rules().hasRebornEncounters() && isAlive() ? essenceBonuses[type.ordinal()] : 0;
    }

    public int essenceSkillBonus(int skill) {
        return Dungeon.rules().hasRebornEncounters() && isAlive() && skillSystem == 4 ? essenceSkills[skill] : 0;
    }

    public void essenceLifeSteal(int damage, int percent) {
        long earned = (long)damage * percent + essenceBloodFraction;
        int amount = (int)Math.min(Math.max(0L, (long)HT - HP), earned / 100);
        essenceBloodFraction = (int)(earned % 100);
        HP += amount;
        if (amount > 0) showRecovery(amount, false);
    }

    private void refreshEssences() {
        Arrays.fill(essenceBonuses, 0);
        Arrays.fill(essenceSkills, 0);
        if (!Dungeon.rules().hasRebornEncounters() || !isAlive()) return;
        for (Item item : belongings.backpack) {
            if (!(item instanceof Essence)) continue;
            Essence essence = (Essence)item;
            int index = essence.type.ordinal();
            essenceBonuses[index] = (int)Math.min(Integer.MAX_VALUE, (long)essenceBonuses[index] + essence.bonus());
            if (essence.type == Essence.Type.MEMORY && essence.skill() >= 0 && skillSystem == 4) {
                int skill = essence.skill();
                essenceSkills[skill] = (int)Math.min(Integer.MAX_VALUE, (long)essenceSkills[skill] + essence.bonus());
            }
        }
    }

    public RebornSkillTree talents() {
        return skillTree instanceof RebornSkillTree
                ? (RebornSkillTree)skillTree : null;
    }

    public void refreshBonuses() {
        if (restoringInventory) return;
        refreshEssences();
        int health = (int)Math.min(Integer.MAX_VALUE, (talents() == null ? 0L : talents().healthBonus()) + attribute(EquipmentAttribute.Type.HEALTH) + essenceBonus(Essence.Type.VITAL));
        int mana = (int)Math.min(Integer.MAX_VALUE, (talents() == null ? 0L : talents().manaBonus()) + attribute(EquipmentAttribute.Type.MANA) + essenceBonus(Essence.Type.ARCANE));
        HT = (int)Math.max(1, Math.min(Integer.MAX_VALUE, (long)HT + health - bonusHealth));
        MMP = (int)Math.max(0, Math.min(Integer.MAX_VALUE, (long)MMP + mana - bonusMana));
        HP = Math.min(HP, HT);
        MP = Math.min(MP, MMP);
        bonusHealth = health;
        bonusMana = mana;
        if (talents() != null && Dungeon.level != null) {
            for (Mob mob : new ArrayList<>(Dungeon.level.mobs)) {
                if (mob instanceof SummonedPet && ((SummonedPet)mob).owner() == this) {
                    ((SummonedPet)mob).refreshTalent();
                }
            }
        }
    }

    public int attribute(EquipmentAttribute.Type type) {
        return EquipmentAttribute.bonus(this, type);
    }

    public boolean canUseSkill(int mana) {
        return MP >= mana && (!RebornChallenges.active(RebornChallenges.BLOOD_MAGIC) || HP > mana);
    }

    public void spendSkillMana(int mana) {
        MP -= mana;
        if (RebornChallenges.active(RebornChallenges.BLOOD_MAGIC)) {
            HP = Math.max(1, HP - mana);
        }
    }

    @Override
    public Message nameMessage() {
        return Message.hero(this);
    }

	private static final String TXT_LEAVE = "One does not simply leave Pixel Dungeon.";

	private static final String TXT_LEVEL_UP = "level up!";
	private static final String TXT_NEW_LEVEL =
		"Welcome to level %d! Now you are healthier and more focused. " +
		"It's easier for you to hit enemies and dodge their attacks.";

	public static final String TXT_YOU_NOW_HAVE	= "You now have %s";

	private static final String TXT_SOMETHING_ELSE	= "custom.generated.entry_there_is_something_else_here_b562b5d670";
	private static final String TXT_LOCKED_CHEST	= "This chest is locked and you don't have matching key";
	private static final String TXT_LOCKED_DOOR		= "You don't have a matching key";
	private static final String TXT_NOTICED_SMTH	= "You noticed something";

	private static final String TXT_WAIT	= "...";
	private static final String TXT_SEARCH	= "search";

	private static String text( String key, Object... args ) {
		return Messages.get( Hero.class, key, args );
	}

	private static String buffText( Class<? extends Buff> type, String key ) {
		return Messages.get( type, key );
	}

	public static final int STARTING_STR = 10;

	private static final float TIME_TO_REST		= 1f;
	private static final float TIME_TO_SEARCH	= 2f;

	public HeroClass heroClass = HeroClass.ROGUE;
	public HeroSubClass subClass = HeroSubClass.NONE;

    public CurrentSkills heroSkills = CurrentSkills.MAGE;

    public SkillTree skillTree = new WarriorSkillTree(0, 0).build();

    public HiredMerc hiredMerc = null;

	protected int attackSkill = 10;
    protected int defenseSkill = 5;

	public boolean ready = false;

    public int rebornActions;

	public HeroAction curAction = null;
	public HeroAction lastAction = null;

	protected Char enemy;

	public Armor.Glyph killerGlyph = null;

	private Item theKey;

	public boolean restoreHealth = false;

	public MissileWeapon rangedWeapon = null;
	public Belongings belongings;
    public Storage storage;

	public int STR;
	public boolean weakened = false;

	public float awareness;

	public int lvl = 1;
	public int exp = 0;

    public int difficulty = 0;

    public boolean checkMerc = false;

	private ArrayList<Mob> visibleEnemies;
    public static WandOfMagicCasting haxWand = new WandOfMagicCasting();

	public Hero() {
		super();
		name = "you";

		HP = HT = 20;
		STR = STARTING_STR;
		awareness = 0.1f;

		belongings = new Belongings( this );
        storage = new Storage( this );

		visibleEnemies = new ArrayList<Mob>();
	}

	public int STR() {
		return weakened ? STR - 2 : STR;
	}

	private static final String ATTACK		= "attackSkill";
	private static final String DEFENSE		= "defenseSkill";
	private static final String STRENGTH	= "STR";
	private static final String LEVEL		= "lvl";
	private static final String EXPERIENCE	= "exp";

    private static final String DIFFICULTY	= "editdifficulty";

    private static final String VERSION_SAVE = "verisionofsave";
    private static final String SKILLS_AVAILABLE = "availableskills";

    private static final String MERC_TYPE = "merctype";
    private static final String MERC_HEALTH = "merchealth";
    private static final String MERC_SKILL = "mercskill";

    private static final int  skills_reset_version = 19;
	private static final int  skills_3_reset_version = 118;
	@Override
	public void storeInBundle( Bundle bundle ) {
        bundle.put("skill_system", skillSystem);
        bundle.put("hero_skin", skin);
        bundle.put("hero_accessory", accessory);
        bundle.put("bonus_health", bonusHealth);
        if (essenceBloodFraction > 0) bundle.put("essence_blood_fraction", essenceBloodFraction);
        bundle.put("bonus_mana", bonusMana);
        if (Dungeon.rules().hasRebornEncounters()) bundle.put("reborn_actions", rebornActions);

		super.storeInBundle( bundle );

		heroClass.storeInBundle( bundle );
		subClass.storeInBundle( bundle );

        if (skillSystem == 3) heroSkills.storeInBundle(bundle);
		skillTree.storeInBundle(bundle);
        int sticky = -1;
        Skill[] skills = LocalCoop.skills(this);
        for (int i = 0; i < skills.length; i++) if (skills[i] == heroSkills.lastUsed) sticky = i;
        bundle.put("sticky_skill", sticky);

        bundle.put( SKILLS_AVAILABLE,  Skill.availableSkill);
		bundle.put( ATTACK, attackSkill );
		bundle.put( DEFENSE, defenseSkill );

		bundle.put( STRENGTH, STR );

		bundle.put( LEVEL, lvl );
		bundle.put( EXPERIENCE, exp );

        bundle.put( DIFFICULTY, difficulty );

        bundle.put(VERSION_SAVE, Game.versionBuild);

        if(hiredMerc != null)
        {
            bundle.put(MERC_TYPE, hiredMerc.mercType);
            bundle.put(MERC_HEALTH, hiredMerc.HP);
            bundle.put(MERC_SKILL, hiredMerc.skill.level);
        }

		belongings.storeInBundle( bundle );

        storage.storeInBundle(bundle);

	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
        skillSystem = bundle.getInt("skill_system") == 4 ? 4 : 3;
        skin = bundle.getInt("hero_skin") == 1 ? 1 : 0;
        accessory = com.bilboldev.pixeldungeonskills.CosmeticAccessories.valid(bundle.getInt("hero_accessory"));
        restoringInventory = true;
        essenceBloodFraction = Math.max(0, Math.min(99, bundle.getInt("essence_blood_fraction")));
        bonusHealth = bundle.getInt("bonus_health");
        bonusMana = bundle.getInt("bonus_mana");
        rebornActions = bundle.getInt("reborn_actions");
		super.restoreFromBundle( bundle );
		heroClass = HeroClass.restoreInBundle( bundle );
		subClass = HeroSubClass.restoreInBundle( bundle );

		attackSkill = bundle.getInt( ATTACK );
		defenseSkill = bundle.getInt( DEFENSE );

		STR = bundle.getInt( STRENGTH );
		updateAwareness();

		lvl = bundle.getInt( LEVEL );
		exp = bundle.getInt( EXPERIENCE );

        Dungeon.setDifficulty(bundle.getInt(DIFFICULTY));
        difficulty = Dungeon.difficulty;

        String tmp = bundle.getString(MERC_TYPE);
        if(!JourneyRun.active() && tmp != null && tmp != "")
        {
            try
            {
                HiredMerc.MERC_TYPES tmpType = HiredMerc.MERC_TYPES.valueOf(tmp);
                hiredMerc = new HiredMerc(tmpType);
                checkMerc = true;
                hiredMerc.spawn(lvl, bundle.getInt(MERC_HEALTH));
                hiredMerc.skillLevel( bundle.getInt(MERC_SKILL));
            }
            catch (Exception ex)
            {

            }
        }

        belongings.restoreFromBundle( bundle );
        storage.restoreFromBundle(bundle);

        if(bundle.getInt(VERSION_SAVE) < skills_3_reset_version)
		{
			switch (heroClass)
			{
				case WARRIOR: heroSkills = CurrentSkills.WARRIOR;
					skillTree = new WarriorSkillTree(0,0 ).build();
					break;
				case MERCENARY: heroSkills = CurrentSkills.MERCENARY;
					skillTree = new MercenarySkillTree(0, 0 ).build();
					break;
				case MAGE: heroSkills = CurrentSkills.MAGE;
					skillTree = new MageSkillTree(0,0 ).build();
					break;
				case NECROMANCER: heroSkills = CurrentSkills.NECROMANCER;
					skillTree = new NecromancerSkillTree(0, 0 ).build();
					break;
				case ROGUE: heroSkills = CurrentSkills.ROGUE;
					skillTree = new RogueSkillTree(0,0 ).build();
					break;
				case HUNTRESS: heroSkills = CurrentSkills.HUNTRESS;
					skillTree = new HuntressSkillTree(0,0 ).build();
					break;
			}
			heroSkills.init(this);
			Skill.availableSkill = Skill.STARTING_SKILL + lvl - 1;
			if(subClass != null){
				skillTree.subclassChosen(subClass);
			}
		}
        else if(bundle.getInt(VERSION_SAVE) < skills_reset_version)
        {
            switch (heroClass)
            {
                case WARRIOR: heroSkills = CurrentSkills.WARRIOR;
                    break;
				case MERCENARY: heroSkills = CurrentSkills.MERCENARY;
					break;
                case MAGE: heroSkills = CurrentSkills.MAGE;
                    break;
				case NECROMANCER: heroSkills = CurrentSkills.NECROMANCER;
					break;
                case ROGUE: heroSkills = CurrentSkills.ROGUE;
                    break;
                case HUNTRESS: heroSkills = CurrentSkills.HUNTRESS;
                    break;
            }
            heroSkills.init(this);
            Skill.availableSkill = Skill.STARTING_SKILL + lvl * 2;
        }
        else
        {
            heroSkills = skillSystem == 4 ? CurrentSkills.valueOf(heroClass.name()) : CurrentSkills.restoreFromBundle(bundle);
            heroSkills.init(this);
            if (skillSystem == 3) heroSkills.restoreSkillsFromBundle(bundle);
            skillTree = skillSystem == 4 ? new RebornSkillTree(this) : heroSkills.getSkillTree();
			skillTree.restoreSkillsFromBundle(bundle);
            Skill.availableSkill = bundle.getInt(SKILLS_AVAILABLE);
            if (talents() != null) Skill.availableSkill += talents().refundedPoints();
        }
        Skill[] skills = LocalCoop.skills(this);
        int sticky = bundle.contains("sticky_skill") ? bundle.getInt("sticky_skill") : -1;
        heroSkills.lastUsed = sticky >= 0 && sticky < skills.length ? skills[sticky] : null;
        restoringInventory = false;
        if (Dungeon.rules().hasRebornEncounters()) refreshBonuses();
	}

	public static void preview( GamesInProgress.Info info, Bundle bundle ) {
		info.level = bundle.getInt( LEVEL );
        info.skin = bundle.getInt("hero_skin") == 1 ? 1 : 0;
		info.armorTier = Armor.previewTier(bundle.getBundle("armor"));
		info.difficulty = info.rules.difficulty(bundle.getInt(DIFFICULTY));
	}

	public String className() {
		return subClass == null || subClass == HeroSubClass.NONE ? heroClass.title() : subClass.title();
	}

	public void live() {
        Buff.affect( this, ManaRegeneration.class );
		Buff.affect( this, Regeneration.class );
		Buff.affect( this, Hunger.class );
        Buff.affect( this, Fletching.class);
        Buff.affect( this, Hunting.class);
    }

	public int tier() {
		return belongings.armor == null ? 0 : belongings.armor.tier;
	}

	public boolean shoot( Char enemy, MissileWeapon wep ) {
		if (wep instanceof Arrow && talents() != null) talents().prepareShot(false);

		rangedWeapon = wep;
		boolean result = attack( enemy );
		rangedWeapon = null;

		return result;
	}

    public boolean shootThrough( Char enemy, MissileWeapon wep ) {
        if (wep instanceof Arrow && talents() != null) talents().prepareShot(false);

        rangedWeapon = wep;
        boolean result = attack( enemy );

        return result;
    }

	@Override
	public int attackSkill( Char target ) {
		return attackSkill(target, rangedWeapon != null ? rangedWeapon : belongings.weapon);
	}

	public int attackSkill(Char target, int meleeBonus) {
		return attackSkill(target, meleeBonus, rangedWeapon != null ? rangedWeapon : belongings.weapon);
	}

	public int attackSkill(Char target, KindOfWeapon wep) {
		int meleeBonus = wep != null && wep != rangedWeapon ? heroSkills.passiveB1.toHitBonus() : 0;
		return attackSkill(target, meleeBonus, wep);
	}

	private int attackSkill(Char target, int meleeBonus, KindOfWeapon wep) {

		int bonus = 0;
		for (Buff buff : buffs( RingOfAccuracy.Accuracy.class )) {
			bonus += ((RingOfAccuracy.Accuracy)buff).level;
		}
		float accuracy = (bonus == 0) ? 1 : (float)Math.pow( 1.4, bonus );
		boolean ranged = rangedWeapon != null && wep == rangedWeapon;
		if (ranged && Level.distance( pos, target.pos ) == 1) {
			accuracy *= 0.5f;
		}

        int attackSkillTmp = attackSkill + attribute(EquipmentAttribute.Type.ACCURACY);

        if(wep instanceof MeleeWeapon){
        	attackSkillTmp += skillTree.getMeleeAttackSkillBonus();
		}

		if (ranged && Level.distance( pos, target.pos ) > 1) {
			attackSkillTmp += skillTree.getRangedAttackSkillBonus();
		}

		if (wep != null) {
            if(!ranged)
            {
                return (int)((attackSkillTmp + meleeBonus) * accuracy * wep.acuracyFactor( this ));
            }
			return (int)(attackSkillTmp * accuracy * wep.acuracyFactor( this ));
		} else {
			return (int)(attackSkillTmp * accuracy);
		}
	}

	@Override
	public int defenseSkill( Char enemy ) {

		int bonus = 0;
		for (Buff buff : buffs( RingOfEvasion.Evasion.class )) {
			bonus += ((RingOfEvasion.Evasion)buff).level;
		}
		float evasion = bonus == 0 ? 1 : (float)Math.pow( 1.2, bonus );
		if (paralysed) {
			evasion /= 2;
		}

		int aEnc = belongings.armor != null ? belongings.armor.STR - STR() : 0;

		int calculatedDefenseSkill = (int)Math.min(Integer.MAX_VALUE, (long)defenseSkill + skillTree.evasionDefenceBonus()
				+ attribute(EquipmentAttribute.Type.EVASION) + essenceBonus(Essence.Type.WIND)
				+ (talents() == null ? 0 : talents().evasion(enemy)));
		if (belongings.armor != null && belongings.armor.prefix == ArmorPrefix.ELUSIVE
				&& buff(ArmorEvasion.class) != null) {
			calculatedDefenseSkill += ArmorEvasion.BONUS;
		}

		if (aEnc > 0) {
			return (int)(calculatedDefenseSkill * evasion / Math.pow( 1.5, aEnc ));
		} else {

			if (heroClass == HeroClass.ROGUE) {

				if (curAction != null && subClass == HeroSubClass.FREERUNNER && !isStarving()) {
					evasion *= 2;
				}

				return (int)((calculatedDefenseSkill - aEnc) * evasion);
			} else {
				return (int)(calculatedDefenseSkill * evasion);
			}
		}
	}

	@Override
	public int dr() {
		long dr = belongings.armor != null ? Math.max( belongings.armor.DR(), 0 ) : 0;
		Barkskin barkskin = buff( Barkskin.class );
		if (barkskin != null) {
			dr += barkskin.level();
		}
		return (int)Math.min(Integer.MAX_VALUE, dr + (talents() == null ? 0 : talents().armorBonus())
				+ attribute(EquipmentAttribute.Type.ARMOR) + essenceBonus(Essence.Type.STONE));
	}

	@Override
	public int damageRoll() {
		KindOfWeapon wep = rangedWeapon != null ? rangedWeapon : belongings.weapon;
		int dmg;
		if (wep != null) {
			dmg = wep.damageRoll( this );
		} else {
			dmg = STR() > 10 ? Random.IntRange( 1, STR() - 9 ) : 1;
		}

		if(wep instanceof MeleeWeapon && skillTree != null){
			dmg *= skillTree.getMeleeModifier();
		}

		dmg *= 1 + attribute(rangedWeapon == null ? EquipmentAttribute.Type.MELEE : EquipmentAttribute.Type.RANGED) / 100f;
		dmg = (int)Math.min(Integer.MAX_VALUE, (long)dmg + EssenceEffect.attackBonus(this)
				+ (rangedWeapon == null ? essenceBonus(Essence.Type.IRON) : 0));
		return buff( Fury.class ) != null ? (int)(dmg * 1.5f) : dmg;
	}

	@Override
	public float speed() {

		int aEnc = belongings.armor != null ? belongings.armor.STR - STR() : 0;
		if (aEnc > 0) {

			return armorSpeed(super.speed() * EssenceEffect.movement(this));

		} else {

			float speed = super.speed() * EssenceEffect.movement(this) * (talents() == null ? 1 : talents().movement());
			return ((HeroSprite)sprite).sprint( subClass == HeroSubClass.FREERUNNER && !isStarving() ) ? 1.6f * speed : speed;

		}
	}

	public float armorSpeed(float speed) {
		int encumbrance = belongings.armor != null ? belongings.armor.STR - STR() : 0;
		return encumbrance > 0 ? (float)(speed * Math.pow(1.3, -encumbrance)) : speed;
	}

	public float attackDelay() {
		KindOfWeapon wep = rangedWeapon != null ? rangedWeapon : belongings.weapon;
		if (wep != null) {

			if(wep instanceof MeleeWeapon){
				return wep.speedFactor( this ) / skillTree.getMeleeSpeedBonus();
			}

			return wep.speedFactor( this ) / (talents() == null || rangedWeapon == null ? 1 : talents().missileSpeed());

		} else {
			return 1f;
		}
	}

	@Override
	public void spend( float time ) {
        if (!TutorialRun.valid(this)) return;
        if (Dungeon.rules().hasRebornEncounters() && time > 0 && !paralysed) rebornActions++;
		if (LocalCoop.contains(this) && Dungeon.hero != this) {
			final float spent = time;
			LocalCoop.withHero(this, () -> {
				Skill.skillTrack += spent;
			});
		} else {
			Skill.skillTrack += time;
		}

		DailyRun.spend(hasteTime(time));
		super.spend(hasteTime(time));
	}

	public float hasteTime(float time) {
		int hasteLevel = 0;
		for (Buff buff : buffs( RingOfHaste.Haste.class )) {
			hasteLevel += ((RingOfHaste.Haste)buff).level;
		}
		return hasteLevel == 0 ? time : (float)(time * Math.pow(1.1, -hasteLevel));
	}

	public void spendAndNext( float time ) {
		busy();
		spend( time );
		next();
	}

	@Override
	public boolean act() {
        if (!TutorialRun.valid(this)) return false;
        if (DailyRun.checkTime()) return false;
        if (Dungeon.level instanceof DailyAdventureLevel) {
            ((DailyAdventureLevel)Dungeon.level).updateEvent();
            if (DailyRun.finished()) return false;
        }
        else if (Dungeon.level instanceof DailySealLevel) ((DailySealLevel)Dungeon.level).updateRitual();
        else if (Dungeon.level instanceof DailyOutpostLevel) ((DailyOutpostLevel)Dungeon.level).updateSiege();
        else if (Dungeon.level instanceof DailyHoardLevel) ((DailyHoardLevel)Dungeon.level).updateAlarm();
        refreshBonuses();
        if (talents() != null) Buff.affect(this, SkillRecovery.class);

		super.act();

		if (paralysed) {
			LocalCoop.pauseFollowing(this);
			curAction = null;

			spendAndNext( TICK );
			return false;
		}

		checkVisibleMobs();
		AttackIndicator.updateState();
		if (LocalCoop.active() && LocalCoop.runCommand(this)) return false;
		LocalCoop.updateFollowing(this);
		if (LocalCoop.following(this)) {
			int step = followStep();
			if (step != -1) {
				busy();
				if (step == pos) {
					spendAndNext(1 / speed());
					return false;
				}
				if (getCloser(step)) return true;
			}
			interrupt();
		}

		if (curAction == null) {

			if (restoreHealth) {
				if (isStarving() || HP >= HT) {
					restoreHealth = false;
				} else {
					spend( TIME_TO_REST ); next();
					return false;
				}
			}

			ready();
			return false;

		} else {

			restoreHealth = false;

			ready = false;

			if (curAction instanceof HeroAction.Move) {

				return actMove( (HeroAction.Move)curAction );

			} else
			if (curAction instanceof HeroAction.Interact) {

				return actInteract( (HeroAction.Interact)curAction );

			} else
            if (curAction instanceof HeroAction.Discuss) {

                return actDiscuss((HeroAction.Discuss) curAction);

            } else
			if (curAction instanceof HeroAction.Buy) {

				return actBuy((HeroAction.Buy) curAction);

			}else
			if (curAction instanceof HeroAction.PickUp) {

				return actPickUp((HeroAction.PickUp) curAction);

			} else
			if (curAction instanceof HeroAction.OpenChest) {

				return actOpenChest((HeroAction.OpenChest) curAction);

			} else
			if (curAction instanceof HeroAction.Unlock) {

				return actUnlock((HeroAction.Unlock) curAction);

			} else
			if (curAction instanceof HeroAction.Descend) {

				return actDescend((HeroAction.Descend) curAction);

			} else
			if (curAction instanceof HeroAction.Ascend) {

				return actAscend((HeroAction.Ascend) curAction);

			} else
			if (curAction instanceof HeroAction.Attack) {

				return actAttack((HeroAction.Attack) curAction);

			} else
			if (curAction instanceof HeroAction.Cook) {

				return actCook((HeroAction.Cook) curAction);

			}
            else
            if (curAction instanceof HeroAction.Storage) {

                return actStorage((HeroAction.Storage) curAction);

            }
		}

		return false;
	}

	public void busy() {
		ready = false;
	}

	protected void ready() {
		sprite.idle();
		curAction = null;
		ready = true;

		GameScene.ready();
	}

	public void interrupt() {
		interrupt(PartySession.StopReason.INTERRUPTED);
	}

	public void interrupt(PartySession.StopReason reason) {
		if (reason == PartySession.StopReason.CANCELLED) LocalCoop.stopFollowing(this);
		else LocalCoop.pauseFollowing(this);
		PartySession.interrupted(this, reason);
		if (PartySession.network()) restoreHealth = false;
		if (LocalCoop.active()) LocalCoop.cancelCommand(this);
		if (isAlive() && curAction != null && curAction.dst != pos) {
			lastAction = curAction;
		}
		curAction = null;
	}

	public void resume() {
		if (!isAlive() || lastAction == null) return;
		if (PartySession.input(this, "resume", 0)) return;
		curAction = lastAction;
		lastAction = null;
		if (LocalCoop.contains(this)) {
			LocalCoop.cancelCommand(this);
			ready = false;
			next();
			return;
		}
		act();
	}

	private boolean actMove( HeroAction.Move action ) {

		if (getCloser( action.dst )) {

			return true;

		} else {
			if (Dungeon.level.map[pos] == Terrain.SIGN) {
				Sign.read( pos );
			}
			ready();
			if (Dungeon.level instanceof DailySealLevel) ((DailySealLevel)Dungeon.level).interactSite(this);

			return false;
		}
	}

	private boolean actInteract( HeroAction.Interact action ) {

		NPC npc = action.npc;

		if (Level.adjacent( pos, npc.pos )) {

			ready();
			sprite.turnTo( pos, npc.pos );
			npc.interact();
			return false;

		} else {

			if (Level.fieldOfView[npc.pos] && getCloser( npc.pos )) {

				return true;

			} else {
				ready();
				return false;
			}

		}
	}

    private boolean actDiscuss( HeroAction.Discuss action ) {

        ColdGirl coldGirl = action.coldGirl;

        if (Level.adjacent( pos, coldGirl.pos )) {

            ready();
            sprite.turnTo( pos, coldGirl.pos );
            coldGirl.discuss();
            return false;

        } else {

            if (Level.fieldOfView[coldGirl.pos] && getCloser( coldGirl.pos )) {

                return true;

            } else {
                ready();
                return false;
            }

        }
    }

	private boolean actBuy( HeroAction.Buy action ) {
		int dst = action.dst;
		if (pos == dst || Level.adjacent( pos, dst )) {

			ready();

			Heap heap = Dungeon.level.heaps.get( dst );
			if (heap != null && heap.type == Type.FOR_SALE && heap.size() == 1) {
				GameScene.show( new WndTradeItem( heap, true ) );
			}

			return false;

		} else if (getCloser( dst )) {

			return true;

		} else {
			ready();
			return false;
		}
	}

	private boolean actCook( HeroAction.Cook action ) {
		int dst = action.dst;
		if (Dungeon.visible[dst]) {

			ready();
			AlchemyPot.operate( this, dst );
			return false;

		} else if (getCloser( dst )) {

			return true;

		} else {
			ready();
			return false;
		}
	}

	private boolean actPickUp( HeroAction.PickUp action ) {
		int dst = action.dst;
		if (pos == dst) {

			Heap heap = Dungeon.level.heaps.get( pos );
			if (heap != null) {
                Item remains = JourneyRun.remains(heap);
				Item item = remains == null ? heap.pickUp() : remains;
				if (item.doPickUp( this )) {
                    if (remains != null) {
                        heap.items.remove(item);
                        if (heap.isEmpty()) heap.destroy();
                        else if (heap.sprite != null) heap.sprite.view(heap.image(), heap.glowing());
                    }

					if (item instanceof Dewdrop) {

					} else {
						boolean important =
							((item instanceof ScrollOfUpgrade || item instanceof ScrollOfEnchantment) && ((Scroll)item).isKnown()) ||
							((item instanceof PotionOfStrength || item instanceof PotionOfMight) && ((Potion)item).isKnown());
						if (important) {
							GLog.p(Hero.class, "you_now_have", Message.itemName(item));
						} else {
							GLog.i(Hero.class, "you_now_have", Message.itemName(item));
						}
					}

					if (!heap.isEmpty()) {
						GLog.i(TXT_SOMETHING_ELSE);
					}
					curAction = null;
				} else {
					if (remains == null) Dungeon.level.drop( item, pos ).sprite.drop();
					ready();
				}
			} else {
				ready();
			}

			return false;

		} else if (getCloser( dst )) {

			return true;

		} else {
			ready();
			return false;
		}
	}

	private boolean actOpenChest( HeroAction.OpenChest action ) {
		int dst = action.dst;
		if (Level.adjacent( pos, dst ) || pos == dst) {

			Heap heap = Dungeon.level.heaps.get( dst );
			if (heap != null && (heap.type != Type.HEAP && heap.type != Type.FOR_SALE)) {
                if (JourneyRun.isCache(heap) && JourneyRun.guardsRemaining() > 0) {
                    ready();
                    GameScene.show(new WndMessage(Message.key("journey.guards_blocked")));
                    return false;
                }

				theKey = null;

				if (heap.type == Type.LOCKED_CHEST || heap.type == Type.CRYSTAL_CHEST) {

					theKey = belongings.getKey( GoldenKey.class, Dungeon.levelKey() );

					if (theKey == null) {
						GLog.w(Hero.class, "locked_chest");
						ready();
						return false;
					}
				}

				switch (heap.type) {
				case TOMB:
					Sample.INSTANCE.play( Assets.SND_TOMB );
					Camera.main.shake( 1, 0.5f );
					break;
				case SKELETON:
					break;
				default:
					Sample.INSTANCE.play( Assets.SND_UNLOCK );
				}

				spend( Key.TIME_TO_UNLOCK );
				sprite.operate( dst );

			} else {
				ready();
			}

			return false;

		} else if (getCloser( dst )) {

			return true;

		} else {
			ready();
			return false;
		}
	}

	private boolean actUnlock( HeroAction.Unlock action ) {
		int doorCell = action.dst;
		if (Level.adjacent( pos, doorCell )) {

			theKey = null;
			int door = Dungeon.level.map[doorCell];
			if (door == Terrain.LOCKED_DOOR && Dungeon.level instanceof DailyHoardLevel
					&& doorCell == ((DailyHoardLevel)Dungeon.level).vaultDoor) {
				ready();
				((DailyHoardLevel)Dungeon.level).interactVault(this);
				return false;
			}
			if (door == Terrain.LOCKED_DOOR && Dungeon.level instanceof DailyOutpostLevel
					&& ((DailyOutpostLevel)Dungeon.level).isCellDoor(doorCell)) {
				ready();
				((DailyOutpostLevel)Dungeon.level).interactRescue(this, doorCell);
				return false;
			}
			if (door == Terrain.LOCKED_DOOR && Dungeon.level instanceof DailyMineLevel
					&& ((DailyMineLevel)Dungeon.level).isMinerDoor(doorCell)) {
				ready();
				((DailyMineLevel)Dungeon.level).interactRescue(this, doorCell);
				return false;
			}
			if (door == Terrain.LOCKED_DOOR && Dungeon.level instanceof DailyLevel
					&& doorCell == ((DailyLevel)Dungeon.level).rescueDoor) {
				ready();
				((DailyLevel)Dungeon.level).interactRescue(this);
				return false;
			}
			if (door == Terrain.LOCKED_DOOR && Dungeon.level instanceof DailyLevel
					&& doorCell == ((DailyLevel)Dungeon.level).bossEntrance) {
				GLog.w(Message.local(((DailyLevel)Dungeon.level).doorDescription(doorCell)));
				ready();
				return false;
			}

			if (door == Terrain.LOCKED_DOOR) {

				theKey = belongings.getKey( IronKey.class, Dungeon.levelKey() );

			} else if (door == Terrain.LOCKED_EXIT) {

				theKey = belongings.getKey( SkeletonKey.class, Dungeon.levelKey() );

			}

			if (theKey != null) {

				spend( Key.TIME_TO_UNLOCK );
				sprite.operate( doorCell );

				Sample.INSTANCE.play( Assets.SND_UNLOCK );

			} else {
				GLog.w(Hero.class, "locked_door");
				ready();
			}

			return false;

		} else if (getCloser( doorCell )) {

			return true;

		} else {
			ready();
			return false;
		}
	}

	protected boolean actDescend( HeroAction.Descend action ) {
		int stairs = action.dst;
		if (pos == stairs && pos == Dungeon.level.exit) {
            if (JourneyRun.active()) {
                if (!JourneyRun.descend()) {
                    ready();
                    GameScene.show(new WndMessage(Message.key(JourneyRun.objectiveExitHint())));
                }
                return false;
            }
            if (TutorialRun.active()) {
                ready();
                TutorialRun.update();
                return false;
            }
			if (Dungeon.level instanceof DailyAdventureLevel) {
				ready();
				((DailyAdventureLevel)Dungeon.level).depart(this);
				return false;
			}
			if (Dungeon.level instanceof DailyHoardLevel) {
				ready();
				((DailyHoardLevel)Dungeon.level).depart(this);
				return false;
			}
			if (Dungeon.level instanceof DailyHuntLevel) {
				ready();
				((DailyHuntLevel)Dungeon.level).depart(this);
				return false;
			}

			curAction = null;

			Hunger hunger = buff( Hunger.class );
			if (hunger != null && !hunger.isStarving()) {
				hunger.satisfy( -Hunger.STARVING / 10 );
			}

			InterlevelScene.mode = InterlevelScene.Mode.DESCEND;
			Game.switchScene( InterlevelScene.class );

			return false;

		} else if (getCloser( stairs )) {

			return true;

		} else {
			ready();
			return false;
		}
	}

    protected boolean actStorage( HeroAction.Storage action ) {
        int stairs = action.dst;
        if (pos == stairs && pos == Dungeon.level.storage) {

            GameScene.show( new WndStorage(storage, null, WndStorage.Mode.ALL, null ) );
            ready();
            return false;

        } else if (getCloser( stairs )) {

            return true;

        } else {
            ready();
            return false;
        }
    }

	protected boolean actAscend( HeroAction.Ascend action ) {
		int stairs = action.dst;
		if (pos == stairs && (pos == Dungeon.level.entrance || JourneyRun.recovering() && pos == JourneyRun.entrance())) {
            if (JourneyRun.active()) {
                if (!JourneyRun.ascend()) {
                    ready();
                    GameScene.show(new WndMessage(Message.key("journey.entrance_hint")));
                }
                return false;
            }
			if (Dungeon.level instanceof DailyAdventureLevel) {
				ready();
				((DailyAdventureLevel)Dungeon.level).depart(this);
				return false;
			}
			if (Dungeon.level instanceof DailyHoardLevel) {
				ready();
				GameScene.show(new WndMessage(Messages.get("daily.hoard_entrance_desc")));
				return false;
			}
			if (Dungeon.level instanceof DailyOutpostLevel) {
				ready();
				GameScene.show(new WndMessage(Messages.get("daily.outpost_entrance_desc")));
				return false;
			}
			if (Dungeon.level instanceof DailySealLevel) {
				ready();
				GameScene.show(new WndMessage(Messages.get("daily.seal_entrance_desc")));
				return false;
			}
			if (Dungeon.level instanceof DailyHuntLevel) {
				ready();
				GameScene.show(new WndMessage(Messages.get("daily.hunt_entrance_desc")));
				return false;
			}
			if (Dungeon.level instanceof DailyMineLevel) {
				ready();
				((DailyMineLevel)Dungeon.level).depart(this);
				return false;
			}

			if (Dungeon.depth == 1) {

				if (belongings.getItem( Amulet.class ) == null) {
					GameScene.show( new WndMessage(Message.key(Hero.class,  "leave" )) );
					ready();
				} else {
					Dungeon.win( ResultDescriptions.WIN );
					Dungeon.deleteGame( Dungeon.hero.heroClass, true );
					if (PartySession.network()) PartySession.finishRun(true);
                    else Game.switchScene( SurfaceScene.class );
				}

			} else {

				curAction = null;

				Hunger hunger = buff( Hunger.class );
				if (hunger != null && !hunger.isStarving()) {
					hunger.satisfy( -Hunger.STARVING / 10 );
				}

				InterlevelScene.mode = InterlevelScene.Mode.ASCEND;
				Game.switchScene( InterlevelScene.class );
			}

			return false;

		} else if (getCloser( stairs )) {

			return true;

		} else {
			ready();
			return false;
		}
	}

	protected boolean actAttack( HeroAction.Attack action ) {

		enemy = action.target;
		if (LocalCoop.active() && (enemy == null || !enemy.isAlive() || LocalCoop.contains(enemy))) {
			ready();
			return false;
		}

		if (Level.adjacent( pos, enemy.pos ) && enemy.isAlive() && !isCharmedBy( enemy )) {
			if (talents() != null && talents().useAttackSkill(enemy)) return false;

            boolean doubleAttack = false;
            KindOfWeapon wep = rangedWeapon != null ? rangedWeapon : belongings.weapon;
            if (wep != null) {

                if (wep instanceof MeleeWeapon) {
                    if (skillTree.doubleStab())
                    {
                        doubleAttack = true;
                    }
                }
            }
            spend( attackDelay() );

            if(!doubleAttack)
            {
                sprite.attack( enemy.pos );

            }
            else
                sprite.attack( enemy.pos, new Callback(){
                    @Override
                    public void call() {
                        onAttackCompleteKeepAction();
                    }});

			return false;

		} else {

			if (Level.fieldOfView[enemy.pos] && getCloser( enemy.pos )) {

				return true;

			} else {
				ready();
				return false;
			}

		}
	}

	public void rest( boolean tillHealthy ) {
        if (!TutorialRun.valid(this)) return;
		if (PartySession.input(this, "rest", tillHealthy ? 1 : 0)) return;
		if (LocalCoop.defer(this, () -> rest(tillHealthy))) return;
        TutorialRun.waited(this);
		spendAndNext( TIME_TO_REST );
		if (!tillHealthy) {
			sprite.showStatus( CharSprite.DEFAULT, Message.key(Hero.class, "wait") );
		}
		restoreHealth = tillHealthy;
	}

	@Override
	public int attackProc( Char enemy, int damage ) {
		KindOfWeapon wep = rangedWeapon != null ? rangedWeapon : belongings.weapon;
		if (wep != null) {

            if(wep instanceof MeleeWeapon)
            {
                Stab.show(this, enemy, wep);
            }

			wep.proc( this, enemy, damage );
			if (wep instanceof GlacierCleaver) damage = ((GlacierCleaver)wep).strike(enemy, damage);

			switch (subClass) {
			case GLADIATOR:
			case MARSHAL:
				if (wep instanceof MeleeWeapon) {
					damage += Buff.affect( this, Combo.class ).hit( enemy, damage );
				}
				break;
			case BATTLEMAGE:
			case SPIRIT_BINDER:
				if (wep instanceof Wand) {
					Wand wand = (Wand)wep;
					if (talents() == null || !talents().chargedStrikeActive()) {
						if (wand.curCharges >= wand.maxCharges) {
							wand.use();
						} else if (damage > 0) {
							wand.curCharges++;
							wand.updateQuickslot();
							ScrollOfRecharging.charge(this);
						}
					}
					damage += wand.curCharges;
				}
			case SNIPER:
				if (rangedWeapon != null) {
					Buff.prolong( this, SnipersMark.class, attackDelay() * 1.1f ).object = enemy.id();
				}
				break;
			default:
			}
		}

        if(!(Bestiary.isBoss(enemy)) && rangedWeapon == null && (heroSkills.active2.knocksBack() || skillTree.canKnockBack()))
        {
            for (int i=0; i < Level.NEIGHBOURS8.length; i++) {
                int ofs = Level.NEIGHBOURS8[i];
                if (pos - enemy.pos  == ofs) {
                    int newPos = enemy.pos - ofs;
                    if ((Level.passable[newPos] || Level.avoid[newPos]) && Actor.findChar( newPos ) == null) {

                        Actor.addDelayed( new Pushing( enemy, enemy.pos, newPos ), -1 );

                        enemy.pos = newPos;

                        if (enemy instanceof Mob) {
                            Dungeon.level.mobPress( (Mob)enemy );
                        } else {
                            Dungeon.level.press( newPos, enemy );
                        }

                    }
                    break;
                }
            }
        }

        if(!(Bestiary.isBoss(enemy)) && rangedWeapon != null && rangedWeapon instanceof Arrow && enemy instanceof Mob && !(enemy instanceof NPC) && skillTree.rangedSleep())
        {
            Buff.affect(enemy, Sleep.class);
            return -1;
        }

		if(!(Bestiary.isBoss(enemy)) && rangedWeapon != null && rangedWeapon instanceof Arrow && enemy instanceof Mob && !(enemy instanceof NPC) && skillTree.rangedSlow())
		{
			Buff.affect(enemy, Slow.class);
		}

        damage *= Dungeon.currentDifficulty.mobDefenceModifier();
		if (talents() != null) damage = talents().attack(enemy, damage, rangedWeapon != null);

		return damage;
	}

	@Override
	public int defenseProc( Char enemy, int damage ) {
		if (LocalCoop.contains(this) && Dungeon.hero != this) {
			final int incoming = damage;
			return LocalCoop.withHero(this, () -> defenseProc(enemy, incoming));
		}

		if (talents() != null) damage = talents().meleeDefense(enemy, damage);
		RingOfThorns.Thorns thorns = buff( RingOfThorns.Thorns.class );
		if (thorns != null) {
			int dmg = Random.IntRange( 0, damage );
			if (dmg > 0) {
				enemy.damage( dmg, thorns );
			}
		}

		Earthroot.Armor armor = buff( Earthroot.Armor.class );
		if (armor != null) {
			damage = armor.absorb( damage );
		}

		if (belongings.armor != null) {
			damage = belongings.armor.proc( enemy, this, damage );
		}

		return damage;
	}

	public boolean dodgeWithArmor(Char attacker) {
		return belongings.armor != null && belongings.armor.prefix != null
				&& belongings.armor.prefix.dodge(attacker, this);
	}

	@Override
	public void damage( int dmg, Object src ) {
        if (!TutorialRun.valid(this)) return;
		if (LocalCoop.contains(this) && Dungeon.hero != this) {
			final int incoming = dmg;
			LocalCoop.withHero(this, () -> damage(incoming, src));
			return;
		}
		Char attacker = takeDamageAttacker();
        if (src instanceof Poison && talents() != null) dmg = dmg * (100 - Math.min(60,
                talents().bonus(Talent.Effect.POISON_RESISTANCE))) / 100;
		restoreHealth = false;

		if(src == null || !(src instanceof Hunger)){
			dmg *= skillTree.getDamageReductionModifier();

			int absorbed = skillTree.SpiritArmorAbsorb(dmg);
			dmg -= absorbed;
			if (absorbed > 0 && sprite != null) sprite.showAbsorbed(absorbed);
		}

		ArmorPrefix prefix = belongings.armor != null ? belongings.armor.prefix : null;
		if (prefix != null) dmg = prefix.reduceDamage(attacker, this, dmg);
		int health = HP;
		super.damage( dmg, src );
		if (HP < health) interrupt();
		if (prefix != null && isAlive() && HP < health) prefix.afterHit(attacker, this);

		StatusPane.takingDamage = Math.max(0, StatusPane.takingDamage + health - HP);

		if ((subClass == HeroSubClass.BERSERKER || subClass == HeroSubClass.EXECUTIONER) && 0 < HP && HP <= HT * Fury.LEVEL) {
			Buff.affect( this, Fury.class );
		}
	}

	private void checkVisibleMobs() {
		ArrayList<Mob> visible = new ArrayList<Mob>();

		boolean newMob = false;

		for (Mob m : Dungeon.level.mobs) {
			if (Level.fieldOfView[ m.pos ] && m.hostile) {
				visible.add( m );
				if (!visibleEnemies.contains( m )) {
					newMob = true;
				}
			}
		}

		if (newMob) {
			interrupt(PartySession.StopReason.ENEMY);
			restoreHealth = false;
		}

		visibleEnemies = visible;
	}

	public int visibleEnemies() {
		return visibleEnemies.size();
	}

	public void restorePartyVisibleEnemies(int[] actorIds) {
		visibleEnemies.clear();
		for (int id : actorIds) {
			Actor actor = Actor.findById(id);
			if (actor instanceof Mob) visibleEnemies.add((Mob)actor);
		}
	}

	public Mob visibleEnemy( int index ) {
		return visibleEnemies.get( index % visibleEnemies.size() );
	}

	public int followStep() {
		Hero leader = LocalCoop.partner(this);
		if (leader == null || !leader.isAlive()) return -1;
		if (Level.adjacent(pos, leader.pos)) return pos;
		boolean[] passable = new boolean[Level.LENGTH];
		for (int i = 0; i < passable.length; i++) {
			passable[i] = Level.passable[i] && !Level.avoid[i] && !Level.pit[i]
					&& (Dungeon.level.visited[i] || Dungeon.level.mapped[i]);
		}
		int step = Dungeon.findPath(this, pos, leader.pos, passable, Dungeon.visible);
		return step != -1 && Actor.findChar(step) == null && !Level.avoid[step] && !Level.pit[step] ? step : -1;
	}

	protected boolean getCloser( final int target ) {

		if (rooted) {
			Camera.main.shake( 1, 1f );
			return false;
		}

		int step = -1;

		if (Level.adjacent( pos, target )) {

			if (Actor.findChar( target ) == null) {
				if (Level.pit[target] && !flying && !Chasm.jumpConfirmed) {
					Chasm.heroJump( this );
					interrupt();
					return false;
				}
				if (Level.passable[target] || Level.avoid[target]) {
					step = target;
				}
			}

		} else {

			int len = Level.LENGTH;
			boolean[] p = Level.passable;
			boolean[] v = Dungeon.level.visited;
			boolean[] m = Dungeon.level.mapped;
			boolean[] passable = new boolean[len];
			for (int i=0; i < len; i++) {
				passable[i] = p[i] && (v[i] || m[i]);
			}

			step = Dungeon.findPath( this, pos, target, passable, Level.fieldOfView );
		}

		if (LocalCoop.following(this) && step != -1
				&& (Actor.findChar(step) != null || Level.avoid[step] || Level.pit[step])) return false;
		if (step != -1) {

			int oldPos = pos;
			move( step );
			sprite.move( oldPos, pos );
			spend( 1 / speed() );

			return true;

		} else {

			return false;

		}

	}

	public boolean handle( int cell ) {
        return handle(cell, false);
    }

    private boolean handle(int cell, boolean confirmed) {
        if (!TutorialRun.valid(this)) return false;
		if (!isAlive()) return false;
		if (PartySession.input(this, "move", cell)) return false;

		if (cell == -1) {
			return false;
		}
		LocalCoop.updateFollowing(this);
		boolean wasFollowing = LocalCoop.following(this);
		LocalCoop.pauseFollowing(this);

		Char ch;
		Heap heap;

		if (Dungeon.level.map[cell] == Terrain.ALCHEMY && cell != pos) {

			curAction = new HeroAction.Cook( cell );

		} else if (Level.fieldOfView[cell] && (ch = Actor.findChar( cell )) instanceof Mob) {

			if (ch instanceof NPC) {
				curAction = new HeroAction.Interact( (NPC)ch );
			} else if (ch instanceof ColdGirl && ((((ColdGirl.ColdGirlAI)((ColdGirl) ch).state).aiStatus == ColdGirl.PASSIVE) || (((ColdGirl.ColdGirlAI)((ColdGirl) ch).state).aiStatus == ColdGirl.DONE_MODE))) {
                curAction = new HeroAction.Discuss( (ColdGirl)ch );
            } else {
                curAction = new HeroAction.Attack( ch );
            }

		} else if (Level.fieldOfView[cell] && (heap = Dungeon.level.heaps.get( cell )) != null
                && (heap.type != Heap.Type.HIDDEN || JourneyRun.remains(heap) != null)) {

            if (JourneyRun.remains(heap) != null) curAction = new HeroAction.PickUp(cell);
			else switch (heap.type) {
			case HEAP:
				curAction = new HeroAction.PickUp( cell );
				break;
			case FOR_SALE:
				curAction = heap.size() == 1 && heap.peek().price() > 0 ?
					new HeroAction.Buy( cell ) :
					new HeroAction.PickUp( cell );
				break;
			default:
				curAction = new HeroAction.OpenChest( cell );
			}

		} else if (Dungeon.level.map[cell] == Terrain.LOCKED_DOOR || Dungeon.level.map[cell] == Terrain.LOCKED_EXIT) {

			curAction = new HeroAction.Unlock( cell );

		} else if (cell == Dungeon.level.exit) {

			curAction = new HeroAction.Descend( cell );

		} else if (cell == Dungeon.level.entrance && Dungeon.level.map[cell] == Terrain.ENTRANCE
                || JourneyRun.recovering() && cell == JourneyRun.entrance()) {

			curAction = new HeroAction.Ascend( cell );

		} else if (cell == Dungeon.level.storage) {

            curAction = new HeroAction.Storage( cell );

        }else  {
			if (!confirmed && (PartySession.remoteContext() || Presentation.confirmCombatMovement())
					&& cell != pos && !Level.adjacent(pos, cell) && hasAdjacentEnemy()) {
				confirmMove(cell);
				return false;
			}

			curAction = new HeroAction.Move( cell );
			lastAction = null;
			if (wasFollowing) LocalCoop.stopFollowing(this);

		}

		if (LocalCoop.contains(this)) {
			LocalCoop.cancelCommand(this);
			if (curAction instanceof HeroAction.Storage && pos == cell) {
				return actStorage((HeroAction.Storage)curAction);
			}
			ready = false;
			next();
			return false;
		}
		return act();
	}

    private boolean hasAdjacentEnemy() {
        for (Mob mob : Dungeon.level.mobs) {
            if (mob.hostile && mob.isAlive() && Level.fieldOfView[mob.pos] && Level.adjacent(pos, mob.pos)) return true;
        }
        return false;
    }

    private void confirmMove(final int cell) {
        final Level level = Dungeon.level;
        final int from = pos;
        GameScene.show(new WndOptions(Message.key(Hero.class, "move_title"), Message.key(Hero.class, "move_warning"),
                Message.key(Hero.class, "move_confirm"), Message.key(Hero.class, "move_cancel")) {
            @Override
            protected void onSelect(int index) {
                if (index != 0 || Dungeon.level != level || pos != from || !isAlive()
                        || !TutorialRun.valid(Hero.this)
                        || Dungeon.hero != Hero.this && !LocalCoop.contains(Hero.this)) return;
                LocalCoop.withHero(Hero.this, () -> {
                    if (handle(cell, true)) next();
                });
            }
        });
    }

    public void startAtLevel(int level) {
        if (lvl != 1 || level < 1 || level > 30) throw new IllegalArgumentException("Invalid starting level");
        attackSkill += level - 1;
        defenseSkill += level - 1;
        lvl = level;
        updateAwareness();
    }

	public void earnExp( int exp ) {
		if (LocalCoop.contains(this) && Dungeon.hero != this) {
			LocalCoop.withHero(this, () -> earnExp(exp));
			return;
		}
		if (JourneyRun.shareExperience(this, exp)) return;
		gainExperience(exp, true);
	}

	public void gainExperience(int exp, boolean feedback) {
		int levelCap = JourneyRun.levelCap();
		if (JourneyRun.active()) this.exp = (int)Math.min(Integer.MAX_VALUE, (long)this.exp + exp);
		else this.exp += exp;

		boolean levelUp = false;
		while (lvl < levelCap && this.exp >= maxExp()) {
			this.exp -= maxExp();
			lvl++;

			HT += 5 - Dungeon.currentDifficulty.difficultyHPLevelPenalty();
			HP += 5 - Dungeon.currentDifficulty.difficultyHPLevelPenalty();
            MP += 5;
            MMP += 5;
            Skill.availableSkill += 1;
            if (feedback) GLog.p("custom.generated.entry_gained_1_skill_point_33d2cd1256");
			attackSkill++;
			defenseSkill++;

			if (lvl < 10) {
				updateAwareness();
			}

			levelUp = true;
		}
		if (lvl >= levelCap) this.exp = 0;

		if (levelUp && feedback) {

			GLog.p(Hero.class, "new_level");
			if (sprite != null) sprite.showStatus( CharSprite.POSITIVE, Message.key(Hero.class, "level_up") );
			Sample.INSTANCE.play( Assets.SND_LEVELUP );

            if(hiredMerc != null)
            {
                hiredMerc.level();
            }

			Badges.validateLevelReached();
		}

		if (feedback && (subClass == HeroSubClass.WARLOCK || subClass == HeroSubClass.LICH)) {

			int value = Math.min( HT - HP, 1 + (Dungeon.depth - 1) / 5 );
			if (value > 0) {
				HP += value;
				showRecovery(value, false);
				sprite.emitter().burst( Speck.factory( Speck.HEALING ), 1 );
			}

			Hunger hunger = buff(Hunger.class);
			if (hunger != null) hunger.satisfy(10);
		}
	}

	public int maxExp() {
		return 5 + lvl * 5;
	}

	void updateAwareness() {
		awareness = (float)(1 - Math.pow(
			(heroClass == HeroClass.ROGUE ? 0.85 : 0.90),
			(1 + Math.min( lvl,  9 )) * 0.5
		));
	}

	public boolean isStarving() {
		try {
			return ((Hunger) buff(Hunger.class)).isStarving();
		}
		catch (Exception ex) {
			return false;
		}
	}

	@Override
	public void add( Buff buff ) {
		super.add( buff );

		if (sprite != null) {
			if (buff instanceof Burning) {
				GLog.w( Burning.class, "heromsg" );
				interrupt();
			} else if (buff instanceof Paralysis) {
				GLog.w( Paralysis.class, "heromsg" );
				interrupt();
			} else if (buff instanceof Poison) {
				GLog.w( Poison.class, "heromsg" );
				interrupt();
			} else if (buff instanceof Ooze) {
				GLog.w( Ooze.class, "heromsg" );
			} else if (buff instanceof Roots) {
				GLog.w( Roots.class, "heromsg" );
			} else if (buff instanceof Weakness) {
				GLog.w( Weakness.class, "heromsg" );
			} else if (buff instanceof Blindness) {
				GLog.w( Blindness.class, "heromsg" );
			} else if (buff instanceof Fury) {
				GLog.w( Fury.class, "heromsg" );
				sprite.showStatus( CharSprite.POSITIVE, Message.key(Fury.class, "name") );
			} else if (buff instanceof Charm) {
				GLog.w( Charm.class, "heromsg" );
			}  else if (buff instanceof Cripple) {
				GLog.w( Cripple.class, "heromsg" );
			} else if (buff instanceof Bleeding) {
				GLog.w( Bleeding.class, "heromsg" );
			} else if (buff instanceof Vertigo) {
				interrupt();
			}

			else if (buff instanceof Light) {
				sprite.add( CharSprite.State.ILLUMINATED );
			}
		}

		BuffIndicator.refreshHero();
	}

	@Override
	public void remove( Buff buff ) {
		super.remove( buff );

		if (buff instanceof Light) {
			sprite.remove( CharSprite.State.ILLUMINATED );
		}

		BuffIndicator.refreshHero();
	}

	@Override
	public int stealth() {
		int stealth = super.stealth();
		for (Buff buff : buffs( RingOfShadows.Shadows.class )) {
			stealth += ((RingOfShadows.Shadows)buff).level;
		}

		stealth = (int)Math.min(Integer.MAX_VALUE, (long)stealth + skillTree.getStealthBonus() + essenceBonus(Essence.Type.SHADE));
		return stealth;
	}

	@Override
	public void die( Object cause  ) {
        lastAction = null;
        if (tutorial) {
            if (TutorialRun.valid(this)) TutorialRun.died(this);
            return;
        }
		if (LocalCoop.contains(this) && Dungeon.hero != this) {
			LocalCoop.withHero(this, () -> die(cause));
			return;
		}

		curAction = null;

		DewVial.autoDrink( this );
		if (isAlive()) {
			new Flare( 8, 32 ).color( 0xFFFF66, true ).show( sprite, 2f ) ;
			return;
		}

		Actor.fixTime();

		if (skillTree != null && skillTree.canMasterOfDeathRevive()) {
			skillTree.triggerMasterOfDeathCooldown();
			HP = HT;
			MP = MMP;
			if (sprite != null) {
				sprite.idle();
			}
			Sample.INSTANCE.play( Assets.SND_TELEPORT );
			spendAndNext( TICK );
			live();
			Dungeon.observe();
			return;
		}

		super.die( cause );

        if (JourneyRun.active()) {
            reallyDie(cause);
            return;
        }

		Ankh ankh = (Ankh)belongings.getItem( Ankh.class );
		if (ankh == null) {

			reallyDie( cause );

		} else {

            if(Dungeon.depth == ColdGirl.FROST_DEPTH)
            {
                GLog.n("custom.generated.entry_the_girl_saps_away_the_power_of_your_ankh_no_com_6f14603b91");
                reallyDie( cause );
            }
            else {
                Dungeon.deleteGame(Dungeon.hero.heroClass, false);
                GameScene.show(new WndResurrect(ankh, cause));
            }

		}
	}

	public static void reallyDie( Object cause ) {
        if (JourneyRun.active()) {
            JourneyRun.died();
            return;
        }
        if (TutorialRun.active()) {
            TutorialRun.died(Dungeon.hero);
            return;
        }
        if (DailyRun.active()) {
            DailyRun.finish(false);
            return;
        }
		if (LocalCoop.active()) {
			Hero fallen = Dungeon.hero;
			fallen.interrupt();
			fallen.ready = false;
			fallen.next();
			PartySession.heroDied(fallen);
			if (LocalCoop.alive()) {
				LocalCoop.select(LocalCoop.partner(fallen));
			} else {
				GameScene.gameOver();
			}
			return;
		}

		int length = Level.LENGTH;
		int[] map = Dungeon.level.map;
		boolean[] visited = Dungeon.level.visited;
		boolean[] discoverable = Level.discoverable;

		for (int i=0; i < length; i++) {

			int terr = map[i];

			if (discoverable[i]) {

				visited[i] = true;
				if ((Terrain.flags[terr] & Terrain.SECRET) != 0) {
					Level.set( i, Terrain.discover( terr ) );
					GameScene.updateMap( i );
				}
			}
		}

		Bones.leave();

		Dungeon.observe();

		Dungeon.hero.belongings.identify();

		int pos = Dungeon.hero.pos;

		ArrayList<Integer> passable = new ArrayList<Integer>();
		for (Integer ofs : Level.NEIGHBOURS8) {
			int cell = pos + ofs;
			if ((Level.passable[cell] || Level.avoid[cell]) && Dungeon.level.heaps.get( cell ) == null) {
				passable.add( cell );
			}
		}
		Collections.shuffle( passable );

		ArrayList<Item> items = new ArrayList<Item>( Dungeon.hero.belongings.backpack.items );
		for (Integer cell : passable) {
			if (items.isEmpty()) {
				break;
			}

			Item item = Random.element( items );
			item.droppedOnDeath = true;
			Dungeon.level.drop( item, cell ).sprite.drop( pos );
			items.remove( item );
		}

		GameScene.gameOver();

		if (cause instanceof Hero.Doom) {
			((Hero.Doom)cause).onDeath();
		}

		Dungeon.deleteGame( Dungeon.hero.heroClass, true );
	}

	@Override
	public void move( int step ) {
        if (!TutorialRun.valid(this)) return;
        int previousPosition = pos;
        JourneyRun.rememberPosition(previousPosition);
        if (talents() != null && step != pos) talents().moved();
		super.move( step );

		if (!flying) {

			if (Level.water[pos]) {
				Sample.INSTANCE.play( Assets.SND_WATER, 1, 1, Random.Float( 0.8f, 1.25f ) );
			} else {
				Sample.INSTANCE.play( Assets.SND_STEP );
			}
			Dungeon.level.press( pos, this );
		}
        TutorialRun.moved(this, previousPosition);
	}

	@Override
	public void onMotionComplete() {
        if (!TutorialRun.valid(this)) return;
		if (LocalCoop.contains(this) && Dungeon.hero != this) {
			LocalCoop.withHero(this, this::onMotionComplete);
			return;
		}
		Dungeon.observe();
		search(false);
		if (LocalCoop.contains(this) && curAction instanceof HeroAction.Storage
				&& pos == Dungeon.level.storage) {
			actStorage((HeroAction.Storage)curAction);
		}

		super.onMotionComplete();
	}

    public void onAttackCompleteKeepAction() {
        if (!TutorialRun.valid(this)) return;
        if (LocalCoop.contains(this) && Dungeon.hero != this) {
            LocalCoop.withHero(this, this::onAttackCompleteKeepAction);
            return;
        }

        AttackIndicator.target( enemy );

        attack( enemy );

        if(enemy.HP > 0)
        {
            sprite.attack(enemy.pos);

        }
        else
        {
            curAction = null;
            super.onAttackComplete();
        }

    }

	@Override
	public void onAttackComplete() {
        if (!TutorialRun.valid(this)) return;
		if (LocalCoop.contains(this) && Dungeon.hero != this) {
			LocalCoop.withHero(this, this::onAttackComplete);
			return;
		}

		AttackIndicator.target( enemy );

		attack( enemy );
		curAction = null;

		Invisibility.dispel();

		super.onAttackComplete();
	}

	@Override
	public void onOperateComplete() {
        if (!TutorialRun.valid(this)) return;
		if (LocalCoop.contains(this) && Dungeon.hero != this) {
			LocalCoop.withHero(this, this::onOperateComplete);
			return;
		}

		if (curAction instanceof HeroAction.Unlock) {

			if (theKey != null) {
				theKey.detach( belongings.backpack );
				theKey = null;
			}

			int doorCell = ((HeroAction.Unlock)curAction).dst;
			int door = Dungeon.level.map[doorCell];

			Level.set( doorCell, door == Terrain.LOCKED_DOOR ? Terrain.DOOR : Terrain.UNLOCKED_EXIT );
			GameScene.updateMap( doorCell );

		} else if (curAction instanceof HeroAction.OpenChest) {

			if (theKey != null) {
				theKey.detach( belongings.backpack );
				theKey = null;
			}

			Heap heap = Dungeon.level.heaps.get( ((HeroAction.OpenChest)curAction).dst );
			if (heap.type == Type.SKELETON) {
				Sample.INSTANCE.play( Assets.SND_BONES );
			}
			heap.open( this );
		}
		curAction = null;

		super.onOperateComplete();
	}

	public boolean search( boolean intentional ) {
		if (intentional && PartySession.input(this, "search", 0)) return false;
		if (intentional && LocalCoop.defer(this, () -> search(true))) return false;

		boolean smthFound = false;

		int positive = 0;
		int negative = 0;
		for (Buff buff : buffs( RingOfDetection.Detection.class )) {
			int bonus = ((RingOfDetection.Detection)buff).level;
			if (bonus > positive) {
				positive = bonus;
			} else if (bonus < 0) {
				negative += bonus;
			}
		}
		int distance = 1 + positive + negative;

		float level = intentional ? (2 * awareness - awareness * awareness) : awareness;
		if (distance <= 0) {
			level /= 2 - distance;
			distance = 1;
		}

		int cx = pos % Level.WIDTH;
		int cy = pos / Level.WIDTH;
		int ax = cx - distance;
		if (ax < 0) {
			ax = 0;
		}
		int bx = cx + distance;
		if (bx >= Level.WIDTH) {
			bx = Level.WIDTH - 1;
		}
		int ay = cy - distance;
		if (ay < 0) {
			ay = 0;
		}
		int by = cy + distance;
		if (by >= Level.HEIGHT) {
			by = Level.HEIGHT - 1;
		}

		for (int y = ay; y <= by; y++) {
			for (int x = ax, p = ax + y * Level.WIDTH; x <= bx; x++, p++) {

				if (Dungeon.visible[p]) {

					if (intentional) {
						sprite.parent.addToBack( new CheckedCell( p ) );
					}

					if (Level.secret[p] && ((intentional || Random.Float() < level)
					|| Dungeon.currentDifficulty.noSecrets())) {

						int oldValue = Dungeon.level.map[p];

						GameScene.discoverTile( p, oldValue );

						Level.set( p, Terrain.discover( oldValue ) );

						GameScene.updateMap( p );

						ScrollOfMagicMapping.discover( p );

						smthFound = true;
					}

					if (intentional) {
						Heap heap = Dungeon.level.heaps.get( p );
						if (heap != null && heap.type == Type.HIDDEN) {
							heap.open( this );
							smthFound = true;
						}
					}
				}
			}
		}

		if (intentional) {
			TutorialRun.searched(this);
			sprite.showStatus( CharSprite.DEFAULT, Message.key(Hero.class, "search") );
			sprite.operate( pos );
			if (smthFound) {
				spendAndNext( Random.Float() < level ? TIME_TO_SEARCH : TIME_TO_SEARCH * 2 );
			} else {
				spendAndNext( TIME_TO_SEARCH );
			}

		}

		if (smthFound) {
			GLog.w(Hero.class, "noticed_smth");
			Sample.INSTANCE.play( Assets.SND_SECRET );
			interrupt();
		}

		return smthFound;
	}

	public ArrayList<Item> resurrect( int resetLevel ) {

		HP = HT;
		exp = 0;

		ArrayList<Item> dropped = belongings.resurrect(resetLevel);
		if (Dungeon.gold > 0) dropped.add(Gold.recovered(Dungeon.gold));
		Dungeon.gold = 0;

		live();
		return dropped;
	}

	@Override
	public HashSet<Class<?>> resistances() {
		RingOfElements.Resistance r = buff( RingOfElements.Resistance.class );
		return r == null ? super.resistances() : r.resistances();
	}

	@Override
	public HashSet<Class<?>> immunities() {
		GasesImmunity buff = buff( GasesImmunity.class );
		return buff == null ? super.immunities() : GasesImmunity.IMMUNITIES;
	}

	@Override
	public void next() {
		super.next();
	}

	public static interface Doom {
		public void onDeath();
	}
}
