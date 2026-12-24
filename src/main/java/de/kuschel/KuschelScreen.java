package de.kuschel;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class KuschelScreen extends Screen {
    public KuschelScreen() { super(Text.literal("Kuschel-Client")); }

    @Override
    protected void init() {
        Modul[] m = Modul.values();
        for (int i = 0; i < m.length; i++) {
            Modul mod = m[i];
            int x = width / 2 - 155 + (i % 2) * 160;
            int y = height / 2 - 50 + (i / 2) * 24;
            addDrawableChild(ButtonWidget.builder(label(mod), b -> {
                mod.an = !mod.an;
                b.setMessage(label(mod));
            }).dimensions(x, y, 150, 20).build());
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("🍼 Getrunken!"), b -> KuschelClient.durst = 0)
                .dimensions(width / 2 - 155, height / 2 + 52, 150, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Heia machen (Schließen)"), b -> close())
                .dimensions(width / 2 + 5, height / 2 + 52, 150, 20).build());
    }

    private static Text label(Modul m) {
        return Text.literal(m.titel + (m.an ? " §a★ an" : " §7☆ aus"));
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        int l = width / 2 - 170, t = height / 2 - 90, r = width / 2 + 170, b = height / 2 + 85;
        c.fill(l - 3, t - 3, r + 3, b + 3, 0xFFFFFFFF);
        c.fill(l, t, r, b, 0xF0FFC8DD);       // Pastellrosa
        c.fill(l, t, r, t + 28, 0xFFA2D2FF);  // Babyblau
        for (int x = l + 8; x < r - 8; x += 20) c.drawTextWithShadow(textRenderer, "★", x, t + 32, 0xFFFFE066);
        c.drawCenteredTextWithShadow(textRenderer, "ʕ•ᴥ•ʔ  Kuschel-Client  ʕ•ᴥ•ʔ", width / 2, t + 10, 0xFFFFFFFF);
        super.render(c, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
