package com.dashgo.premium;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.*;
import android.graphics.Typeface;

public class MainActivity extends Activity {
  private WebView web;
  private LinearLayout root;
  private static final String GAME_URL = "https://cdn.sure9ja.net/h5/zya1/1/index.html?ic=1715";
  private int gold = Color.rgb(211,166,75), navy = Color.rgb(8,18,38);
  @Override public void onCreate(Bundle b) { super.onCreate(b); getWindow().setStatusBarColor(navy); getWindow().setNavigationBarColor(navy); showHome(); }
  private TextView label(String s,int size,int color){ TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); t.setPadding(18,14,18,14); return t; }
  private void base(){ root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(navy); setContentView(root); }
  private void showHome(){ base(); TextView brand=label("DASHGO  PREMIUM",25,gold); root.addView(brand); root.addView(label("Your games. One destination.",16,Color.WHITE)); Button play=new Button(this); play.setText("OPEN GAMES"); play.setOnClickListener(v->openGame()); root.addView(play); Button wallet=new Button(this); wallet.setText("WALLET & WITHDRAWAL SAFETY"); wallet.setOnClickListener(v->showWallet()); root.addView(wallet); root.addView(label("Important: The original provider has requested a K20 first deposit before withdrawal. This demand is unverified. Do not pay an unexplained fee or deposit to unlock a displayed balance.",14,Color.WHITE)); root.addView(label("DashGo Premium is an independent interface. It cannot verify balances or release funds held by the game provider.",12,gold)); }
  private void showWallet(){ base(); root.addView(label("WALLET INFORMATION",22,gold)); root.addView(label("Your provider's displayed balance is not independently verified by this app.",16,Color.WHITE)); root.addView(label("Do not pay K20 or any other unexplained deposit to unlock a withdrawal. Contact your payment provider if you have already paid.",15,Color.WHITE)); Button back=new Button(this); back.setText("BACK"); back.setOnClickListener(v->showHome()); root.addView(back); }
  private void openGame(){ base(); LinearLayout bar=new LinearLayout(this); bar.setOrientation(LinearLayout.HORIZONTAL); Button back=new Button(this); back.setText("← HOME"); back.setOnClickListener(v->showHome()); bar.addView(back); root.addView(bar); web=new WebView(this); web.setBackgroundColor(Color.WHITE); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setMediaPlaybackRequiresUserGesture(true); web.setWebViewClient(new WebViewClient()); web.setWebChromeClient(new WebChromeClient()); root.addView(web,new LinearLayout.LayoutParams(-1,0,1)); web.loadUrl(GAME_URL); }
  @Override public void onBackPressed(){ if(web!=null && web.canGoBack()) web.goBack(); else showHome(); }
}
