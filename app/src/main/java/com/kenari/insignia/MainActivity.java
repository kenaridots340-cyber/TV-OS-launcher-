package com.kenari.insignia;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.net.Uri;
import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import android.provider.OpenableColumns;
import android.app.usage.UsageStatsManager;
import android.app.usage.UsageEvents;
import android.os.SystemClock;
import android.database.Cursor;
import java.io.*;
import java.util.*;

public class MainActivity extends Activity {
  private LinearLayout root, rowsHost;
  private FrameLayout frame;
  private String layout="Classic tvOS";
  private int layoutIndex=0;
  private final String[] layouts={"Classic tvOS","Poster Focus","Grid View","Glass Dock","Minimal","Neon Cinema"};
  private final ArrayList<String> appOrder=new ArrayList<>();
  private String homeProfile="Kenari";\n  private boolean cutoffLocked=false;\n  private static final int SCREEN_TIME_CHECK_MS=15000;\n  private Handler screenHandler=new Handler();\n  private Runnable screenCheck;\n  private static final String ZONE="America/Los_Angeles";\n  private static final String[] PROFILE_NAMES={"Baby Dave","Kenari","Mommy"};\n  private static final int[] CUTOFF_MINUTES={15*60,18*60,2*60};
  private static final int SCREEN_TIME_CHECK_MS=15000;
  private Handler screenHandler=new Handler();
  private Runnable screenCheck;
  
  private final String[] wallpaperNames={"Kia Neon City","Android 17 Bubble Glass","Samsung Crystal City","ONN Neon City","Good Things Ahead","Green Crystal Kia City","Custom Wallpaper"};
  private int wallpaperIndex=0;\n  private final int[] wallpaperColors={0xff101c48,0xff15265b,0xff06264a,0xff29104c,0xff101a44,0xff073548};
  private final HashMap<String,String> customNames=new HashMap<>();
  private final HashMap<String,Uri> customIcons=new HashMap<>();
  private final HashSet<String> hidden=new HashSet<>();
  private String selectedPackage="";
  private boolean editing=false;
  private TextView info;
  private final int cyan=0xff29dfff, violet=0xff9b55ff, dark=0xee080d23;

  @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags(128);getWindow().getDecorView().setSystemUiVisibility(5894|1024|512);loadPrefs();home();}
  private void loadPrefs(){
    android.content.SharedPreferences p=getSharedPreferences("f40",0);
    layoutIndex=p.getInt("layout",0);layout=layouts[Math.max(0,Math.min(layoutIndex,5))];
    wallpaperIndex=p.getInt("wallpaper",0);
    homeProfile=p.getString("profile","Kenari");\n    wallpaperIndex=Math.max(0,Math.min(wallpaperIndex,wallpaperNames.length-1));
    try { customNames.putAll((HashMap<String,String>)p.getAll().getOrDefault("customNames",new HashMap<String,String>())); } catch(Exception ignored){}
    for(String k:p.getAll().keySet()){
      if(k.startsWith("name:"))customNames.put(k.substring(5),p.getString(k,""));
      if(k.startsWith("icon:"))try{customIcons.put(k.substring(5),Uri.parse(p.getString(k,"")));}catch(Exception ignored){}
      if(k.startsWith("hidden:")&&p.getBoolean(k,false))hidden.add(k.substring(7));
      if(k.startsWith("order:"))appOrder.add(k.substring(6));
    }
  }
  private void savePrefs(){getSharedPreferences("f40",0).edit().putInt("layout",layoutIndex).putInt("wallpaper",wallpaperIndex).putString("profile",homeProfile).apply();}
  private void saveName(String pkg,String name){getSharedPreferences("f40",0).edit().putString("name:"+pkg,name).apply();}
  private void saveIcon(String pkg,Uri icon){getSharedPreferences("f40",0).edit().putString("icon:"+pkg,icon.toString()).apply();}
  private void saveHidden(String pkg,boolean value){getSharedPreferences("f40",0).edit().putBoolean("hidden:"+pkg,value).apply();}
  private void saveOrder(){android.content.SharedPreferences.Editor e=getSharedPreferences("f40",0).edit();for(String k:e.getAll().keySet())if(k.startsWith("order:"))e.remove(k);for(int i=0;i<appOrder.size();i++)e.putInt("order:"+appOrder.get(i),i);e.apply();}
  private GradientDrawable shape(int color,int stroke,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);d.setStroke(2,stroke);return d;}
  private TextView txt(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextColor(color);t.setTextSize(size);t.setGravity(Gravity.CENTER);return t;}
  private void init(String title){
    frame=new FrameLayout(this);frame.setBackgroundColor(0xff030817);setContentView(frame);
    root=new LinearLayout(this);root.setOrientation(1);root.setPadding(30,18,30,18);frame.addView(root,new FrameLayout.LayoutParams(-1,-1));
    TextView head=txt("INSIGNIA  F40     |     tvOS 27.3  CUSTOM EDITION",23,Color.WHITE);head.setGravity(Gravity.CENTER_VERTICAL);root.addView(head,new LinearLayout.LayoutParams(-1,50));
    TextView sub=txt(title,18,0xffa9deff);root.addView(sub,new LinearLayout.LayoutParams(-1,42));
  }
  private void home(){
    init("TUESDAY  •  1080p FULL HD  •  "+layout);
    ImageView bg=new ImageView(this);Uri custom=Uri.parse(getSharedPreferences("f40",0).getString("customWallpaper","")); if(custom!=null&&!custom.toString().isEmpty()){try{bg.setImageURI(custom);}catch(Exception ex){}}else{bg.setImageDrawable(null);}bg.setBackground(shape(wallpaperColors[Math.min(wallpaperIndex,wallpaperColors.length-1)],cyan,26));bg.setScaleType(ImageView.ScaleType.CENTER_CROP);bg.setAlpha(.70f);
    FrameLayout hero=new FrameLayout(this);hero.setBackground(shape(0xff081635,cyan,26));FrameLayout.LayoutParams hp=new FrameLayout.LayoutParams(-1,0);hp.height=0;
    LinearLayout.LayoutParams hparams=new LinearLayout.LayoutParams(-1,0,1);hparams.bottomMargin=12;
    TextView heroText=txt("KIA\n2012 CARNIVAL  /  SEDONA\nJET BLACK  •  NEON CITY",30,Color.WHITE);
    hero.addView(bg,new FrameLayout.LayoutParams(-1,-1));hero.addView(heroText,new FrameLayout.LayoutParams(-1,-1));root.addView(hero,hparams);
    TextView section=txt("FAVORITES  •  HOLD OK / SELECT FOR APP OPTIONS",14,cyan);root.addView(section,new LinearLayout.LayoutParams(-1,32));
    rowsHost=new LinearLayout(this);rowsHost.setOrientation(1);root.addView(rowsHost,new LinearLayout.LayoutParams(-1,0,1));
    PackageManager pm=getPackageManager();ArrayList<AppInfo> apps=installedApps(pm);
    if(layoutIndex==2){gridApps(apps);}else{dockApps(apps);}
    LinearLayout tools=new LinearLayout(this);tools.setGravity(Gravity.CENTER);tools.setPadding(0,6,0,0);
    addTool(tools,"LAYOUT",()->layoutPicker());addTool(tools,"WALLPAPERS",()->wallpaperPicker());addTool(tools,"ADD APP",()->appPicker());addTool(tools,"ADD ICON",()->pickIcon());addTool(tools,"ADD WALLPAPER",()->pickWallpaper());addTool(tools,"SETTINGS",()->settings());addTool(tools,"TV SETTINGS",()->{try{startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));}catch(Exception ignored){}});
    root.addView(tools,new LinearLayout.LayoutParams(-1,58));
    if(rowsHost.getChildCount()>0 && rowsHost.getChildAt(0) instanceof LinearLayout && ((LinearLayout)rowsHost.getChildAt(0)).getChildCount()>0)((LinearLayout)rowsHost.getChildAt(0)).getChildAt(0).requestFocus();
  }
  private static class AppInfo{String name,pkg;Drawable icon;AppInfo(String n,String p,Drawable i){name=n;pkg=p;icon=i;}}
  private ArrayList<AppInfo> installedApps(PackageManager pm){
    ArrayList<AppInfo> a=new ArrayList<>();
    Intent main=new Intent(Intent.ACTION_MAIN,null);main.addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER);
    List<ResolveInfo> r=pm.queryIntentActivities(main,0);
    if(r==null||r.isEmpty()){main.removeCategory(Intent.CATEGORY_LEANBACK_LAUNCHER);main.addCategory(Intent.CATEGORY_LAUNCHER);r=pm.queryIntentActivities(main,0);}
    HashSet<String> seen=new HashSet<>();
    for(ResolveInfo x:r){String p=x.activityInfo.packageName;if(p.equals(getPackageName())||seen.contains(p)||hidden.contains(p))continue;seen.add(p);String n=customNames.containsKey(p)?customNames.get(p):x.loadLabel(pm).toString();Drawable d=customIcons.containsKey(p)?loadIcon(customIcons.get(p)):x.loadIcon(pm);a.add(new AppInfo(n,p,d));}
    Collections.sort(a,(x,y)->{
      int ix=appOrder.indexOf(x.pkg),iy=appOrder.indexOf(y.pkg);
      if(ix>=0||iy>=0)return (ix<0?9999:ix)-(iy<0?9999:iy);
      return x.name.compareToIgnoreCase(y.name);
    });return a;
  }
  private Drawable loadIcon(Uri u){try{InputStream in=getContentResolver().openInputStream(u);Bitmap b=BitmapFactory.decodeStream(in);if(in!=null)in.close();return new BitmapDrawable(getResources(),b);}catch(Exception e){return null;}}
  private void gridApps(ArrayList<AppInfo> apps){LinearLayout row=null;int col=0;for(AppInfo a:apps){if(col%6==0){row=new LinearLayout(this);rowsHost.addView(row,new LinearLayout.LayoutParams(-1,0,1));}row.addView(appTile(a),new LinearLayout.LayoutParams(0,-1,1));col++;}}
  private void dockApps(ArrayList<AppInfo> apps){
    LinearLayout row=new LinearLayout(this);rowsHost.addView(row,new LinearLayout.LayoutParams(-1,0,1));
    int count=Math.min(apps.size(),7);for(int i=0;i<count;i++)row.addView(appTile(apps.get(i)),new LinearLayout.LayoutParams(0,-1,1));
    if(apps.size()>7){LinearLayout second=new LinearLayout(this);rowsHost.addView(second,new LinearLayout.LayoutParams(-1,0,1));for(int i=7;i<Math.min(apps.size(),14);i++)second.addView(appTile(apps.get(i)),new LinearLayout.LayoutParams(0,-1,1));}
  }
  private View appTile(AppInfo a){
    LinearLayout tile=new LinearLayout(this);tile.setOrientation(1);tile.setGravity(Gravity.CENTER);tile.setPadding(5,5,5,5);tile.setFocusable(true);tile.setFocusableInTouchMode(true);
    tile.setBackground(shape(0xee13244c,0xff5476aa,22));
    ImageView icon=new ImageView(this);icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
    if(a.icon!=null)icon.setImageDrawable(a.icon);else icon.setImageResource(android.R.drawable.sym_def_app_icon);
    tile.addView(icon,new LinearLayout.LayoutParams(-1,0,1));
    TextView name=txt(a.name,13,Color.WHITE);tile.addView(name,new LinearLayout.LayoutParams(-1,28));
    tile.setOnFocusChangeListener((v,f)->{v.setBackground(shape(f?0xff243e80:0xee13244c,f?cyan:0xff5476aa,22));v.setScaleX(f?1.05f:1);v.setScaleY(f?1.05f:1);});
    tile.setOnClickListener(v->launch(a.pkg));
    tile.setOnLongClickListener(v->{selectedPackage=a.pkg;appMenu(a);return true;});
    tile.setOnKeyListener((v,key,e)->{if(e.getAction()==KeyEvent.ACTION_DOWN&&(key==KeyEvent.KEYCODE_MENU||key==KeyEvent.KEYCODE_BUTTON_X)){selectedPackage=a.pkg;appMenu(a);return true;}return false;});
    return tile;
  }
  private void launch(String pkg){try{Intent i=getPackageManager().getLaunchIntentForPackage(pkg);if(i!=null)startActivity(i);else Toast.makeText(this,"No launch activity for app.",0).show();}catch(Exception e){Toast.makeText(this,"Could not open app.",0).show();}}
  private void appMenu(AppInfo a){
    String[] opts={"Open","Rename","Change app icon","Move","Move to Other Apps","Hide","App info","Uninstall","Reset Layout"};
    new AlertDialog.Builder(this).setTitle(a.name).setItems(opts,(d,w)->{
      switch(w){case 0:launch(a.pkg);break;case 1:renameApp(a);break;case 2:chooseIcon(a.pkg);break;case 3:moveApp(a);break;case 4:Toast.makeText(this,"App remains available in All Apps.",0).show();break;case 5:hidden.add(a.pkg);saveHidden(a.pkg,true);home();break;case 6:try{startActivity(new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,Uri.parse("package:"+a.pkg)));}catch(Exception ignored){}break;case 7:try{startActivity(new Intent(Intent.ACTION_DELETE,Uri.parse("package:"+a.pkg)));}catch(Exception ignored){}break;case 8:layoutIndex=0;savePrefs();home();break;}
    }).show();
  }
  private void renameApp(AppInfo a){EditText e=new EditText(this);e.setText(a.name);new AlertDialog.Builder(this).setTitle("Rename app").setView(e).setPositiveButton("Save",(d,w)->{customNames.put(a.pkg,e.getText().toString());saveName(a.pkg,e.getText().toString());home();}).setNegativeButton("Cancel",null).show();}
  private boolean isCutoffActive(){
    int p=profileIndex(homeProfile);
    if(p<0)return false;
    Calendar now=Calendar.getInstance(TimeZone.getTimeZone(ZONE));
    int current=now.get(Calendar.HOUR_OF_DAY)*60+now.get(Calendar.MINUTE);
    int start=CUTOFF_HOUR[p]*60+CUTOFF_MINUTE[p];
    int max=CUTOFF_MAX_HOUR[p]*60+CUTOFF_MAX_MINUTE[p];
    int effective=start;
    if(p==2)effective=getSharedPreferences("f40",0).getInt("mommyExtendedUntil",start);
    if(p==2 && current>=start && current<effective)return false;
    return p==2 ? (current>=effective && current<start) : current>=start || current<start-720;
  }
  private int profileIndex(String name){
    for(int i=0;i<PROFILE_NAMES.length;i++)if(PROFILE_NAMES[i].equals(name))return i;
    return -1;
  }
  private String cutoffDescription(int p){
    String[] times={"3:00 PM","6:00 PM","2:00 AM"};
    String[] limits={"No extension permitted","No extension permitted","Mommy may extend to 4:00 AM"};
    return times[p]+" Pacific time\\n"+limits[p];
  }
  private void showCutoffLock(){
    cutoffLocked=true;
    init("HOUSEHOLD SCREEN-TIME CUTOFF");
    TextView title=txt("SCREEN TIME\nIS OVER",36,Color.WHITE);
    root.addView(title,new LinearLayout.LayoutParams(-1,0,1));
    TextView msg=txt(homeProfile+" • "+cutoffDescription(Math.max(0,profileIndex(homeProfile))),22,0xffb8d8ff);
    root.addView(msg,new LinearLayout.LayoutParams(-1,90));
    Button mommy=new Button(this);
    mommy.setText("MOMMY: EXTEND TO 4:00 AM");
    mommy.setAllCaps(false);
    mommy.setOnClickListener(v->{
      if(!"Mommy".equals(homeProfile)){Toast.makeText(this,"Only Mommy can extend this cutoff.",0).show();return;}
      Calendar n=Calendar.getInstance(TimeZone.getTimeZone(ZONE));
      int start=2*60;
      int max=4*60;
      getSharedPreferences("f40",0).edit().putInt("mommyExtendedUntil",max).apply();
      cutoffLocked=false;home();
    });
    if("Mommy".equals(homeProfile))root.addView(mommy,new LinearLayout.LayoutParams(-1,64));
    Button exit=new Button(this);exit.setText("RETURN TO TV HOME");exit.setAllCaps(false);
    exit.setOnClickListener(v->{if(isCutoffActive())showCutoffLock();else{cutoffLocked=false;home();}});
    root.addView(exit,new LinearLayout.LayoutParams(-1,64));
    root.setFocusableInTouchMode(true);root.requestFocus();
  }
  private void startScreenTimeMonitor(){
    if(screenCheck!=null)screenHandler.removeCallbacks(screenCheck);
    screenCheck=()->{
      if(isCutoffActive()){showCutoffLock();}
      else if(cutoffLocked){cutoffLocked=false;home();}
      screenHandler.postDelayed(screenCheck,SCREEN_TIME_CHECK_MS);
    };
    screenHandler.postDelayed(screenCheck,SCREEN_TIME_CHECK_MS);
  }
  @Override protected void onResume(){super.onResume();startScreenTimeMonitor();if(isCutoffActive())showCutoffLock();}
  @Override protected void onPause(){super.onPause();if(screenCheck!=null)screenHandler.removeCallbacks(screenCheck);}
  private void addTool(LinearLayout row,String title,Runnable r){Button b=new Button(this);b.setText(title);b.setTextSize(10);b.setAllCaps(false);b.setTextColor(Color.WHITE);b.setBackground(shape(0xff101e43,violet,18));b.setOnClickListener(v->r.run());row.addView(b,new LinearLayout.LayoutParams(0,-1,1));}
  private void layoutPicker(){new AlertDialog.Builder(this).setTitle("Choose Home Layout").setSingleChoiceItems(layouts,layoutIndex,(d,w)->{layoutIndex=w;layout=layouts[w];savePrefs();d.dismiss();home();}).setNegativeButton("Cancel",null).show();}
  private void wallpaperPicker(){
    String[] choices=wallpaperNames;
    new AlertDialog.Builder(this).setTitle("Choose Wallpaper").setItems(choices,(d,w)->{
      if(w==choices.length-1){pickWallpaper();return;}
      wallpaperIndex=w;getSharedPreferences("f40",0).edit().remove("customWallpaper").apply();savePrefs();home();
    }).setNeutralButton("Import wallpaper",(d,w)->pickWallpaper()).show();
  }
  private void settings(){new AlertDialog.Builder(this).setTitle("Insignia F40 Settings").setItems(new String[]{"Choose launcher / Home app","TV Settings","Layouts","Wallpapers","Add application shortcut","Import custom icon","Import custom wallpaper","Screen-time profiles / cutoffs","Reset hidden apps"},(d,w)->{switch(w){case 0:try{startActivity(new Intent("android.settings.HOME_SETTINGS"));}catch(Exception e){new AlertDialog.Builder(this).setMessage("Open Fire TV Settings → Applications → Default Applications → Home app (only shown on firmware that supports launcher selection).").setPositiveButton("OK",null).show();}break;case 1:try{startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));}catch(Exception ignored){}break;case 2:layoutPicker();break;case 3:wallpaperPicker();break;case 4:appPicker();break;case 5:pickIcon();break;case 6:pickWallpaper();break;case 7:screenTimeSettings();break;case 8:hidden.clear();for(String k:getSharedPreferences("f40",0).getAll().keySet())if(k.startsWith("hidden:"))getSharedPreferences("f40",0).edit().remove(k).apply();home();break;}}).show();}
  private void appPicker(){ArrayList<AppInfo>a=installedApps(getPackageManager());String[] n=new String[a.size()];for(int i=0;i<a.size();i++)n[i]=a.get(i).name;new AlertDialog.Builder(this).setTitle("Add installed app").setItems(n,(d,w)->launch(a.get(w).pkg)).setNegativeButton("Close",null).show();}
  private void chooseIcon(String pkg){selectedPackage=pkg;Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("image/*");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,10);}
  private void pickIcon(){ArrayList<AppInfo>a=installedApps(getPackageManager());String[]n=new String[a.size()];for(int i=0;i<a.size();i++)n[i]=a.get(i).name;new AlertDialog.Builder(this).setTitle("Choose app for custom icon").setItems(n,(d,w)->chooseIcon(a.get(w).pkg)).show();}
  private void pickWallpaper(){Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("image/*");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,11);}
  @Override protected void onActivityResult(int req,int res,Intent data){super.onActivityResult(req,res,data);if(res!=RESULT_OK||data==null||data.getData()==null)return;Uri u=data.getData();try{getContentResolver().takePersistableUriPermission(u,Intent.FLAG_GRANT_READ_URI_PERMISSION);}catch(Exception ignored){}if(req==10){customIcons.put(selectedPackage,u);saveIcon(selectedPackage,u);home();}if(req==11){getSharedPreferences("f40",0).edit().putString("customWallpaper",u.toString()).apply();wallpaperIndex=0;home();Toast.makeText(this,"Custom wallpaper applied.",0).show();}}
  private void moveApp(AppInfo app){
    ArrayList<AppInfo> apps=installedApps(getPackageManager());
    String[] names=new String[apps.size()];for(int i=0;i<apps.size();i++)names[i]=apps.get(i).name;
    new AlertDialog.Builder(this).setTitle("Move "+app.name+" before…").setItems(names,(d,w)->{
      appOrder.remove(app.pkg);int pos=appOrder.indexOf(apps.get(w).pkg);if(pos<0)pos=appOrder.size();appOrder.add(Math.min(pos,appOrder.size()),app.pkg);saveOrder();home();
    }).setNegativeButton("Cancel",null).show();
  }
  private int profileIndex(String profile){for(int i=0;i<PROFILE_NAMES.length;i++)if(PROFILE_NAMES[i].equals(profile))return i;return -1;}
  private boolean isCutoffActive(){
    int p=profileIndex(homeProfile); if(p<0)return false;
    Calendar now=Calendar.getInstance(TimeZone.getTimeZone(ZONE));
    int cur=now.get(Calendar.HOUR_OF_DAY)*60+now.get(Calendar.MINUTE);
    int cutoff=CUTOFF_MINUTES[p];
    if(p==2){
      int ext=getSharedPreferences("f40",0).getInt("mommyExtendedUntil",-1);
      if(ext>=0)cutoff=ext;
      return cur>=cutoff;
    }
    return cur>=cutoff;
  }
  private void showCutoffLock(){
    cutoffLocked=true;init("HOUSEHOLD SCREEN-TIME CUTOFF");
    TextView title=txt("SCREEN TIME\nIS OVER",38,Color.WHITE);
    root.addView(title,new LinearLayout.LayoutParams(-1,0,1));
    String when=homeProfile.equals("Baby Dave")?"3:00 PM":homeProfile.equals("Kenari")?"6:00 PM":"2:00 AM";
    TextView msg=txt(homeProfile+" • cutoff "+when+" Pacific",24,0xffb8d8ff);
    root.addView(msg,new LinearLayout.LayoutParams(-1,90));
    if("Mommy".equals(homeProfile)){
      Button extend=new Button(this);extend.setText("MOMMY: EXTEND TO 4:00 AM");extend.setAllCaps(false);
      extend.setOnClickListener(v->{getSharedPreferences("f40",0).edit().putInt("mommyExtendedUntil",4*60).apply();cutoffLocked=false;home();});
      root.addView(extend,new LinearLayout.LayoutParams(-1,64));
    }
    TextView note=txt("Only the selected in-app profile is locked. Fire OS parental controls are required for system-wide enforcement.",16,0xffaab4d0);
    root.addView(note,new LinearLayout.LayoutParams(-1,80));
    root.setFocusableInTouchMode(true);root.requestFocus();
  }
  private void startScreenTimeMonitor(){
    if(screenCheck!=null)screenHandler.removeCallbacks(screenCheck);
    screenCheck=()->{if(isCutoffActive())showCutoffLock();else if(cutoffLocked){cutoffLocked=false;home();}screenHandler.postDelayed(screenCheck,SCREEN_TIME_CHECK_MS);};
    screenHandler.postDelayed(screenCheck,SCREEN_TIME_CHECK_MS);
  }
  @Override protected void onResume(){super.onResume();startScreenTimeMonitor();if(isCutoffActive())showCutoffLock();}
  @Override protected void onPause(){super.onPause();if(screenCheck!=null)screenHandler.removeCallbacks(screenCheck);}
  private void screenTimeSettings(){
    String[] profiles={"Baby Dave — 3:00 PM PT","Kenari — 6:00 PM PT","Mommy — 2:00 AM PT"};
    new AlertDialog.Builder(this).setTitle("Household screen-time cutoffs").setItems(profiles,(d,w)->{
      homeProfile=PROFILE_NAMES[w];savePrefs();
      if(w==2){
        new AlertDialog.Builder(this).setTitle("Mommy cutoff").setMessage("Normal cutoff: 2:00 AM Pacific. Mommy may extend to 4:00 AM.")
          .setPositiveButton("Extend to 4:00 AM",(x,y)->{getSharedPreferences("f40",0).edit().putInt("mommyExtendedUntil",4*60).apply();home();})
          .setNegativeButton("Keep 2:00 AM",(x,y)->{getSharedPreferences("f40",0).edit().remove("mommyExtendedUntil").apply();home();}).show();
      }else{
        getSharedPreferences("f40",0).edit().remove("mommyExtendedUntil").apply();
        new AlertDialog.Builder(this).setTitle(PROFILE_NAMES[w]).setMessage(w==0?"3:00 PM Pacific. No extension allowed.":"6:00 PM Pacific. No extension allowed.")
          .setPositiveButton("Activate profile",(x,y)->home()).show();
      }
    }).setNegativeButton("Cancel",null).show();
  }
  @Override public boolean dispatchKeyEvent(KeyEvent e){
    if(e.getAction()==KeyEvent.ACTION_DOWN){if(e.getKeyCode()==KeyEvent.KEYCODE_HOME)return super.dispatchKeyEvent(e);if(e.getKeyCode()==KeyEvent.KEYCODE_BACK){home();return true;}if(e.getKeyCode()==KeyEvent.KEYCODE_MENU){if(selectedPackage!=null&&!selectedPackage.isEmpty()){try{ApplicationInfo ai=getPackageManager().getApplicationInfo(selectedPackage,0);appMenu(new AppInfo(ai.loadLabel(getPackageManager()).toString(),selectedPackage,ai.loadIcon(getPackageManager())));return true;}catch(Exception ignored){}}}}
    return super.dispatchKeyEvent(e);
  }
}
