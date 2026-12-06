package com.lsecil.energy;

import android.app.Activity;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.print.PrintManager;
import android.provider.MediaStore;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
  WebView w;

  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    w = new WebView(this);
    setContentView(w);
    WebSettings s = w.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);
    w.setWebViewClient(new WebViewClient());
    w.addJavascriptInterface(new Bridge(), "AndroidBridge");
    w.loadUrl("file:///android_asset/index.html");
  }

  void toast(final String m) {
    runOnUiThread(new Runnable() { public void run() { Toast.makeText(MainActivity.this, m, Toast.LENGTH_LONG).show(); } });
  }

  class Bridge {
    @JavascriptInterface public void save(String name, String text) {
      try {
        byte[] data = text.getBytes(StandardCharsets.UTF_8);
        OutputStream o;
        if (Build.VERSION.SDK_INT >= 29) {
          ContentValues v = new ContentValues();
          v.put(MediaStore.Downloads.DISPLAY_NAME, name);
          v.put(MediaStore.Downloads.MIME_TYPE, "text/csv");
          Uri u = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, v);
          o = getContentResolver().openOutputStream(u);
        } else {
          o = new FileOutputStream(new File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), name));
        }
        o.write(data);
        o.close();
        toast("Saved " + name + " to Downloads");
      } catch (Exception e) { toast("Could not save file"); }
    }

    @JavascriptInterface public void print() {
      runOnUiThread(new Runnable() { public void run() {
        PrintManager pm = (PrintManager) getSystemService(PRINT_SERVICE);
        pm.print("LSECIL report", w.createPrintDocumentAdapter("LSECIL report"), null);
      } });
    }
  }
}
