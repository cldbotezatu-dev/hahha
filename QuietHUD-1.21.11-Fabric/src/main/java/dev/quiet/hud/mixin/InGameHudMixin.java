package dev.quiet.hud.mixin;

import dev.quiet.hud.QuietHudConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    private static final Identifier QUIET_HUD_BLANK =
            Identifier.of("quiet_hud", "blank");
    private static final Identifier VANILLA_SELECTION =
            Identifier.of("minecraft", "hud/hotbar_selection");

    @ModifyArg(
            method = "renderHotbar",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIIIIII)V"
            ),
            index = 1
    )
    private Identifier quietHud$hideSelectedSlot(Identifier texture) {
        if (QuietHudConfig.hideSelectedSlot && VANILLA_SELECTION.equals(texture)) {
            return QUIET_HUD_BLANK;
        }
        return texture;
    }

    @Inject(method = "renderHeldItemTooltip", at = @At("HEAD"), cancellable = true)
    private void quietHud$hideHeldItemName(DrawContext context, CallbackInfo ci) {
        if (QuietHudConfig.hideHeldItemName) {
            ci.cancel();
        }
    }
}
