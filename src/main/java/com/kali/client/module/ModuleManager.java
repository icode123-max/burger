package com.kali.client.module;

import java.util.*;

public final class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    static {
        add("Combat Info", "Combat", "Displays combat-related status information.");
        add("Totem Counter", "Combat", "Shows the number of totems in your inventory.");
        add("Armor Durability", "Combat", "Displays equipped armor durability.");
        add("Item Durability", "Combat", "Displays held-item durability.");
        add("Attack Cooldown", "Combat", "Shows the vanilla attack cooldown indicator.");
        add("Reach Display", "Combat", "Displays distance to the targeted entity when available.");
        add("Target Info", "Combat", "Shows basic information about the currently targeted entity.");
        add("Potion Status", "Combat", "Lists active potion effects.");
        add("Crosshair Info", "Combat", "Adds a small crosshair status readout.");

        add("Crystal Tips", "Crystal", "Shows crystal PvP reference tips; does not automate attacks.");
        add("Crystal Count", "Crystal", "Counts end crystals in your inventory.");
        add("Explosion Warning", "Crystal", "Shows a reminder to watch for nearby explosions.");
        add("Anchor Reminder", "Crystal", "Displays a reminder about respawn-anchor rules.");
        add("Totem Reminder", "Crystal", "Displays a low-totem reminder.");

        add("Sword Info", "Sword", "Shows held sword name and durability.");
        add("Sword Cooldown", "Sword", "Shows vanilla attack cooldown.");
        add("Axe Info", "Axe", "Shows held axe name and durability.");
        add("Mace Info", "Mace", "Shows held mace name and durability.");
        add("Shield Status", "Axe", "Shows whether a shield is equipped.");

        add("Sprint Status", "Movement", "Displays vanilla sprint state.");
        add("Speed Display", "Movement", "Displays current horizontal movement speed.");
        add("Coordinates", "Movement", "Displays your current coordinates.");
        add("Direction", "Movement", "Displays the direction you are facing.");
        add("Jump Counter", "Movement", "Counts jumps during the current session.");
        add("Keystrokes", "Movement", "Displays movement key indicators.");
        add("Motion Info", "Movement", "Displays current velocity information.");
        add("Safe Walk Reminder", "Movement", "Shows a reminder to use vanilla sneak near edges.");

        add("FPS Display", "Render", "Displays frames per second.");
        add("Clock", "Render", "Displays your local system time.");
        add("Biome Display", "Render", "Displays the current biome name.");
        add("Weather Display", "Render", "Displays current world weather.");
        add("Light Level", "Render", "Displays the block light level at your position.");
        add("Fullbright Reminder", "Render", "Shows the current brightness setting; no forced gamma.");
        add("Particle Style", "Render", "Enables KALI's compact visual status indicator.");
        add("Custom Crosshair", "Render", "Enables a minimal crosshair overlay.");

        add("Waypoint Notes", "World", "Lets you keep visible waypoint notes in your config.");
        add("World Info", "World", "Displays dimension and world information.");
        add("Session Timer", "World", "Displays time since joining the current world.");
        add("Death Coordinates", "World", "Remembers your last known death position when available.");
        add("Exploration Notes", "World", "Keeps local notes for places you discover.");

        add("Base Finder Notes", "Base Finder", "Manual waypoint notes for places you discover.");
        add("Waypoint HUD", "Base Finder", "Displays saved waypoint notes; no hidden scanning.");
        add("Distance to Waypoint", "Base Finder", "Shows distance to a manually saved waypoint.");
        add("Compass Helper", "Base Finder", "Displays your facing direction for navigation.");
        add("Map Marker Notes", "Base Finder", "Stores descriptive notes for map markers.");

        add("HUD Editor", "HUD", "Enables the KALI HUD overlay.");
        add("Watermark", "HUD", "Displays the KALI CLIENT watermark.");
        add("Array List", "HUD", "Lists enabled KALI modules on screen.");
        add("Notifications", "HUD", "Shows module toggle notifications.");
        add("Theme Accent", "HUD", "Uses the crimson accent theme in KALI screens.");
    }

    static {
        // On by default so you can see the mod loaded.
        byName("HUD Editor").ifPresent(m -> m.setEnabled(true));
        byName("Watermark").ifPresent(m -> m.setEnabled(true));
    }

    private static void add(String name, String category, String description) {
        MODULES.add(new Module(name, category, description));
    }

    public static List<Module> all() { return Collections.unmodifiableList(MODULES); }
    public static List<Module> inCategory(String category) {
        return MODULES.stream().filter(m -> m.category().equals(category)).toList();
    }
    public static Optional<Module> byName(String name) {
        return MODULES.stream().filter(m -> m.name().equals(name)).findFirst();
    }
    public static List<String> categories() {
        return MODULES.stream().map(Module::category).distinct().toList();
    }
}
