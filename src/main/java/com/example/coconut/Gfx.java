package com.example.coconut;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;

final class Gfx {
    private Gfx() {
    }

    static void circle(GuiGraphics g, int cx, int cy, int r, int argb) {
        for (int dy = -r; dy <= r; dy++) {
            int half = (int) Math.sqrt((double) r * r - (double) dy * dy);
            g.fill(cx - half, cy + dy, cx + half + 1, cy + dy + 1, argb);
        }
    }

    /** Filled rounded rectangle. */
    static void rrect(GuiGraphics g, int x1, int y1, int x2, int y2, int r, int argb) {
        int w = x2 - x1;
        int h = y2 - y1;
        if (w <= 0 || h <= 0) return;
        r = Math.max(0, Math.min(r, Math.min(w, h) / 2));
        if (r == 0) {
            g.fill(x1, y1, x2, y2, argb);
            return;
        }
        for (int i = 0; i < r; i++) {
            double d = r - i - 0.5;
            int dx = r - (int) Math.round(Math.sqrt((double) r * r - d * d));
            g.fill(x1 + dx, y1 + i, x2 - dx, y1 + i + 1, argb);
            g.fill(x1 + dx, y2 - i - 1, x2 - dx, y2 - i, argb);
        }
        g.fill(x1, y1 + r, x2, y2 - r, argb);
    }

    /** Anti-aliased rounded rectangle drawn at 1/s unit steps (s = real pixels per unit). */
    static void rrectAA(GuiGraphics g, float fx1, float fy1, float fx2, float fy2, float fr, int argb, int s) {
        int a = (argb >>> 24) & 255;
        if (a == 0) return;
        int x1 = Math.round(fx1 * s);
        int y1 = Math.round(fy1 * s);
        int x2 = Math.round(fx2 * s);
        int y2 = Math.round(fy2 * s);
        int w = x2 - x1;
        int h = y2 - y1;
        if (w <= 0 || h <= 0) return;
        int R = Math.max(0, Math.min(Math.round(fr * s), Math.min(w, h) / 2));
        int rgb = argb & 0xFFFFFF;
        var ps = g.pose();
        ps.pushMatrix();
        ps.scale(1f / s, 1f / s);
        if (R == 0) {
            g.fill(x1, y1, x2, y2, argb);
        } else {
            g.fill(x1, y1 + R, x2, y2 - R, argb);
            for (int i = 0; i < R; i++) {
                double dy = R - i - 0.5;
                double inset = R - Math.sqrt(Math.max(0, (double) R * R - dy * dy));
                int k = (int) Math.floor(inset);
                double frac = inset - k;
                int ea = (int) (a * (1 - frac));
                int edge = (ea << 24) | rgb;
                int ty = y1 + i;
                int by = y2 - 1 - i;
                if (x2 - k - 1 > x1 + k + 1) {
                    g.fill(x1 + k + 1, ty, x2 - k - 1, ty + 1, argb);
                    g.fill(x1 + k + 1, by, x2 - k - 1, by + 1, argb);
                }
                if (ea > 0) {
                    g.fill(x1 + k, ty, x1 + k + 1, ty + 1, edge);
                    g.fill(x2 - k - 1, ty, x2 - k, ty + 1, edge);
                    g.fill(x1 + k, by, x1 + k + 1, by + 1, edge);
                    g.fill(x2 - k - 1, by, x2 - k, by + 1, edge);
                }
            }
        }
        ps.popMatrix();
    }

    static int alpha(int color, int a) {
        return ((Math.max(0, Math.min(255, a)) & 0xFF) << 24) | (color & 0xFFFFFF);
    }

    static int lerp(int a, int b, float t) {
        t = Math.max(0f, Math.min(1f, t));
        int aa = (int) Mth.lerp(t, (a >>> 24) & 0xFF, (b >>> 24) & 0xFF);
        int r = (int) Mth.lerp(t, (a >> 16) & 0xFF, (b >> 16) & 0xFF);
        int g = (int) Mth.lerp(t, (a >> 8) & 0xFF, (b >> 8) & 0xFF);
        int bl = (int) Mth.lerp(t, a & 0xFF, b & 0xFF);
        return (aa << 24) | (r << 16) | (g << 8) | bl;
    }

    static int rainbow(float offset) {
        float hue = ((System.currentTimeMillis() % 4000L) / 4000f + offset) % 1f;
        return 0xFF000000 | Mth.hsvToRgb(hue, 0.6f, 1f);
    }
}
