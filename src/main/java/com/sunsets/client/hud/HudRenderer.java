package com.sunsets.client.hud;
import com.sunsets.client.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.Base64;
public class HudRenderer {
 private DynamicTexture icon;private String lastIcon="";private int spoof;private long next;
 @SubscribeEvent public void render(RenderGameOverlayEvent.Post e){if(e.type!=RenderGameOverlayEvent.ElementType.ALL)return;Minecraft mc=Minecraft.getMinecraft();if(mc.thePlayer==null||mc.theWorld==null)return;
  ClientModule f=SunsetsClient.MODULES.get("FPS Spoofer");int value=Minecraft.getDebugFPS();
  if(f!=null&&f.enabled){if(System.currentTimeMillis()>next||spoof==0){spoof=300+(int)(Math.random()*301);next=System.currentTimeMillis()+850;}value=spoof;}
  String s="FPS "+value;Gui.drawRect(7,7,18+mc.fontRendererObj.getStringWidth(s),23,0x990D1524);mc.fontRendererObj.drawStringWithShadow(s,11,11,0xFFFFFF);
  ClientModule m=SunsetsClient.MODULES.get("Server Address");if(m!=null&&m.enabled&&!mc.isSingleplayer()&&mc.getCurrentServerData()!=null)drawServer(mc,mc.getCurrentServerData());
 }
 private void drawServer(Minecraft mc,ServerData d){String address=d.serverIP==null?"":d.serverIP;String b64=d.getBase64EncodedIconData();if(b64!=null&&!b64.equals(lastIcon))try{BufferedImage im=ImageIO.read(new ByteArrayInputStream(Base64.getDecoder().decode(b64)));if(im!=null){icon=new DynamicTexture(im);lastIcon=b64;}}catch(Exception ex){icon=null;}
  int x=8,y=29,w=Math.min(285,mc.fontRendererObj.getStringWidth(address)+56);Gui.drawRect(x+7,y,x+w-7,y+38,0xB8121A2A);Gui.drawRect(x,y+7,x+w,y+31,0xB8121A2A);
  if(icon!=null){mc.getTextureManager().bindTexture(mc.getTextureManager().getDynamicTextureLocation("sunsets_server_icon",icon));GlStateManager.color(1,1,1,1);Gui.drawModalRectWithCustomSizedTexture(x+7,y+7,0,0,24,24,24,24);}else{Gui.drawRect(x+7,y+7,x+31,y+31,0xFF30415E);mc.fontRendererObj.drawString("S",x+16,y+15,0xFFFFFF);}
  mc.fontRendererObj.drawStringWithShadow(d.serverName==null?"SERVER":d.serverName,x+38,y+7,0xFFFFFF);mc.fontRendererObj.drawStringWithShadow(address,x+38,y+21,0xFFB9C7D9);
 }
}
