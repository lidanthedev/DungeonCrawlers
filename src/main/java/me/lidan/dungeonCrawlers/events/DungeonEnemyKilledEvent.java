package me.lidan.dungeonCrawlers.events;

import me.lidan.dungeonCrawlers.core.difficulty.Difficulty;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.Objects;

/**
 * A dungeon enemy died to a living participant of a progression run. Fake deaths (the Ringmaster's
 * first life) and debug instances never fire it.
 */
public final class DungeonEnemyKilledEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final Player killer;
    private final LivingEntity enemy;
    private final Difficulty difficulty;
    private final boolean boss;
    public DungeonEnemyKilledEvent(Player killer, LivingEntity enemy, Difficulty difficulty, boolean boss) {
        this.killer = Objects.requireNonNull(killer);
        this.enemy = Objects.requireNonNull(enemy);
        this.difficulty = Objects.requireNonNull(difficulty);
        this.boss = boss;
    }
    public Player getKiller() { return killer; }
    public LivingEntity getEnemy() { return enemy; }
    public Difficulty getDifficulty() { return difficulty; }
    public boolean isBoss() { return boss; }
    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
