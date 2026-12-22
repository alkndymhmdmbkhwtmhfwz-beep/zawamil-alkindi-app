package com.alkindi.zawamil;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int navyColor = Color.parseColor("#132033");
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        getWindow().getDecorView().setBackgroundColor(navyColor);

        webView = new WebView(this);
        webView.setBackgroundColor(navyColor);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setMediaPlaybackRequiresUserGesture(false);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                view.setBackgroundColor(navyColor);
                view.evaluateJavascript(
                    "if(window.handleAndroidBackPress){window.__hasBackHandler=true;}",
                    null
                );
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
