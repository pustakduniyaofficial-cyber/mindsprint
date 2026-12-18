package com.mindsprint.app;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    private static final String PAGES_HOST = "pustakduniyaofficial-cyber.github.io";
    private static final String PAGES_PATH = "/mindsprint";
    private static final String LOCAL_ORIGIN = "https://mindsprint.local/";
    private static final String PAGES_URL = "https://" + PAGES_HOST + PAGES_PATH + "/";
    private WebView webView;
    private boolean usingOfflineFallback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                if (isAppUrl(uri)) {
                    return false;
                }
                if ("https".equals(uri.getScheme()) || "http".equals(uri.getScheme())) {
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW, uri));
                    } catch (ActivityNotFoundException exception) {
                        Toast.makeText(MainActivity.this, R.string.no_browser, Toast.LENGTH_SHORT).show();
                    }
                }
                return true;
            }

            @Override
            public void onReceivedError(
                    WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                if (request.isForMainFrame() && !usingOfflineFallback) {
                    loadOfflineApp();
                }
            }

            @Override
            public void onReceivedHttpError(
                    WebView view, WebResourceRequest request, WebResourceResponse response) {
                super.onReceivedHttpError(view, request, response);
                if (request.isForMainFrame()
                        && response.getStatusCode() >= 400
                        && !usingOfflineFallback) {
                    loadOfflineApp();
                }
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                if (url != null && isPagesUrl(Uri.parse(url))) {
                    usingOfflineFallback = false;
                }
            }
        });

        setContentView(webView);
        webView.loadUrl(PAGES_URL);
    }

    private static boolean isAppUrl(Uri uri) {
        return "https".equals(uri.getScheme())
                && ("mindsprint.local".equals(uri.getHost()) || isPagesUrl(uri));
    }

    private static boolean isPagesUrl(Uri uri) {
        String path = uri.getPath();
        return PAGES_HOST.equals(uri.getHost())
                && (PAGES_PATH.equals(path) || (path != null && path.startsWith(PAGES_PATH + "/")));
    }

    private void loadOfflineApp() {
        usingOfflineFallback = true;
        try {
            StringBuilder html = new StringBuilder();
            try (InputStream input = getAssets().open("index.html")) {
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(input, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        html.append(line).append('\n');
                    }
                }
            }
            webView.loadDataWithBaseURL(LOCAL_ORIGIN, html.toString(), "text/html", "UTF-8", null);
        } catch (IOException exception) {
            Toast.makeText(this, R.string.load_error, Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
        }
        super.onDestroy();
    }
}
