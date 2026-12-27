package com.lucky;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;

public class LuckyClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(LuckyMod.MENU, LuckyScreen::new);
    }
}
