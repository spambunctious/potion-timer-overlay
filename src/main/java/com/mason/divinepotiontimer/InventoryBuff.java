package com.mason.divinepotiontimer;

import java.util.Locale;
import java.util.regex.Pattern;

/** A consumable effect whose matching inventory items can display a timer. */
enum InventoryBuff
{
    ANTIPOISON,
    ANTIVENOM,
    IMBUED_HEART,
    SMELLING_SALTS,
    PRAYER_ENHANCE,
    OVERLOAD,
    PRAYER_REGENERATION,
    STAMINA,
    ANTIFIRE,
    SUPER_ANTIFIRE,
    GOADING_POTION,
    MENAPHITE_REMEDY,
    LIQUID_ADRENALINE,
    SURGE_POTION,
    MOONLIGHT_POTION;

    private static final Pattern DOSE_SUFFIX = Pattern.compile("\\s*\\(\\d+\\)$");

    /** Maps an inventory item's display name to the effect it represents. */
    static InventoryBuff fromItemName(String name)
    {
        if (name == null)
        {
            return null;
        }

        String normalizedName = DOSE_SUFFIX.matcher(name.trim().toLowerCase(Locale.ROOT))
            .replaceFirst("")
            .trim();

        if (normalizedName.startsWith("prayer enhance"))
        {
            return PRAYER_ENHANCE;
        }
        if (normalizedName.equals("smelling salts"))
        {
            return SMELLING_SALTS;
        }
        if (normalizedName.startsWith("overload") || normalizedName.startsWith("blighted overload"))
        {
            return OVERLOAD;
        }
        if (normalizedName.startsWith("prayer regeneration potion"))
        {
            return PRAYER_REGENERATION;
        }
        if (normalizedName.startsWith("extended stamina potion")
            || normalizedName.startsWith("stamina potion"))
        {
            return STAMINA;
        }
        if (normalizedName.startsWith("extended super antifire")
            || normalizedName.startsWith("super antifire"))
        {
            return SUPER_ANTIFIRE;
        }
        if (normalizedName.startsWith("extended antifire")
            || normalizedName.startsWith("antifire potion"))
        {
            return ANTIFIRE;
        }
        if (normalizedName.startsWith("goading potion"))
        {
            return GOADING_POTION;
        }
        if (normalizedName.startsWith("menaphite remedy"))
        {
            return MENAPHITE_REMEDY;
        }
        if (normalizedName.startsWith("liquid adrenaline"))
        {
            return LIQUID_ADRENALINE;
        }
        if (normalizedName.startsWith("surge potion"))
        {
            return SURGE_POTION;
        }
        if (normalizedName.startsWith("moonlight potion"))
        {
            return MOONLIGHT_POTION;
        }

        switch (normalizedName)
        {
            case "antipoison":
            case "superantipoison":
            case "antidote+":
            case "antidote++":
            case "sanfew serum":
                return ANTIPOISON;

            case "anti-venom":
            case "anti-venom+":
            case "extended anti-venom+":
            case "antivenom":
            case "antivenom+":
            case "extended antivenom+":
                return ANTIVENOM;

            case "imbued heart":
            case "saturated heart":
                return IMBUED_HEART;

            default:
                return null;
        }
    }
}
