package com.sohab.chat;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
public class MainActivity extends Activity {
 private WebView view; private Handler handler=new Handler(); private Runnable openChat;
 @Override public void onCreate(Bundle state) { super.onCreate(state);
 LinearLayout splash=new LinearLayout(this); splash.setOrientation(LinearLayout.VERTICAL);splash.setGravity(Gravity.CENTER);splash.setBackgroundColor(Color.WHITE);
 TextView logo=new TextView(this);logo.setText("💬");logo.setTextSize(88);logo.setGravity(Gravity.CENTER);splash.addView(logo);
 TextView credit=new TextView(this);credit.setText("devolped by kareem ahmed");credit.setTextColor(Color.DKGRAY);credit.setTextSize(18);credit.setGravity(Gravity.CENTER);splash.addView(credit);
 setContentView(splash);
 view=new WebView(this);WebSettings s=view.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);
 view.setWebViewClient(new WebViewClient());view.setWebChromeClient(new WebChromeClient());
 openChat=new Runnable(){@Override public void run(){view.loadUrl("file:///android_asset/index.html");setContentView(view);}};
 handler.postDelayed(openChat,10000);
 }
 @Override public void onBackPressed(){if(view.getParent()!=null&&view.canGoBack())view.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){handler.removeCallbacks(openChat);view.destroy();super.onDestroy();}
}
