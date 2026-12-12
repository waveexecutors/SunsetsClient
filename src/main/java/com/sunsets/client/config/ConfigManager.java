package com.sunsets.client.config;
import com.sunsets.client.*;
import com.sunsets.client.modules.Auto360;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.*;
public class ConfigManager {
 private File file(){File d=new File(SunsetsClient.MC.mcDataDir,"config");if(!d.exists())d.mkdirs();return new File(d,"sunsetsclient.json");}
 public void load(){File f=file();if(!f.exists())return;try{
  JSONObject r=(JSONObject)new JSONParser().parse(new FileReader(f));JSONObject en=(JSONObject)r.get("enabled");
  if(en!=null)for(ClientModule m:SunsetsClient.MODULES.modules){Object v=en.get(m.name);if(v instanceof Boolean)m.enabled=((Boolean)v).booleanValue();}
  JSONObject a=(JSONObject)r.get("auto360");if(a!=null){Auto360.humanized=!Boolean.FALSE.equals(a.get("humanized"));if(a.get("duration") instanceof Number)Auto360.durationTicks=((Number)a.get("duration")).intValue();if(a.get("cooldown") instanceof Number)Auto360.cooldownMs=((Number)a.get("cooldown")).intValue();}
 }catch(Exception e){System.err.println("[Sunsets] Config load: "+e.getMessage());}}
 public void save(){try{JSONObject r=new JSONObject(),en=new JSONObject(),a=new JSONObject();for(ClientModule m:SunsetsClient.MODULES.modules)en.put(m.name,Boolean.valueOf(m.enabled));a.put("humanized",Boolean.valueOf(Auto360.humanized));a.put("duration",Integer.valueOf(Auto360.durationTicks));a.put("cooldown",Integer.valueOf(Auto360.cooldownMs));r.put("enabled",en);r.put("auto360",a);FileWriter w=new FileWriter(file());w.write(r.toJSONString());w.close();}catch(Exception e){e.printStackTrace();}}
}
