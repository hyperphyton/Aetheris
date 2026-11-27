package dev.aetheris.util;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Matrix4f;
import net.minecraft.util.math.Vec3d;

public class Render3DUtil {
    public static void drawEntityBox(MatrixStack matrices, Entity e, float r, float g, float b, float a) {
        MinecraftClient mc = MinecraftClient.getInstance();
        Vec3d cam = mc.gameRenderer.getCamera().getPos();
        Box box = e.getBoundingBox().offset(-cam.x, -cam.y, -cam.z);

        RenderSystem.disableTexture();
        RenderSystem.disableDepthTest();
        RenderSystem.enableBlend();
        Matrix4f mat = matrices.peek().getModel();
        Tessellator tess = Tessellator.getInstance();
        BufferBuilder buf = tess.getBuffer();
        buf.begin(1, VertexFormats.POSITION_COLOR);
        // Bottom & top edges
        line(buf, mat, box.minX, box.minY, box.minZ, box.maxX, box.minY, box.minZ, r, g, b, a);
        line(buf, mat, box.maxX, box.minY, box.minZ, box.maxX, box.minY, box.maxZ, r, g, b, a);
        line(buf, mat, box.maxX, box.minY, box.maxZ, box.minX, box.minY, box.maxZ, r, g, b, a);
        line(buf, mat, box.minX, box.minY, box.maxZ, box.minX, box.minY, box.minZ, r, g, b, a);
        line(buf, mat, box.minX, box.maxY, box.minZ, box.maxX, box.maxY, box.minZ, r, g, b, a);
        line(buf, mat, box.maxX, box.maxY, box.minZ, box.maxX, box.maxY, box.maxZ, r, g, b, a);
        line(buf, mat, box.maxX, box.maxY, box.maxZ, box.minX, box.maxY, box.maxZ, r, g, b, a);
        line(buf, mat, box.minX, box.maxY, box.maxZ, box.minX, box.maxY, box.minZ, r, g, b, a);
        tess.draw();
        RenderSystem.enableDepthTest();
        RenderSystem.enableTexture();
    }

    public static void drawTracerLine(MatrixStack matrices, Entity e, float r, float g, float b, float a) {
        MinecraftClient mc = MinecraftClient.getInstance();
        Vec3d cam = mc.gameRenderer.getCamera().getPos();
        Vec3d target = e.getPos().subtract(cam);

        RenderSystem.disableTexture();
        RenderSystem.disableDepthTest();
        Matrix4f mat = matrices.peek().getModel();
        Tessellator tess = Tessellator.getInstance();
        BufferBuilder buf = tess.getBuffer();
        buf.begin(1, VertexFormats.POSITION_COLOR);
        line(buf, mat, 0, 0, 0, target.x, target.y + 1.0, target.z, r, g, b, a);
        tess.draw();
        RenderSystem.enableDepthTest();
        RenderSystem.enableTexture();
    }

    private static void line(BufferBuilder buf, Matrix4f mat, double x1, double y1, double z1,
                             double x2, double y2, double z2, float r, float g, float b, float a) {
        buf.vertex(mat, (float) x1, (float) y1, (float) z1).color(r, g, b, a).next();
        buf.vertex(mat, (float) x2, (float) y2, (float) z2).color(r, g, b, a).next();
    }
}
