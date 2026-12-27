package dev.donationalert;

import net.fabricmc.api.ClientModInitializer;

public final class DonationAlertClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("[DonationAlert] Initialized for Minecraft 26.2.");
    }
}
