package dev.eltex.tiles;
import org.json.JSONObject;
public class Tile {
 public static final String APP="app",SETTINGS="settings",PHOTO="photo",EMPTY="empty";
 public String kind=APP,pkg="",photo="",shape="Heart";public int cols=1,rows=1,col=0,row=0;
 public Tile(){}public Tile(String k,String p){kind=k;pkg=p;}
 JSONObject json(){JSONObject o=new JSONObject();try{o.put("k",kind);o.put("p",pkg);o.put("f",photo);o.put("h",shape);o.put("c",cols);o.put("r",rows);o.put("x",col);o.put("y",row);}catch(Exception ignored){}return o;}
 static Tile parse(JSONObject o){Tile t=new Tile();t.kind=o.optString("k",APP);t.pkg=o.optString("p","");t.photo=o.optString("f","");t.shape=o.optString("h","Heart");t.cols=Math.max(1,Math.min(4,o.optInt("c",1)));t.rows=Math.max(1,Math.min(2,o.optInt("r",1)));t.col=Math.max(0,Math.min(3,o.optInt("x",0)));t.row=Math.max(0,Math.min(3,o.optInt("y",0)));return t;}
}
