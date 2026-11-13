package com.mason.divinepotiontimer;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

/** Starts RuneLite with Potion Timer Overlay loaded as a local development plugin. */
public final class PotionTimerOverlayLauncher
{
    private PotionTimerOverlayLauncher()
    {
        // Utility class; instances are not needed.
    }

    public static void main(String[] args) throws Exception
    {
        ExternalPluginManager.loadBuiltin(DivinePotionTimerPlugin.class);
        RuneLite.main(args);
    }
}
