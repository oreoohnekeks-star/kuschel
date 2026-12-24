package de.kuschel;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public final class Hud {
    private static final String[] SPRUECHE = {
            "Du baust das toll!", "Creeper sind doof.", "Zeit zum Kuscheln?",
            "Nicht in die Lava, bitte.", "Ich pass auf dein Bett auf.", "Diamanten! Irgendwo!"};

    public static void render(DrawContext c, RenderTickCounter t) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        var font = mc.textRenderer;
        int y = 8;

        if (Modul.SCHNULLER.an) {
            c.fill(14, y, 26, y + 8, 0xFFFFB7D5);      // Sauger
            c.fill(6, y + 8, 34, y + 14, 0xFF9ED8FF);  // Schild
            c.fill(12, y + 14, 16, y + 22, 0xFFFFE08A);
            c.fill(24, y + 14, 28, y + 22, 0xFFFFE08A);
            c.fill(12, y + 22, 28, y + 26, 0xFFFFE08A); // Ring
            y += 32;
        }
        if (Modul.TEDDY.an) {
            String s = SPRUECHE[(KuschelClient.ticks / 300) % SPRUECHE.length];
            c.drawTextWithShadow(font, "ʕ•ᴥ•ʔ " + s, 8, y, 0xFFFFD1A6);
            y += 12;
        }
        if (Modul.FLASCHE.an) {
            int min = Math.max(0, 20 - KuschelClient.durst / 1200);
            c.drawTextWithShadow(font, "🍼 Fläschchen in " + min + " min", 8, y, 0xFFBFE9FF);
            y += 12;
        }
        if (Modul.SCHLAF.an) {
            // voll nach 90 Minuten Spielzeit
            int w = Math.min(80, KuschelClient.ticks * 80 / (90 * 60 * 20));
            c.drawTextWithShadow(font, w >= 80 ? "Ab ins Bettchen!" : "Müdigkeit", 8, y, 0xFFD9C2FF);
            c.fill(8, y + 10, 88, y + 15, 0x80000000);
            c.fill(8, y + 10, 8 + w, y + 15, 0xFFB89CFF);
            y += 20;
        }
        if (Modul.KLOETZE.an) {
            var p = mc.player.getBlockPos();
            int[] farben = {0xFFE86A6A, 0xFF5FBF77, 0xFF5B9BE6};
            String[] werte = {"X " + p.getX(), "Y " + p.getY(), "Z " + p.getZ()};
            int x = 8;
            for (int i = 0; i < 3; i++) {
                int w = font.getWidth(werte[i]) + 8;
                c.fill(x, y, x + w, y + 14, farben[i]);
                c.drawTextWithShadow(font, werte[i], x + 4, y + 3, 0xFFFFFFFF);
                x += w + 3;
            }
        }
    }
}
