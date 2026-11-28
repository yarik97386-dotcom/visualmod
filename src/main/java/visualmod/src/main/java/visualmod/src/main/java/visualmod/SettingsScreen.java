package visualmod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class SettingsScreen extends Screen {
    public SettingsScreen() { super(Text.literal("Visual Mod")); }

    private SliderWidget slider(int x, int y, int w, String name, float min, float max,
                                Supplier<Float> get, Consumer<Float> set) {
        return new SliderWidget(x, y, w, 20, Text.empty(), (get.get() - min) / (max - min)) {
            { updateMessage(); }
            private float val() { return min + (float) this.value * (max - min); }
            @Override protected void updateMessage() {
                setMessage(Text.literal(name + ": " + String.format("%.2f", val())));
            }
            @Override protected void applyValue() { set.accept(val()); }
        };
    }

    @Override
    protected void init() {
        ModConfig c = ModConfig.INSTANCE;
        int w = 200, x = width / 2 - w / 2, y = 30, step = 24;
        addDrawableChild(slider(x, y, w, "Fog distance", 0f, 1f, () -> c.fogDistance, v -> c.fogDistance = v)); y += step;
        addDrawableChild(slider(x, y, w, "Fog R", 0f, 1f, () -> c.fogR, v -> c.fogR = v)); y += step;
        addDrawableChild(slider(x, y, w, "Fog G", 0f, 1f, () -> c.fogG, v -> c.fogG = v)); y += step;
        addDrawableChild(slider(x, y, w, "Fog B", 0f, 1f, () -> c.fogB, v -> c.fogB = v)); y += step;
        addDrawableChild(slider(x, y, w, "Sky speed", 0f, 1f, () -> c.skySpeed, v -> c.skySpeed = v)); y += step;
        addDrawableChild(slider(x, y, w, "HUD size", 0.5f, 2f, () -> c.hudScale, v -> c.hudScale = v)); y += step;
        addDrawableChild(slider(x, y, w, "GUI size", 0.5f, 1.5f, () -> c.guiScale, v -> c.guiScale = v)); y += step;
        addDrawableChild(slider(x, y, w, "Aspect ratio", 1.0f, 2.4f, () -> c.aspectRatio, v -> c.aspectRatio = v)); y += step;
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close())
                .dimensions(x, y + 6, w, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, 12, 0xFFFFFF);
    }

    @Override
    public void removed() { ModConfig.save(); }
}
