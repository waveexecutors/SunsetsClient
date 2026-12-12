package com.sunsets.client.modules;
import com.sunsets.client.*;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
public class Auto360 {
 public static boolean humanized=true;
 public static int durationTicks=6,cooldownMs=500;
 private static long last;
 private static float yaw;
 private static int tick;
 private static boolean active;
 @SubscribeEvent public void attack(AttackEntityEvent e){
  Minecraft mc=Minecraft.getMinecraft(); ClientModule m=SunsetsClient.MODULES.get("Auto360");
  if(mc.thePlayer==null||e.entityPlayer!=mc.thePlayer||m==null||!m.enabled)return;
  long now=System.currentTimeMillis();if(now-last<cooldownMs)return;
  last=now;yaw=mc.thePlayer.rotationYaw;tick=0;active=true;
 }
 public static void tick(){
  Minecraft mc=Minecraft.getMinecraft();if(!active||mc.thePlayer==null)return;
  int d=Math.max(2,durationTicks);float p=Math.min(1f,(float)++tick/d);
  float v=humanized?(p<.5f?4*p*p*p:1-(float)Math.pow(-2*p+2,3)/2):p;
  mc.thePlayer.rotationYaw=yaw+360f*v;
  if(tick>=d){mc.thePlayer.rotationYaw=yaw+360f;active=false;}
 }
}
