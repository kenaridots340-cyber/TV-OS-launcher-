package com.kenari.insignia;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends Activity {
    private LinearLayout root;
    private int cyan = Color.rgb(48, 220, 255);
    private int white = Color.WHITE;
    private final String[][] wallpapers = {
        {"TCL 75Q51K — Kia Crystal City","7680 × 4320","Artwork preview supplied; badge/source artwork needs confirmation."},
        {"Mommy ONN 55 — ONN Neon City","6144 × 3456","Uploaded preview used; preview file itself is 1536 × 864."},
        {"Kenari ONN 50 — GOOD THINGS AHEAD","5117 × 2880","Uploaded preview used; preview file itself is 1536 × 864."},
        {"Kitchen ONN 32 — Android 17 Bubbles","1920 × 1080","Recorded TV wallpaper; uploaded preview used."},
        {"Baby Dave Insignia F20 — Kia Futuristic City","3840 × 2160","Recorded wallpaper entry. Its distinct original artwork was not in this upload."}
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        showHome();
    }

    private TextView text(String value, int size, int color) {
        TextView v = new TextView(this); v.setText(value); v.setTextSize(size);
        v.setTextColor(color); v.setGravity(Gravity.CENTER_VERTICAL);
        v.setPadding(18, 12, 18, 12); return v;
    }
    private Button button(String label, Runnable action) {
        Button b = new Button(this); b.setText(label); b.setTextSize(17);
        b.setTextColor(white); b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(22,42,91)));
        b.setFocusable(true); b.setOnClickListener(v -> action.run());
        b.setOnFocusChangeListener((v, focused) -> v.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(focused ? Color.rgb(16,120,174) : Color.rgb(22,42,91))));
        return b;
    }
    private void base(String title, String subtitle) {
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(32, 20, 32, 24); root.setBackgroundColor(Color.rgb(5,10,30));
        setContentView(root);
        root.addView(text("INSIGNIA F40   •   tvOS 27.2 CUSTOM EDITION", 22, cyan));
        root.addView(text(title, 30, white));
        root.addView(text(subtitle, 15, Color.LTGRAY));
    }
    private void addMenu(LinearLayout target) {
        target.addView(button("⌂  Home", this::showHome));
        target.addView(button("◎  Cyber Browser", this::showBrowser));
        target.addView(button("▧  TV Wallpapers", this::showWallpapers));
    }
    private void showHome() {
        base("A brighter home screen.", "Unofficial tvOS-inspired Android TV interface • 1080p layout");
        TextView car = text("JET BLACK KIA CARNIVAL / SEDONA  •  NEON CITY", 20, white);
        car.setBackgroundColor(Color.rgb(18,38,82)); car.setMinHeight(110); root.addView(car);
        root.addView(text("Choose a section", 20, cyan));
        root.addView(button("▶  TV & Streaming", () -> launchUrl("https://www.youtube.com/")));
        root.addView(button("◎  Cyber Browser", this::showBrowser));
        root.addView(button("▧  Five Official TV Wallpaper Records", this::showWallpapers));
        root.addView(button("▦  Apps & App Library", () -> showInfo("Apps", "Your installed Android TV apps remain installed in Fire OS. This section is a launcher shortcut list.")));
        root.addView(button("⚙  Settings", () -> showInfo("Settings", "Use Fire TV system settings for Wi-Fi, display, device and application permissions.")));
        root.addView(text("Focus items with the remote and press Select. This app does not replace Apple tvOS or the Fire OS system.", 13, Color.LTGRAY));
    }
    private void showInfo(String title, String message) {
        base(title, message); addMenu(root);
    }
    private void showWallpapers() {
        base("TV Wallpaper Gallery", "Five saved TV wallpaper records. Preview pixels are not original master-resolution files.");
        ScrollView scroll = new ScrollView(this);
        LinearLayout list = new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL);
        for (String[] w : wallpapers) {
            TextView card = text(w[0] + "\n" + w[1] + "\n" + w[2], 16, white);
            card.setBackgroundColor(Color.rgb(18,34,72)); card.setPadding(22,18,22,18);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,8,0,8);
            list.addView(card,lp);
        }
        scroll.addView(list); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        addMenu(root);
    }
    private void showBrowser() {
        base("Cyber Browser", "Google Search • real Android WebView browser");
        LinearLayout row = new LinearLayout(this);
        EditText address = new EditText(this); address.setSingleLine(true);
        address.setText("https://www.google.com"); address.setTextColor(white);
        row.addView(address,new LinearLayout.LayoutParams(0, -2, 1));
        WebView web = new WebView(this); web.setWebViewClient(new WebViewClient());
        web.getSettings().setJavaScriptEnabled(false);
        web.getSettings().setDomStorageEnabled(false);
        Button go = button("Go", () -> {
            String u = address.getText().toString().trim();
            if (!u.contains("://")) u = u.contains(".") ? "https://" + u : "https://www.google.com/search?q=" + Uri.encode(u);
            web.loadUrl(u);
        });
        row.addView(go); root.addView(row);
        LinearLayout controls = new LinearLayout(this);
        controls.addView(button("Back", () -> { if(web.canGoBack()) web.goBack(); }));
        controls.addView(button("Home", () -> web.loadUrl("https://www.google.com")));
        controls.addView(button("Forward", () -> { if(web.canGoForward()) web.goForward(); }));
        root.addView(controls);
        root.addView(web,new LinearLayout.LayoutParams(-1,0,1));
        web.loadUrl("https://www.google.com");
    }
    private void launchUrl(String url) {
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
        catch (Exception e) { showInfo("Unavailable", "No compatible app or browser could open this link."); }
    }
}