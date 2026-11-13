package com.mason.divinepotiontimer;

/** Immutable timer values used by the optional visual previews. */
final class TestTimerPreview
{
    private final int secondsRemaining;
    private final double remainingFraction;
    private final boolean venomPhase;

    TestTimerPreview(int secondsRemaining, double remainingFraction, boolean venomPhase)
    {
        this.secondsRemaining = Math.max(0, secondsRemaining);
        this.remainingFraction = Math.max(0, Math.min(1, remainingFraction));
        this.venomPhase = venomPhase;
    }

    int getSecondsRemaining()
    {
        return secondsRemaining;
    }

    double getRemainingFraction()
    {
        return remainingFraction;
    }

    boolean isVenomPhase()
    {
        return venomPhase;
    }
}
