
package com.veyronics.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.os.Bundle;
import android.os.StatFs;
import android.net.TrafficStats;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.FileReader;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(10, 17, 32);
    private final int CARD = Color.rgb(20, 32, 52);
    private final int BLUE = Color.rgb(0, 190, 255);
    private final int WHITE = Color.WHITE;
    private final int GREY = Color.LTGRAY;

    private LinearLayout root;

    private enum Screen {
        HOME, SETTINGS, GENERAL, MONITORING,
        SECURITY_SETTINGS, NOTIFICATIONS, ABOUT
    }

    private Screen currentScreen = Screen.HOME;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private void setup() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 32, 24, 24);
        root.setBackgroundColor(BG);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(root);

        setContentView(scroll);
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    private void heading(String value) {
        TextView t = text(value, 27, BLUE);
        t.setTypeface(null, Typeface.BOLD);
        root.addView(t);
        space(8);
    }

    private void subtitle(String value) {
        root.addView(text(value, 14, GREY));
    }

    private void space(int height) {
        View v = new View(this);
        root.addView(v, new LinearLayout.LayoutParams(1, height));
    }

    private void spaceInside(LinearLayout box, int height) {
        View v = new View(this);
        box.addView(v, new LinearLayout.LayoutParams(1, height));
    }

    private void card(String title, String description,
                      Runnable action) {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(20, 20, 20, 20);
        box.setBackgroundColor(CARD);
        box.setClickable(true);
        box.setFocusable(true);

        TextView h = text(title, 17, BLUE);
        h.setTypeface(null, Typeface.BOLD);

        TextView d = text(description, 16, WHITE);

        box.addView(h);
        spaceInside(box, 8);
        box.addView(d);

        box.setOnClickListener(v -> action.run());

        root.addView(box, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        space(16);
    }

    private void info(String title, String value) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(18, 16, 18, 16);
        box.setBackgroundColor(CARD);

        TextView h = text(title, 13, BLUE);
        h.setTypeface(null, Typeface.BOLD);

        TextView d = text(value, 17, WHITE);

        box.addView(h);
        spaceInside(box, 6);
        box.addView(d);

        root.addView(box, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        space(12);
    }

    private void backButton(Runnable action) {
        card("← BACK",
                "Return to the previous menu",
                action);
    }

    // HOME DASHBOARD

    private void showHome() {
        currentScreen = Screen.HOME;
        setup();

        heading("VEYRONICS");
        subtitle("Device Health & Security");
        space(30);

        card("DEVICE STATUS",
                "View your device health and storage",
                () -> showDevice());

        card("PERFORMANCE",
                "Monitor RAM, CPU and network statistics",
                () -> showPerformance());

        card("SECURITY",
                "Explore device security information",
                () -> showSecurity());

        card("SETTINGS",
                "Configure Veyronics preferences",
                () -> showSettings());

        space(8);
        subtitle("VEYRONICS v0.03 DEVELOPMENT");
    }

    // SETTINGS MENU - PART I

    private void showSettings() {
        currentScreen = Screen.SETTINGS;
        setup();

        heading("SETTINGS");
        subtitle("Veyronics application preferences");
        space(25);

        card("GENERAL",
                "Basic application preferences",
                () -> showGeneralSettings());

        card("MONITORING",
                "Monitoring-related preferences",
                () -> showMonitoringSettings());

        card("SECURITY",
                "Protection and inspection preferences",
                () -> showSecuritySettings());

        card("NOTIFICATIONS",
                "Notification preferences",
                () -> showNotificationSettings());

        card("PREFERABLE USER INTERFACES",
                "Explore available interface preferences",
                () -> showPreferableInterfacesMessage());

        card("ABOUT VEYRONICS",
                "Application information and version details",
                () -> showAbout());

        backButton(() -> showHome());
    }

    // PREFERABLE USER INTERFACES
    // Actual UI selection is reserved for Part II.

    private void showPreferableInterfacesMessage() {
        new AlertDialog.Builder(this)
                .setTitle("PREFERABLE USER INTERFACES")
                .setMessage(
                        "FEATURE WILL BE AVAILABLE SOON.\n\n" +
                        "OUT FOR TESTING")
                .setPositiveButton("OK", (dialog, which) -> {
                    dialog.dismiss();
                })
                .show();
    }

    // GENERAL SETTINGS

    private void showGeneralSettings() {
        currentScreen = Screen.GENERAL;
        setup();

        heading("GENERAL");
        subtitle("Basic application preferences");
        space(25);

        info("APPLICATION", "Veyronics");
        info("APPLICATION VERSION", "v0.03 Development");
        info("PLATFORM", "Android");
        info("APPLICATION ID", getPackageName());

        info("PREFERENCES",
                "General preference controls are reserved for further development.");

        backButton(() -> showSettings());
    }

    // MONITORING SETTINGS

    private void showMonitoringSettings() {
        currentScreen = Screen.MONITORING;
        setup();

        heading("MONITORING");
        subtitle("Monitoring-related preferences");
        space(25);

        info("RAM MONITORING",
                "RAM statistics are available in Performance.");

        info("CPU MONITORING",
                "CPU information is available in Performance.");

        info("NETWORK MONITORING",
                "Network traffic statistics are available in Performance.");

        info("MONITORING CONTROLS",
                "Advanced monitoring preferences are under development.");

        backButton(() -> showSettings());
    }

    // SECURITY SETTINGS

    private void showSecuritySettings() {
        currentScreen = Screen.SECURITY_SETTINGS;
        setup();

        heading("SECURITY SETTINGS");
        subtitle("Protection and inspection preferences");
        space(25);

        info("SECURITY OVERVIEW",
                "Basic security information is available.");

        info("FILE INSPECTION",
                "Advanced file inspection engine is not yet implemented.");

        info("CLEANUP APPROVAL",
                "Future cleanup operations will require user approval.");

        info("PROTECTION CONTROLS",
                "Advanced security preferences are under development.");

        backButton(() -> showSettings());
    }

    // NOTIFICATION SETTINGS

    private void showNotificationSettings() {
        currentScreen = Screen.NOTIFICATIONS;
        setup();

        heading("NOTIFICATIONS");
        subtitle("Notification preferences");
        space(25);

        info("NOTIFICATION SYSTEM",
                "Notification preferences are being prepared.");

        info("ALERT CONTROLS",
                "Advanced alert configuration is not yet implemented.");

        info("STATUS", "OUT FOR TESTING");

        backButton(() -> showSettings());
    }

    // ABOUT VEYRONICS

    private void showAbout() {
        currentScreen = Screen.ABOUT;
        setup();

        heading("ABOUT VEYRONICS");
        subtitle("Application information");
        space(25);

        info("PRODUCT", "Veyronics");
        info("VERSION", "v0.03 Development");
        info("PURPOSE", "Device Health & Security");
        info("PLATFORM", "Android");
        info("APPLICATION ID", getPackageName());
        info("DEVELOPMENT STATUS", "Development build");

        backButton(() -> showSettings());
    }

    // DEVICE STATUS

    private String memoryInfo() {
        ActivityManager am =
                (ActivityManager) getSystemService(ACTIVITY_SERVICE);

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

    private String storageInfo() {
        StatFs stat = new StatFs(
                android.os.Environment.getDataDirectory().getPath());

        long total = stat.getTotalBytes() /
                (1024 * 1024 * 1024);

        long free = stat.getAvailableBytes() /
                (1024 * 1024 * 1024);

        long used = total - free;

        return "Used storage: " + used + " GB\n"
                + "Free storage: " + free + " GB\n"
                + "Total storage: " + total + " GB";
    }

    private void showDevice() {
        setup();

        heading("DEVICE STATUS");
        subtitle("Device health overview");
        space(25);

        info("DEVICE MODEL",
                android.os.Build.MANUFACTURER + " "
                + android.os.Build.MODEL);

        info("ANDROID VERSION",
                android.os.Build.VERSION.RELEASE);

        info("RAM INFORMATION", memoryInfo());
        info("STORAGE INFORMATION", storageInfo());

        card("REFRESH STATISTICS",
                "Update device information",
                () -> showDevice());

        backButton(() -> showHome());
    }

    // PERFORMANCE

    private void showPerformance() {
        setup();

        heading("PERFORMANCE");
        subtitle("System resource monitoring");
        space(25);

        info("RAM USAGE", memoryInfo());

        info("NETWORK RECEIVED",
                formatBytes(TrafficStats.getTotalRxBytes()));

        info("NETWORK SENT",
                formatBytes(TrafficStats.getTotalTxBytes()));

        info("CPU INFORMATION", readCpuInfo());

        card("REFRESH STATISTICS",
                "Update performance information",
                () -> showPerformance());

        backButton(() -> showHome());
    }

    private String readCpuInfo() {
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
            return "CPU information unavailable";

        } catch (Exception e) {
            return "CPU information unavailable";
        }
    }

    private String formatBytes(long bytes) {
        if (bytes < 0) return "Unavailable";

        return String.format("%.2f MB",
                bytes / (1024.0 * 1024.0));
    }

    // SECURITY OVERVIEW

    private void showSecurity() {
        setup();

        heading("SECURITY");
        subtitle("Device protection information");
        space(25);

        info("SECURITY STATUS",
                "Basic security overview available");

        info("APPLICATION ID", getPackageName());

        info("ANDROID SECURITY",
                "Android " + android.os.Build.VERSION.RELEASE);

        info("FILE INSPECTION",
                "Advanced file inspection engine is not yet implemented.");

        info("AUTOMATIC CLEANUP",
                "Not available in this development build.");

        backButton(() -> showHome());
    }

    @Override
    public void onBackPressed() {
        if (currentScreen == Screen.SETTINGS) {
            showHome();
        } else if (currentScreen == Screen.HOME) {
            super.onBackPressed();
        } else {
            showSettings();
        }
    }
}
