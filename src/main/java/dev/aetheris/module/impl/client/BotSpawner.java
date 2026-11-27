package dev.aetheris.module.impl.client;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;
import dev.aetheris.bots.SingleplayerBotManager;

public class BotSpawner extends Module {
    public final NumberSetting count = addNumber("count", "Кол-во ботов", 6, 1, 14, 1);
    public final ModeSetting aggression = addMode("aggression", "Режим ботов", "PvP", "PvP", "Passive", "Flee");
    public final BooleanSetting autoRespawnBots = addBoolean("autoRespawnBots", "Авто-возрождение", true);

    public BotSpawner() {
        super("BotSpawner", "Управляет ботами-игроками в мире: количество, агрессия и автореспавн.", Category.CLIENT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        SingleplayerBotManager.tickBots(mc, (int) count.getValue(), aggression.getMode(), autoRespawnBots.getValue());
    }
}
