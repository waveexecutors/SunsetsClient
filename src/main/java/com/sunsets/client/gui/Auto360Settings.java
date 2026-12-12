package com.sunsets.client.gui;
import com.sunsets.client.SunsetsClient;
import com.sunsets.client.modules.Auto360;
import net.minecraft.client.gui.*;
import java.io.IOException;
public class Auto360Settings extends GuiScreen {
 private final GuiScreen parent;
 public Auto360Settings(GuiScreen p){parent=p;}
 public void initGui(){buttonList.clear();buttonList.add(new GuiButton(1,width/2-100,height/2-50,200,20,"Humanized: "+(Auto360.humanized?"ON":"OFF")));buttonList.add(new GuiButton(2,width/2-100,height/2-20,200,20,"Duration: "+Auto360.durationTicks+" ticks"));buttonList.add(new GuiButton(3,width/2-100,height/2+10,200,20,"Cooldown: "+Auto360.cooldownMs+" ms"));buttonList.add(new GuiButton(4,width/2-100,height/2+50,200,20,"Back"));}
 protected void actionPerformed(GuiButton b)throws IOException{if(b.id==1)Auto360.humanized=!Auto360.humanized;if(b.id==2)Auto360.durationTicks=Auto360.durationTicks>=20?2:Auto360.durationTicks+2;if(b.id==3)Auto360.cooldownMs=Auto360.cooldownMs>=1500?100:Auto360.cooldownMs+100;if(b.id==4){SunsetsClient.CONFIG.save();mc.displayGuiScreen(parent);return;}initGui();}
 public void drawScreen(int x,int y,float p){drawDefaultBackground();drawCenteredString(fontRendererObj,"AUTO360 SETTINGS",width/2,height/2-85,0xFFFFFF);super.drawScreen(x,y,p);}
 public boolean doesGuiPauseGame(){return false;}
}
