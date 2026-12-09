package dev.quiet.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class QuietHudConfigScreen extends Screen {
    private final Screen parent;
    private ButtonWidget selectedSlotButton;
    private ButtonWidget heldItemButton;

    public QuietHudConfigScreen(Screen parent) {
        super(Text.literal("Quiet HUD Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int y = this.height / 2 - 35;

        selectedSlotButton = this.addDrawableChild(ButtonWidget.builder(
                selectedSlotText(),
                button -> {
                    QuietHudConfig.hideSelectedSlot = !QuietHudConfig.hideSelectedSlot;
                    QuietHudConfig.save();
                    button.setMessage(selectedSlotText());
                }).dimensions(center - 105, y, 210, 20).build());

        heldItemButton = this.addDrawableChild(ButtonWidget.builder(
                heldItemText(),
                button -> {
                    QuietHudConfig.hideHeldItemName = !QuietHudConfig.hideHeldItemName;
                    QuietHudConfig.save();
                    button.setMessage(heldItemText());
                }).dimensions(center - 105, y + 27, 210, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Done"),
                button -> this.client.setScreen(parent)
        ).dimensions(center - 105, y + 62, 210, 20).build());
    }

    private static Text selectedSlotText() {
        return Text.literal("Hide selected slot: " +
                (QuietHudConfig.hideSelectedSlot ? "ON" : "OFF"));
    }

    private static Text heldItemText() {
        return Text.literal("Hide held item name: " +
                (QuietHudConfig.hideHeldItemName ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
    }
}
