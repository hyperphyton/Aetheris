package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class XRay extends Module {
    public final NumberSetting opacity = addNumber("opacity", "Прозрачность породы", 0.14, 0.02, 0.45, 0.02);

    public XRay() {
        super("XRay", "Делает камень и землю прозрачными, подсвечивая алмазы, золото и изумруды.", Category.RENDER, GLFW.GLFW_KEY_X, false);
    }

    @Override
    public void onTick() {
        // Block occlusion & ore whitelist handled in BlockOcclusionCacheMixin
    }
    @Override
    public void onEnable() {
        if (mc.worldRenderer != null) mc.worldRenderer.reload();
    }

    @Override
    public void onDisable() {
        if (mc.worldRenderer != null) mc.worldRenderer.reload();
    }
}
