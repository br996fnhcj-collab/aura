package dev.yzdmr222l.aura;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public final class AuraScreen extends Screen {
    private static final int[] COLORS = {0x55D6FF, 0xA855F7, 0x39FF88, 0xFFB347, 0xFF5577, 0xFFFFFF, 0x4B78FF};
    private static final String[] COLOR_NAMES = {"Aqua", "Violet", "Emerald", "Amber", "Crimson", "White", "Blue"};
    private int colorIndex;

    public AuraScreen() { super(Component.literal("Aura Control")); }

    @Override
    protected void init() {
        for (int i = 0; i < COLORS.length; i++) if (COLORS[i] == AuraConfig.color) colorIndex = i;
        int center = this.width / 2;
        int top = this.height / 2 - 66;
        addRenderableWidget(Button.builder(toggleLabel(), b -> {
            AuraConfig.enabled = !AuraConfig.enabled; AuraConfig.save(); b.setMessage(toggleLabel());
        }).bounds(center - 105, top, 210, 20).build());
        addRenderableWidget(Button.builder(colorLabel(), b -> {
            colorIndex = (colorIndex + 1) % COLORS.length;
            AuraConfig.color = COLORS[colorIndex]; AuraConfig.save(); b.setMessage(colorLabel());
        }).bounds(center - 105, top + 27, 210, 20).build());
        addRenderableWidget(Button.builder(intensityLabel(), b -> {
            AuraConfig.intensity += 0.5f;
            if (AuraConfig.intensity > 2.5f) AuraConfig.intensity = 0.5f;
            AuraConfig.save(); b.setMessage(intensityLabel());
        }).bounds(center - 105, top + 54, 210, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(center - 105, top + 86, 210, 20).build());
    }

    private Component toggleLabel() { return Component.literal("Aura: " + (AuraConfig.enabled ? "ON" : "OFF")); }
    private Component colorLabel() { return Component.literal("Color: " + COLOR_NAMES[colorIndex]); }
    private Component intensityLabel() { return Component.literal("Intensity: " + String.format(java.util.Locale.ROOT, "%.1fx", AuraConfig.intensity)); }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 91, 0xFFFFFF);
        graphics.drawCenteredString(font, Component.literal("Visible in third-person and front-facing view only"), width / 2, height / 2 + 48, 0xAABBDD);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
