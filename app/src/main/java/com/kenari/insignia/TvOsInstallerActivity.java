package com.kenari.insignia;
import android.app.*;import android.os.*;import android.content.*;import android.graphics.Color;import android.graphics.drawable.GradientDrawable;import android.view.*;import android.widget.*;
public class TvOsInstallerActivity extends Activity{
  LinearLayout page;
  GradientDrawable panel(int c,int stroke){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(24);d.setStroke(2,stroke);return d;}
  TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(17);return t;}
  Button button(String s,Runnable r){Button b=new Button(this);b.setText(s);b.setAllCaps(false);b.setTextColor(Color.WHITE);b.setTextSize(18);b.setBackground(panel(0xff172b58,0xff35dfff));b.setOnClickListener(v->r.run());return b;}
  void add(String s,int h){page.addView(text(s,20,Color.WHITE),new LinearLayout.LayoutParams(-1,h));}
  @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().getDecorView().setSystemUiVisibility(5894|1024|512);page=new LinearLayout(this);page.setPadding(35,20,35,20);page.setOrientation(1);page.setBackgroundColor(0xff050916);setContentView(page);
    add("INSIGNIA F40  •  tvOS CUSTOM EDITION",32);
    add("VERSION 27.3  |  1920 × 1080 FULL HD",45);
    TextView desc=text("TVOS INSTALLER\nPrepare the launcher, household screen-time controls, remote navigation and custom TV appearance.",25,Color.WHITE);desc.setBackground(panel(0xff101c43,0xff9b55ff));page.addView(desc,new LinearLayout.LayoutParams(-1,0,1));
    Button start=button("OPEN tvOS HOME",()->{startActivity(new Intent(this,MainActivity.class));finish();});page.addView(start,new LinearLayout.LayoutParams(-1,65));
    Button home=button("SET DEFAULT HOME APP",()->{try{startActivity(new Intent("android.settings.HOME_SETTINGS"));}catch(Exception e){new AlertDialog.Builder(this).setMessage("On Fire TV, open Settings → Applications → Default Applications → Home app, if your Fire OS version provides this option. Some Fire TV firmware does not permit third-party default launchers.").setPositiveButton("OK",null).show();}});page.addView(home,new LinearLayout.LayoutParams(-1,65));
    Button tv=button("TV SETTINGS",()->{try{startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));}catch(Exception ignored){}});page.addView(tv,new LinearLayout.LayoutParams(-1,65));
    Button time=button("HOUSEHOLD SCREEN TIME",()->{startActivity(new Intent(this,MainActivity.class).putExtra("openScreenTime",true));});page.addView(time,new LinearLayout.LayoutParams(-1,65));
    add("Screen-time schedule: Baby Dave 3:00 PM PT • Kenari 6:00 PM PT • Mommy 2:00 AM PT (extendable to 4:00 AM).",65);
  }
}