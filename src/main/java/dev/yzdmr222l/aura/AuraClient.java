package dev.yzdmr222l.aura;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.CameraType;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class AuraClient implements ClientModInitializer {
    private static KeyMapping openMenuKey;
    private static int tick;

    @Override
    public void onInitializeClient() {
        AuraConfig.load();
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("aura", "main")
        );
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.aura.open_menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_O, category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                if (client.player != null) client.setScreen(new AuraScreen());
            }
            if (client.player == null || client.level == null || !AuraConfig.enabled) return;
            if (client.options.getCameraType() == CameraType.FIRST_PERSON) return;
            if (++tick % 2 != 0) return;

            var player = client.player;
            double x = player.getX();
            double y = player.getY();
            double z = player.getZ();
            int color = AuraConfig.color;
            float scale = AuraConfig.intensity;
            var dust = new DustParticleOptions(color, Math.max(0.35f, scale));
            int points = 10 + Math.round(scale * 4.0f);
            double phase = tick * 0.075;
            for (int i = 0; i < points; i++) {
                double angle = (Math.PI * 2.0 * i / points) + phase;
                double radius = 0.48 + 0.08 * Math.sin(phase + i);
                double px = x + Math.cos(angle) * radius;
                double pz = z + Math.sin(angle) * radius;
                double py = y + 0.18 + ((i % 5) * 0.31);
                client.level.addParticle(dust, px, py, pz,
                        Math.cos(angle) * 0.006, 0.012 + scale * 0.004, Math.sin(angle) * 0.006);
            }
        });
    }
}
