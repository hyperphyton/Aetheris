package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Velocity extends Module {
    public final NumberSetting horizontal = addNumber("horizontal", "Горизонталь", 0, 0, 100, 5);
    public final NumberSetting vertical = addNumber("vertical", "Вертикаль", 0, 0, 100, 5);

    public Velocity() {
        super("Velocity", "Уменьшает или полностью отключает откидывание от ударов ботов.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        // Handled in ClientConnectionMixin on EntityVelocityUpdateS2CPacket & ExplosionS2CPacket
        // Horizontal scale: " + horizontal.getValue() + "% | Vertical scale: " + vertical.getValue() + "%";
    }
}
