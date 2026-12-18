package com.jphone.ultra;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.view.Window;
import android.view.WindowManager;

public class MainActivity extends Activity {

    private WebView jphone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        jphone = new WebView(this);

        WebSettings configuracao = jphone.getSettings();
        configuracao.setJavaScriptEnabled(true);
        configuracao.setDomStorageEnabled(true);
        configuracao.setDatabaseEnabled(true);

        jphone.setWebViewClient(new WebViewClient());

        setContentView(jphone);

        jphone.loadUrl("
