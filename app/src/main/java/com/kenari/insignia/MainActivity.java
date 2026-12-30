package com.kenari.insignia;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.WindowManager;
import android.widget.Toast;

public class MainActivity extends Activity {
  private WebView web;
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    getWindow().getDecorView().setSystemUiVisibility( ViewFlags );
    web = new WebView(this);
    web.setBackgroundColor(0xff030817);
    web.setFocusable(true);
    web.setFocusableInTouchMode(true);
    WebSettings settings = web.getSettings();
    settings.setJavaScriptEnabled(true);
    settings.setDomStorageEnabled(true);
    settings.setAllowFileAccess(true);
    settings.setMediaPlaybackRequiresUserGesture(false);
    web.setWebViewClient(new WebViewClient());
    web.addJavascriptInterface(new AndroidBridge(), "AndroidBridge");
    setContentView(web);
    web.loadUrl("file:///android_asset/home.html");
  }
  private static final int ViewFlags = 5894 | 1024 | 512;
  public class AndroidBridge {
    @JavascriptInterface public void launch(String packageName) {
      runOnUiThread(() -> {
        try {
          Intent intent = getPackageManager().getLaunchIntentForPackage(packageName);
          if (intent != null) startActivity(intent);
          else Toast.makeText(MainActivity.this, "That app is not installed.", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
          Toast.makeText(MainActivity.this, "Unable to open that app.", Toast.LENGTH_SHORT).show();
        }
      });
    }
    @JavascriptInterface public void openUrl(String url) {
      runOnUiThread(() -> {
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
        catch (Exception e) { Toast.makeText(MainActivity.this, "No browser available.", Toast.LENGTH_SHORT).show(); }
      });
    }
  }
  @Override public void onBackPressed() {
    if (web != null) web.evaluateJavascript("home()", null);
    else super.onBackPressed();
  }
}