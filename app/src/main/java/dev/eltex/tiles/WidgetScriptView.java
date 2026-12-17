package dev.eltex.tiles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.util.Log;
import java.io.File;
import java.security.MessageDigest;
import java.io.FileInputStream;
import bsh.Interpreter;

/** Executes one explicitly-confirmed user script and renders its canvas output. */
public final class WidgetScriptView extends View {
  private final File script;
  private final int primary, surface, text;
  private final String shapeType;
  private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
  public WidgetScriptView(Context context, File file, int primaryColor, int surfaceColor, int textColor, String shape) {
    super(context); script=file; primary=primaryColor; surface=surfaceColor; text=textColor; shapeType=shape;
    setLayerType(View.LAYER_TYPE_SOFTWARE, null);
  }
  public static String sha256(File file) throws Exception {
    MessageDigest digest=MessageDigest.getInstance("SHA-256"); FileInputStream in=new FileInputStream(file);
    try { byte[] buf=new byte[8192]; int n; while((n=in.read(buf))>0) digest.update(buf,0,n); } finally { in.close(); }
    StringBuilder out=new StringBuilder(); for(byte b:digest.digest()) out.append(String.format(java.util.Locale.US,"%02x",b&255)); return out.toString();
  }
  @Override protected void onDraw(Canvas canvas) {
    super.onDraw(canvas); int w=getWidth(), h=getHeight(); if(w<=0||h<=0)return;
    Path clip=new Path(); float radius=Math.min(w,h)*.14f;
    if("CAPSULE".equals(shapeType)) clip.addRoundRect(new RectF(0,0,w,h),h/2f,h/2f,Path.Direction.CW);
    else if("SCALLOP".equals(shapeType)){for(int i=0;i<=240;i++){double a=i*Math.PI*2/240;float r=(float)(Math.min(w,h)*(.46+.045*Math.sin(12*a)));float x=w/2f+(float)Math.cos(a)*r,y=h/2f+(float)Math.sin(a)*r;if(i==0)clip.moveTo(x,y);else clip.lineTo(x,y);}clip.close();}
    else if("ROUNDED_SQUARE".equals(shapeType))clip.addRoundRect(new RectF(0,0,w,h),Math.min(w,h)*.22f,Math.min(w,h)*.22f,Path.Direction.CW);
    else clip.addRect(0,0,w,h,Path.Direction.CW);
    int save=canvas.save(); canvas.clipPath(clip); canvas.drawColor(surface);
    try {
      Interpreter interpreter=new Interpreter();
      interpreter.set("canvas",canvas); interpreter.set("paint",paint); interpreter.set("width",w); interpreter.set("height",h);
      interpreter.set("shapeType",shapeType); interpreter.set("clipPath",clip); interpreter.set("primaryColor",primary); interpreter.set("surfaceColor",surface); interpreter.set("textColor",text);
      interpreter.source(script.getAbsolutePath()); Log.i("TilesOnTiles","Widget rendered: "+script.getName()+" "+w+"x"+h);
    } catch(Throwable error) {
      Log.e("TilesOnTiles","Widget script failed: "+script.getName(),error);
      paint.setStyle(Paint.Style.FILL); paint.setColor(0xffffb4ab); paint.setTextSize(Math.max(14,Math.min(w,h)*.07f));
      canvas.drawText("Ошибка виджета: "+error.getClass().getSimpleName(),8,Math.max(24,h/2f),paint);
    } finally {canvas.restoreToCount(save);}
  }
}
