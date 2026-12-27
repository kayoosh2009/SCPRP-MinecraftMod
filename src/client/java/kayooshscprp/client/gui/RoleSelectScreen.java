package kayooshscprp.client.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class RoleSelectScreen extends Screen {

    public RoleSelectScreen() {
        super(Text.literal("SCP: Выбор Роли"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        // Button 1: MTF Epsilon-11
        this.addDrawableChild(ButtonWidget.builder(Text.literal("§9МОГ Эпсилон-11"), button -> {
            this.client.player.sendMessage(Text.literal("§9[Фонд] Вы выбрали роль: МОГ Эпсилон-11!"), false);
            this.close();
        }).dimensions(centerX - 100, centerY - 25, 200, 20).build());

        // Button 2: Class D Personnel
        this.addDrawableChild(ButtonWidget.builder(Text.literal("§6Персонал Класса D"), button -> {
            this.client.player.sendMessage(Text.literal("§6[Фонд] Вы выбрали роль: Класс-D!"), false);
            this.close();
        }).dimensions(centerX - 100, centerY + 5, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Darkened semi-transparent tactical background
        this.renderBackground(context);

        // Header Title
        context.drawCenteredTextWithShadow(this.textRenderer, "§c§l[ СИСТЕМА ДОСТУПА ФОНДА SCP ]", this.width / 2, this.height / 2 - 50, 0xFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false; // Don't pause world during RP
    }
}