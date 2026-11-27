package dev.aetheris;

import dev.aetheris.bots.SingleplayerBotManager;
import dev.aetheris.config.ConfigManager;
import dev.aetheris.gui.ClickGuiScreen;
import dev.aetheris.hud.HudOverlay;
import dev.aetheris.module.Module;
import dev.aetheris.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class AetherisClient implements ClientModInitializer {
    public static final String NAME = "Aetheris";
    public static final String VERSION = "1.16.5";
    public static final MinecraftClient MC = MinecraftClient.getInstance();
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        ConfigManager.load();
        SingleplayerBotManager.configure(
            6,
            "PvP",
            "Netherite",
            20f,
            true,
            "."
        );

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.aetheris.clickgui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.aetheris"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openGuiKey.wasPressed()) {
                client.openScreen(new ClickGuiScreen());
            }
            if (client.player != null && client.world != null) {
                for (Module m : ModuleManager.getModules()) {
                    if (m.isKeyPressed()) m.toggle();
                    if (m.isEnabled()) m.onTick();
                }
            }
        });

        HudRenderCallback.EVENT.register((matrices, tickDelta) -> {
            HudOverlay.render(matrices);
        });
    }
}
