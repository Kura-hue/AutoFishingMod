package com.example.autofish;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.IntConsumer;

public class AutoFishScreen extends Screen {
    private static final int W = 220;
    private static final int H = 170;

    public AutoFishScreen() {
        super(Component.literal("Auto Fish"));
    }

    @Override
    protected void init() {
        Config config = AutoFishClient.config;
        int x = width / 2 - 100;
        int y = height / 2 - H / 2 + 28;

        addRenderableWidget(Button.builder(status(), b -> {
            AutoFishClient.toggle(minecraft);
            b.setMessage(status());
        }).bounds(x, y, 200, 20).build());

        addRenderableWidget(new DelaySlider(x, y + 26, "Min delay", config.minDelay, v -> config.minDelay = v));
        addRenderableWidget(new DelaySlider(x, y + 52, "Max delay", config.maxDelay, v -> config.maxDelay = v));

        addRenderableWidget(Button.builder(recastLabel(), b -> {
            config.recast = !config.recast;
            b.setMessage(recastLabel());
        }).bounds(x, y + 78, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(x, y + 110, 200, 20).build());
    }

    private static Component status() {
        return Component.literal(AutoFishClient.config.enabled ? "Status: §aON" : "Status: §cOFF");
    }

    private static Component recastLabel() {
        return Component.literal(AutoFishClient.config.recast ? "Auto recast: §aYes" : "Auto recast: §cNo");
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = width / 2 - W / 2;
        int top = height / 2 - H / 2;
        graphics.fill(left, top, left + W, top + H, 0xE0101820);
        graphics.fill(left, top, left + W, top + 2, 0xFF3FC1C9); // accent bar
        graphics.centeredText(font, title, width / 2, top + 10, 0xFFFFFFFF);
        super.extractRenderState(graphics);
    }

    @Override
    public void removed() {
        AutoFishClient.config.save();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private static class DelaySlider extends AbstractSliderButton {
        private static final int RANGE = Config.HIGHEST - Config.LOWEST;
        private final String label;
        private final IntConsumer setter;

        DelaySlider(int x, int y, String label, int ticks, IntConsumer setter) {
            super(x, y, 200, 20, Component.empty(), (ticks - Config.LOWEST) / (double) RANGE);
            this.label = label;
            this.setter = setter;
            updateMessage();
        }

        private int ticks() {
            return Config.LOWEST + (int) Math.round(value * RANGE);
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.literal(String.format("%s: %.2f s", label, ticks() / 20.0)));
        }

        @Override
        protected void applyValue() {
            setter.accept(ticks());
        }
    }
}
