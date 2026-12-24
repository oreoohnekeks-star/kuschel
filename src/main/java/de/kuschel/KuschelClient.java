package de.kuschel;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class KuschelClient implements ClientModInitializer {
    public static int ticks;
    public static int durst;
    private static boolean warAmBoden = true;
    // Eigene kleine Melodie (Tonhoehen)
    private static final float[] LIED = {1.0f, 1.26f, 1.5f, 1.26f, 1.12f, 1.0f, 0.84f, 1.0f};

    @Override
    public void onInitializeClient() {
        KeyBinding menu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.kuschel.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.create(Identifier.of("kuschel", "main"))));

        HudElementRegistry.addLast(Identifier.of("kuschel", "hud"), Hud::render);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menu.wasPressed()) client.setScreen(new KuschelScreen());
            if (client.player != null && client.world != null && !client.isPaused()) tick(client);
        });
    }

    private static void tick(MinecraftClient client) {
        var p = client.player;
        ticks++;
        durst++;

        if (Modul.FLASCHE.an && durst >= 20 * 60 * 20) {
            p.sendMessage(Text.literal("🍼 Fläschchen-Zeit! Trink auch in echt ein Glas Wasser."), true);
            p.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 0.8f);
            durst = 0;
        }
        if (Modul.RASSEL.an && warAmBoden && !p.isOnGround() && p.getVelocity().y > 0) {
            p.playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, 1f, 1.6f);
        }
        warAmBoden = p.isOnGround();

        if (Modul.HERZEN.an && ticks % 8 == 0 && p.getVelocity().horizontalLengthSquared() > 0.001) {
            client.world.addParticleClient(ParticleTypes.HEART, p.getX(), p.getY() + 0.2, p.getZ(), 0, 0, 0);
        }
        if (Modul.SCHLAFLIED.an && ticks % 12 == 0) {
            p.playSound(SoundEvents.BLOCK_NOTE_BLOCK_CHIME.value(), 0.5f, LIED[(ticks / 12) % LIED.length]);
        }
    }
}
