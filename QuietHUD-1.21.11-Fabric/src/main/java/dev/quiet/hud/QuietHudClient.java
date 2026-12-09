package dev.quiet.hud;

import net.fabricmc.api.ClientModInitializer;

public final class QuietHudClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        QuietHudConfig.load();
    }
}
