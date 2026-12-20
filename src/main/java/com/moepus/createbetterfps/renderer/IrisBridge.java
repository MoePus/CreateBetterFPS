package com.moepus.createbetterfps.renderer;

import net.caffeinemc.mods.sodium.api.vertex.format.VertexFormatDescription;
import net.irisshaders.iris.shadows.ShadowRenderer;
import net.irisshaders.iris.vertices.NormalHelper;
import org.joml.Matrix4f;

final class IrisBridge {
    private IrisBridge() {
    }

    static int entityStride() {
        return IrisEntityVertex.STRIDE;
    }

    static int terrainStride() {
        return IrisTerrainVertex.STRIDE;
    }

    static boolean isTerrainFormat(VertexFormatDescription format) {
        return format == IrisTerrainVertex.FORMAT;
    }

    static boolean isIrisFormat(VertexFormatDescription format) {
        return format == IrisTerrainVertex.FORMAT || format == IrisEntityVertex.FORMAT;
    }

    static boolean isShadowPass() {
        return ShadowRenderer.ACTIVE;
    }

    static Matrix4f shadowModelView() {
        return ShadowRenderer.MODELVIEW;
    }

    static int computeTangent(
            float nx, float ny, float nz,
            float x0, float y0, float z0, float u0, float v0,
            float x1, float y1, float z1, float u1, float v1,
            float x2, float y2, float z2, float u2, float v2) {
        return NormalHelper.computeTangent(nx, ny, nz, x0, y0, z0, u0, v0, x1, y1, z1, u1, v1, x2, y2, z2, u2, v2);
    }

    static void writeTerrainShadow(long ptr, float x, float y, float z, float u, float v, int normal) {
        IrisTerrainVertex.write(ptr, x, y, z, 0xffffffff, u, v, 0.5f, 0.5f, 0xf000f0, normal, 0xffffffff);
    }

    static void writeEntityShadow(long ptr, float x, float y, float z, float u, float v, int normal) {
        IrisEntityVertex.write(ptr, x, y, z, 0xffffffff, u, v, 0.5f, 0.5f, 0xffffffff, 0xf000f0, normal, 0xffffffff);
    }

    static void writeTerrain(long ptr, float x, float y, float z, int color, float u, float v,
            float midU, float midV, int light, int normal, int tangent) {
        IrisTerrainVertex.write(ptr, x, y, z, color, u, v, midU, midV, light, normal, tangent);
    }

    static void writeEntity(long ptr, float x, float y, float z, int color, float u, float v,
            float midU, float midV, int overlay, int light, int normal, int tangent) {
        IrisEntityVertex.write(ptr, x, y, z, color, u, v, midU, midV, overlay, light, normal, tangent);
    }
}
