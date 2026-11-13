# Potion Timer Overlay 1.0.0

Potion Timer Overlay helps you keep track of active potion effects and consumable buffs in Old School RuneScape. It displays countdowns and visual indicators directly on matching inventory items, so you can see how much time remains before an effect expires.

## Features

- **Numeric countdowns:** Display the remaining effect time beneath matching inventory items.
- **Pie countdowns:** Show a circular indicator that drains as the effect expires.
- **Bar countdowns:** Show a horizontal or vertical progress bar on the item icon.
- **Expiration alerts:** Inventory icons pulse darker as an effect approaches expiration. After an effect expires, the icon returns to normal brightness and a white outline pulses for the configured reset delay.
- **Per-effect controls:** Enable or disable overlays for individual potion and buff groups.
- **Appearance settings:** Customize timer fonts, text colors, visual timer colors, sizes, and opacity.

## Supported Effects

### Divine Potions

- Divine Bastion
- Divine Battlemage
- Divine Magic
- Divine Ranging
- Divine Super Attack
- Divine Super Combat
- Divine Super Defence
- Divine Super Strength

### Poison Protection

- Antipoisons and Superantipoisons
- Antidote+ and Antidote++
- Sanfew serum
- Anti-venom
- Anti-venom+
- Extended Anti-venom+

### Hearts

- Imbued Heart
- Saturated Heart

### Other Buffs

- Smelling Salts
- Prayer Enhance
- Overloads, including raid and blighted overloads
- Prayer Regeneration
- Stamina and Extended Stamina
- Antifire and Super Antifire variants
- Goading potions
- Menaphite Remedy
- Liquid Adrenaline
- Surge potions
- Moonlight potions

## Configuration

Open RuneLite's configuration panel using the wrench icon, then select **Potion Timer Overlay**.

Each supported effect group has its own setting to show or hide its inventory overlay.

### Potion Timer

Customize the numeric countdown displayed beneath an item. You can hide the text, change its size and font, and choose its color.

### Blinking Alerts

- **Near-expiration warning:** Choose how many seconds before an effect expires the inventory icon starts pulsing darker. Set this to `0` to disable the warning.
- **Expired icon outline duration:** Choose how long the white outline continues pulsing after an effect expires. Set this to `0` to disable the outline.

### Visual Timers

- Choose a small or large pie timer, or hide it.
- Choose a vertical or horizontal bar timer, or hide it.
- Adjust bar thickness and border thickness. Set border thickness to `0` to hide the outline.
- Choose fill, background, and border colors.
- Adjust **Background color opacity** to change the opacity of the unfilled portion only. The default is a partially transparent black background.
- Adjust **Visual timer opacity** to change the overall opacity of the pie and bar indicators.

### Anti-venom Display

By default, the timer shows the venom-protection phase first and then switches to the remaining poison-protection time. You can instead display both phases together as one countdown. You can also choose a separate text color for the venom-protection phase.

## Previews

The **Previews** section lets you check the appearance of the countdown, expired-item outline, near-expiration pulse, and anti-venom phases. These previews do not consume items or change actual game effects.
