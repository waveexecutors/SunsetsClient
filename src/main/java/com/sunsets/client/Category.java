package com.sunsets.client;
public enum Category {
 ALL("All"), HUD("HUD"), FPS("FPS"), PVP("PvP"), MID_CHEAT("Mid-Cheat"),
 VISUALS("Visuals"), PERFORMANCE("Performance"), PLAYER("Player"),
 WORLD("World"), INTERFACE("Interface"), COSMETICS("Cosmetics"), MISC("Misc");
 public final String label;
 Category(String label){this.label=label;}
}
