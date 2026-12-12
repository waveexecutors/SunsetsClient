package com.sunsets.client;
import java.util.*;
public class ModuleManager {
 public final List<ClientModule> modules=new ArrayList<ClientModule>();
 private void add(String n,String d,Category c){modules.add(new ClientModule(n,d,c,false));}
 public ClientModule get(String n){for(ClientModule m:modules)if(m.name.equals(n))return m;return null;}
 public void init(){
  modules.add(new ClientModule("FPS Display","Measured or spoofed FPS.",Category.HUD,true));
  modules.add(new ClientModule("FPS Spoofer","Display-only fixed/random FPS.",Category.FPS,false));
  modules.add(new ClientModule("Server Address","Server logo, name and address HUD.",Category.HUD,true));
  modules.add(new ClientModule("Auto360","Configurable camera spin after an attack.",Category.MID_CHEAT,false));
  String[][] a={
   {"Keystrokes","HUD"},{"CPS","HUD"},{"Ping","HUD"},{"Armor Status","HUD"},{"Potion Effects","HUD"},{"Coordinates","HUD"},{"Memory","HUD"},{"Clock","HUD"},{"Direction HUD","HUD"},{"Target HUD","HUD"},{"Combo Counter","PVP"},{"Hit Color","PVP"},{"Hit Delay Display","PVP"},{"Reach Display","PVP"},{"Damage Indicator","PVP"},{"Custom Crosshair","VISUALS"},{"1.7 Animations","VISUALS"},{"Motion Blur","VISUALS"},{"Item Physics","VISUALS"},{"Block Overlay","VISUALS"},{"Clear Glass","VISUALS"},{"Potion Color","VISUALS"},{"Custom Nametags","VISUALS"},{"Glint Color","VISUALS"},{"Hotbar","VISUALS"},{"Custom Sky","VISUALS"},{"Fire Overlay","VISUALS"},{"Vignette","VISUALS"},{"Low Fire","VISUALS"},{"No Pumpkin Blur","VISUALS"},{"FPS Limiter","FPS"},{"FPS Graph","FPS"},{"FPS Booster","PERFORMANCE"},{"Particle Reducer","PERFORMANCE"},{"Animation Optimizer","PERFORMANCE"},{"Entity Optimizer","PERFORMANCE"},{"Weather Particles","PERFORMANCE"},{"Hide Potion Particles","PERFORMANCE"},{"Hide Fireworks","PERFORMANCE"},{"Hide Explosions","PERFORMANCE"},{"Hide Rain","PERFORMANCE"},{"Entity Distance","PERFORMANCE"},{"Toggle Sprint","PLAYER"},{"Toggle Sneak","PLAYER"},{"Freelook","PLAYER"},{"Time Changer","WORLD"},{"Weather Changer","WORLD"},{"Waypoints","WORLD"},{"Chunk Borders","WORLD"},{"Waypoint Beacons","WORLD"},{"Scoreboard Customizer","INTERFACE"},{"Tab Customizer","INTERFACE"},{"Chat Timestamps","INTERFACE"},{"Chat Customizer","INTERFACE"},{"Scoreboard Scale","INTERFACE"},{"Tab Scale","INTERFACE"},{"Chat Scale","INTERFACE"},{"GUI Scale","INTERFACE"},{"Menu Blur","INTERFACE"},{"Compact Chat","INTERFACE"},{"Custom Main Menu","INTERFACE"},{"GUI Theme","INTERFACE"},{"Emotes","COSMETICS"},{"Cape Display","COSMETICS"},{"Auto GG","MISC"},{"Sound Modifier","MISC"},{"Click Sounds","MISC"},{"Auto Respawn","MISC"},{"Quick Play","MISC"},{"Session Stats","HUD"},{"Entity Counter","HUD"},{"Crosshair Target","HUD"},{"Armor HUD Compact","HUD"},{"Item Counter","HUD"},{"Pack Display","HUD"},{"Server Brand","HUD"},{"Block Info","HUD"},{"Armor Color","VISUALS"},{"Ping Graph","HUD"},{"Bossbar","HUD"},{"Item Tracker","HUD"},{"Mod Info","HUD"},{"Pumpkin Overlay","VISUALS"},{"Particle Multiplier","PERFORMANCE"},{"Custom Scoreboard","INTERFACE"},{"Custom Tab","INTERFACE"}
  };
  for(String[] e:a)add(e[0],e[0]+" module settings.",Category.valueOf(e[1]));
 }
}
