package com.alkindi.zawamil;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int bgColor = Color.parseColor("#f6f2eb");
        getWindow().getDecorView().setBackgroundColor(bgColor);

        webView = new WebView(this);
        webView.setBackgroundColor(bgColor);
        webView.setVisibility(View.INVISIBLE);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setMediaPlaybackRequiresUserGesture(false);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                view.setBackgroundColor(bgColor);
                view.setVisibility(View.VISIBLE);
            }
        });

        webView.loadUrl("https://alkndymhmdmbkhwtmhfwz-beep.github.io/zawamil-alkindi-app/");
    }

    @Override
    public void onBackPressed() {
        if (webView != null) {
            webView.evaluateJavascript(
                "(function(){ if(typeof window.handleAndroidBackPress==='function'){ return window.handleAndroidBackPress() ? '1' : '0'; } return '0'; })()",
                value -> {
                    if (!"\"1\"".equals(value) && !"1".equals(value)) {
                        if (webView.canGoBack()) {
                            webView.goBack();
                        } else {
                            MainActivity.super.onBackPressed();
                        }
                    }
                }
            );
            return;
        }
        super.onBackPressed();
    }
}
