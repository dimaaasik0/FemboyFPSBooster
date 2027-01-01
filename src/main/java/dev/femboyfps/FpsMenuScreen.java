package dev.femboyfps;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FpsMenuScreen extends Screen {
    public FpsMenuScreen() { super(Text.literal("Femboy FPS Booster")); }

    @Override
    protected void init() {
        int cx = width / 2;
        int y = height / 2 - 30;
        addDrawableChild(ButtonWidget.builder(Text.literal("− Предыдущий лимит"), b -> FpsConfig.previous())
                .dimensions(cx - 155, y, 150, 24).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Следующий лимит +"), b -> FpsConfig.next())
                .dimensions(cx + 5, y, 150, 24).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Готово"), b -> close())
                .dimensions(cx - 60, y + 62, 120, 24).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(width / 2 - 190, height / 2 - 95, width / 2 + 190, height / 2 + 105, 0xEE17121D);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 82, 0xFFFF8FCB);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Установленный лимит: " + String.format("%,d", FpsConfig.getFps()) + " FPS"),
                width / 2, height / 2 - 55, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Для значений выше 250 игра работает без встроенного ограничения."),
                width / 2, height / 2 + 43, 0xFFFFC6E4);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Выбор " + (FpsConfig.getIndex() + 1) + " / " + FpsConfig.getCount()),
                width / 2, height / 2 + 76, 0xFFBBBBBB);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() { if (client != null) client.setScreen(null); }
}
