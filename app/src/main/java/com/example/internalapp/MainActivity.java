package com.example.internalapp;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;

import androidx.browser.customtabs.CustomTabsIntent;

public class MainActivity extends Activity {

    private static final String URL =
        "https://script.google.com/a/macros/indiapower.com/s/AKfycbzWl0o98nAqmF8AQJgu4rOWezzVF6vpNErAHg7BVQuMRdrWBX_Foa4rsXAaO9PyI3fJzg/exec";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomTabsIntent intent = new CustomTabsIntent.Builder()
                .setShowTitle(true)
                .build();
        intent.launchUrl(this, Uri.parse(URL));
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        finish();
    }
}
