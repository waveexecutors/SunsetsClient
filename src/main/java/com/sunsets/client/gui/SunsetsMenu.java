package com.sunsets.client.gui;
import com.sunsets.client.*;
import net.minecraft.client.gui.*;
import java.io.IOException;
import java.util.*;
public class SunsetsMenu extends GuiScreen {
 private Category category=Category.ALL;private int scroll;private List<ClientModule> visible=new ArrayList<ClientModule>();private int px,py,pw=690,ph=410;
 public void initGui(){rebuild();}
 private void rebuild(){buttonList.clear();visible.clear();px=(width-pw)/2;py=(height-ph)/2;int y=py+70;
  for(Category c:Category.values()){buttonList.add(new GuiButton(100+c.ordinal(),px+14,y,126,21,c.label));y+=24;}
  for(ClientModule m:SunsetsClient.MODULES.modules)if(category==Category.ALL||m.category==category)visible.add(m);
  int yy=py+78;for(int i=scroll;i<visible.size()&&yy<py+ph-48;i++){ClientModule m=visible.get(i);buttonList.add(new GuiButton(300+i,px+160,yy,320,22,m.name+(m.enabled?"  ON":"  OFF")));yy+=26;}
  if(category==Category.MID_CHEAT)buttonList.add(new GuiButton(901,px+490,py+78,170,22,"Auto360 Settings"));
  buttonList.add(new GuiButton(900,px+pw-92,py+ph-32,76,20,"Done"));
 }
 public void drawScreen(int mx,int my,float pt){drawDefaultBackground();Gui.drawRect(0,0,width,height,0x99050A13);Gui.drawRect(px,py,px+pw,py+ph,0xF0121A2A);Gui.drawRect(px,py,px+pw,py+55,0xFF1A2942);drawString(fontRendererObj,"SUNSETS",px+22,py+17,0xFFFFFF);drawString(fontRendererObj,"CLIENT  /  FORGE 1.8.9",px+112,py+20,0xFF9AAAC2);drawString(fontRendererObj,"MODS",px+160,py+62,0xFFFFFF);super.drawScreen(mx,my,pt);}
 protected void actionPerformed(GuiButton b)throws IOException{if(b.id>=100&&b.id<200){category=Category.values()[b.id-100];scroll=0;rebuild();return;}if(b.id==900){SunsetsClient.CONFIG.save();mc.displayGuiScreen(null);return;}if(b.id==901){mc.displayGuiScreen(new Auto360Settings(this));return;}if(b.id>=300){int i=b.id-300;if(i>=0&&i<visible.size()){visible.get(i).enabled=!visible.get(i).enabled;rebuild();}}}
 public void handleMouseInput()throws IOException{super.handleMouseInput();int d=org.lwjgl.input.Mouse.getEventDWheel();if(d!=0){scroll=Math.max(0,Math.min(Math.max(0,visible.size()-1),scroll+(d<0?3:-3)));rebuild();}}
 public boolean doesGuiPauseGame(){return false;}
}
