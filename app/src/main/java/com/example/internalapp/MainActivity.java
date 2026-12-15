package com.example.internalapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String[] NAMES = {
        "DVC Consumer Schedule Automation",
        "IPCL Email management",
        "RENEW & ADANI Revision"
    };

    private static final String[] URLS = {
        "https://script.google.com/a/macros/indiapower.com/s/AKfycbzWl0o98nAqmF8AQJgu4rOWezzVF6vpNErAHg7BVQuMRdrWBX_Foa4rsXAaO9PyI3fJzg/exec",
        "https://script.google.com/a/macros/indiapower.com/s/AKfycbzf4jUJfLu1j3YvxX9Y80W4S-H86SH1YB4Gm52TdHfBCSJ69knDZ9qtjDgbgEwJn1Js2w/exec",
        "https://script.google.com/a/macros/indiapower.com/s/AKfycbwj5I3wque5R6ditqY0QX0AsJ66JIQdzd6qDNKK6kbfgTGH8tR9zUNxeZtToSyJgjJfCg/exec"
    };

    private WebView web;
    private int current = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);

        web = new WebView(this);
        root.addView(web, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        float d = getResources().getDisplayMetrics().density;
        TextView btn = new TextView(this);
        btn.setText("\u22EE");
        btn.setTextColor(Color.WHITE);
        btn.setTextSize(22);
        btn.setGravity(Gravity.CENTER);
        GradientDrawable bg = new GradientDrawable();
        bg.setShape(GradientDrawable.OVAL);
        bg.setColor(Color.argb(150, 0, 0, 0));
        btn.setBackground(bg);
        int size = (int) (40 * d);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                size, size, Gravity.TOP | Gravity.END);
        lp.setMargins(0, (int) (8 * d), (int) (8 * d), 0);
        root.addView(btn, lp);
        btn.setOnClickListener(v -> showMenu());

        setContentView(root);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setUserAgentString("Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");

        CookieManager cm = CookieManager.getInstance();
        cm.setAcceptCookie(true);
        cm.setAcceptThirdPartyCookies(web, true);

        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        web.loadUrl(URLS[current]);
    }

    private void showMenu() {
        int n = NAMES.length;
        String[] items = new String[n + 2];
        for (int i = 0; i < n; i++) {
            items[i] = (current == i ? "\u2713 " : "") + NAMES[i];
        }
        items[n] = "Refresh";
        items[n + 1] = "Exit app";

        new AlertDialog.Builder(this)
                .setTitle("Menu")
                .setItems(items, (dialog, which) -> {
                    if (which < n) {
                        current = which;
                        web.loadUrl(URLS[which]);
                    } else if (which == n) {
                        web.reload();
                    } else {
                        finishAndRemoveTask();
                    }
                })
                .show();
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) {
            web.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
