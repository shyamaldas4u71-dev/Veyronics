
package com.veyronics.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.Bundle;
import android.os.StatFs;
import android.net.TrafficStats;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.FileReader;

public class MainActivity extends Activity {

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);

        webView.setWebViewClient(new WebViewClient());

        webView.addJavascriptInterface(
                new VeyronicsBridge(), "AndroidBridge");

        setContentView(webView);

        webView.loadUrl("file:///android_asset/index.html");
    }

    public class VeyronicsBridge {

        @JavascriptInterface
        public String getDeviceModel() {
            return android.os.Build.MANUFACTURER + " "
                    + android.os.Build.MODEL;
        }

        @JavascriptInterface
        public String getAndroidVersion() {
            return android.os.Build.VERSION.RELEASE;
        }

        @JavascriptInterface
        public String getMemoryInfo() {

            ActivityManager am = (ActivityManager)
                    getSystemService(ACTIVITY_SERVICE);

            ActivityManager.MemoryInfo mi =
                    new ActivityManager.MemoryInfo();

            am.getMemoryInfo(mi);

            long total = mi.totalMem / (1024 * 1024);
            long available = mi.availMem / (1024 * 1024);
            long used = total - available;

            return "Used RAM: " + used + " MB\n"
                    + "Available RAM: " + available + " MB\n"
                    + "Total RAM: " + total + " MB";
        }

        @JavascriptInterface
        public String getStorageInfo() {

            StatFs stat = new StatFs(
                    android.os.Environment
                    .getDataDirectory().getPath());

            long total = stat.getTotalBytes()
                    / (1024 * 1024 * 1024);

            long free = stat.getAvailableBytes()
                    / (1024 * 1024 * 1024);

            long used = total - free;

            return "Used storage: " + used + " GB\n"
                    + "Free storage: " + free + " GB\n"
                    + "Total storage: " + total + " GB";
        }

        @JavascriptInterface
        public String getNetworkReceived() {
            return formatBytes(TrafficStats.getTotalRxBytes());
        }

        @JavascriptInterface
        public String getNetworkSent() {
            return formatBytes(TrafficStats.getTotalTxBytes());
        }

        @JavascriptInterface
        public String getCpuInfo() {

            try {
                BufferedReader reader =
                        new BufferedReader(
                                new FileReader("/proc/cpuinfo"));

                String line;

                while ((line = reader.readLine()) != null) {

                    if (line.toLowerCase().contains("hardware")
                            || line.toLowerCase().contains("model name")) {

                        reader.close();
                        return line;
                    }
                }

                reader.close();

            } catch (Exception e) {
                return "CPU information unavailable";
            }

            return "CPU information unavailable";
        }

        private String formatBytes(long bytes) {

            if (bytes < 0) {
                return "Unavailable";
            }

            return String.format("%.2f MB",
                    bytes / (1024.0 * 1024.0));
        }
    }

    @Override
    public void onBackPressed() {
        webView.loadUrl("file:///android_asset/index.html");
    }
}
