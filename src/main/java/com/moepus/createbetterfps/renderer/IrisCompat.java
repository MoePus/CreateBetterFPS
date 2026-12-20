package com.moepus.createbetterfps.renderer;

import net.caffeinemc.mods.sodium.api.vertex.format.VertexFormatDescription;
import org.joml.Matrix4f;

final class IrisCompat {
    private IrisCompat() {
    }

    static boolean isAvailable() {
        try {
            Class.forName("net.irisshaders.iris.vertices.IrisVertexFormats", false, IrisCompat.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException | LinkageError e) {
            return false;
        }
    }

    static int entityStride() {
        return IrisBridge.entityStride();
    }

    static int terrainStride() {
        return IrisBridge.terrainStride();
    }

    static boolean isTerrainFormat(VertexFormatDescription format) {
        return IrisBridge.isTerrainFormat(format);
    }

    static boolean isIrisFormat(VertexFormatDescription format) {
        return IrisBridge.isIrisFormat(format);
    }

    static boolean isShadowPass() {
        return IrisBridge.isShadowPass();
    }

    static Matrix4f shadowModelView() {
        return IrisBridge.shadowModelView();
    }

    static int computeTangent(
            float nx, float ny, float nz,
            float x0, float y0, float z0, float u0, float v0,
            float x1, float y1, float z1, float u1, float v1,
            float x2, float y2, float z2, float u2, float v2) {
        return IrisBridge.computeTangent(nx, ny, nz, x0, y0, z0, u0, v0, x1, y1, z1, u1, v1, x2, y2, z2, u2, v2);
    }

    static void writeTerrainShadow(long ptr, float x, float y, float z, float u, float v, int normal) {
        IrisBridge.writeTerrainShadow(ptr, x, y, z, u, v, normal);
    }

    static void writeEntityShadow(long ptr, float x, float y, float z, float u, float v, int normal) {
        IrisBridge.writeEntityShadow(ptr, x, y, z, u, v, normal);
    }

    static void writeTerrain(long ptr, float x, float y, float z, int color, float u, float v,
            float midU, float midV, int light, int normal, int tangent) {
        IrisBridge.writeTerrain(ptr, x, y, z, color, u, v, midU, midV, light, normal, tangent);
    }

    static void writeEntity(long ptr, float x, float y, float z, int color, float u, float v,
            float midU, float midV, int overlay, int light, int normal, int tangent) {
        IrisBridge.writeEntity(ptr, x, y, z, color, u, v, midU, midV, overlay, light, normal, tangent);
    }
}
