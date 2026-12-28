package kayooshscprp.client.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class RoleSelectScreen extends Screen {
    private static final Identifier TABLET_TEXTURE = new Identifier("scprp-kayooshs-mod", "textures/gui/tablet.png");

    public RoleSelectScreen() {
        super(Text.literal("SCP: Выбор Роли"));
    }

    @Override
    protected void init() {
        // Buttons will go here later
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);

        // Full uncropped scaled tablet (takes entire 512x300 texture)
        int tabletWidth = 360;
        int tabletHeight = 210;
        int x = (this.width - tabletWidth) / 2;
        int y = (this.height - tabletHeight) / 2;

        context.drawTexture(TABLET_TEXTURE, x, y, tabletWidth, tabletHeight, 0.0f, 0.0f, 512, 300, 512, 300);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false; // Don't pause world during RP
    }
}