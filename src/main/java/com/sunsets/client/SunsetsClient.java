package com.sunsets.client;
import com.sunsets.client.gui.SunsetsMenu;
import com.sunsets.client.hud.HudRenderer;
import com.sunsets.client.config.ConfigManager;
import com.sunsets.client.modules.Auto360;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;
@Mod(modid="sunsetsclient",name="Sunsets Client",version="0.1.0",acceptedMinecraftVersions="[1.8.9]")
public class SunsetsClient {
 public static final Minecraft MC=Minecraft.getMinecraft();
 public static final ModuleManager MODULES=new ModuleManager();
 public static final ConfigManager CONFIG=new ConfigManager();
 private KeyBinding key;
 @Mod.EventHandler public void init(FMLInitializationEvent e){MODULES.init();CONFIG.load();key=new KeyBinding("Sunsets Client Menu",Keyboard.KEY_J,"Sunsets Client");ClientRegistry.registerKeyBinding(key);MinecraftForge.EVENT_BUS.register(this);MinecraftForge.EVENT_BUS.register(new HudRenderer());MinecraftForge.EVENT_BUS.register(new Auto360());}
 @SubscribeEvent public void key(InputEvent.KeyInputEvent e){if(key!=null&&key.isPressed()&&MC.thePlayer!=null)MC.displayGuiScreen(new SunsetsMenu());}
 @SubscribeEvent public void pauseInit(GuiScreenEvent.InitGuiEvent.Post e){if(e.gui instanceof net.minecraft.client.gui.GuiIngameMenu)e.buttonList.add(new net.minecraft.client.gui.GuiButton(8172,e.gui.width/2-100,e.gui.height/4+96,200,20,"Sunsets Client"));}
 @SubscribeEvent public void pauseClick(GuiScreenEvent.ActionPerformedEvent.Post e){if(e.gui instanceof net.minecraft.client.gui.GuiIngameMenu&&e.button.id==8172)MC.displayGuiScreen(new SunsetsMenu());}
 @SubscribeEvent public void tick(TickEvent.ClientTickEvent e){if(e.phase==TickEvent.Phase.END)Auto360.tick();}
}
