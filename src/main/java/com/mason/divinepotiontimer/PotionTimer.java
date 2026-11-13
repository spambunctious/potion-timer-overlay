package com.mason.divinepotiontimer;

import net.runelite.api.Constants;

/** Tracks an active effect countdown and its post-expiration icon state. */
final class PotionTimer
{
    private static final long GAME_TICK_MILLIS = Constants.GAME_TICK_LENGTH;

    private long expiresAtMillis;
    private long inactiveSinceMillis;
    private long durationMillis;
    private int lastRemainingTicks;

    /** Updates this timer from the remaining number of game ticks. */
    void updateFromRemainingTicks(int ticksRemaining, long now)
    {
        if (ticksRemaining > 0)
        {
            if (expiresAtMillis <= now || ticksRemaining > lastRemainingTicks || durationMillis <= 0)
            {
                durationMillis = ticksRemaining * GAME_TICK_MILLIS;
            }

            expiresAtMillis = now + ticksRemaining * GAME_TICK_MILLIS;
            inactiveSinceMillis = expiresAtMillis;
            lastRemainingTicks = ticksRemaining;
        }
        else if (expiresAtMillis > 0)
        {
            markExpired(now);
        }
    }

    /** Updates this timer from a remaining duration in milliseconds. */
    void updateFromDurationMillis(long remainingMillis, long now)
    {
        if (remainingMillis > 0)
        {
            durationMillis = remainingMillis;
            expiresAtMillis = now + remainingMillis;
            inactiveSinceMillis = expiresAtMillis;
            lastRemainingTicks = 0;
        }
        else if (expiresAtMillis > 0)
        {
            markExpired(now);
        }
    }

    private void markExpired(long now)
    {
        expiresAtMillis = 0;
        durationMillis = 0;
        lastRemainingTicks = 0;
        inactiveSinceMillis = now;
    }

    boolean isActive(long now)
    {
        return expiresAtMillis > now;
    }

    int getSecondsRemaining(long now)
    {
        if (!isActive(now))
        {
            return 0;
        }

        return (int) Math.max(1, (expiresAtMillis - now + 999) / 1000);
    }

    double getRemainingFraction(long now)
    {
        if (!isActive(now) || durationMillis <= 0)
        {
            return 0;
        }

        double remainingFraction = (double) (expiresAtMillis - now) / durationMillis;
        return Math.max(0, Math.min(1, remainingFraction));
    }

    boolean isWithinResetDelay(long now, int delaySeconds)
    {
        return !isActive(now)
            && inactiveSinceMillis > 0
            && delaySeconds > 0
            && now < inactiveSinceMillis + delaySeconds * 1000L;
    }
}
