package app.hushmessenger.extension;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public class RestartActivity extends Activity {
    static final long SHOWN_WAIT_MS = 1500;
    Intent launch;
    private boolean relaunched;
    private boolean savedOk;
    private boolean shown;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final Runnable shownAnyway = new Runnable() { // from class: app.hushmessenger.extension.RestartActivity$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.m246lambda$0$apphushmessengerextensionRestartActivity();
        }
    };

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        HostScreens.start(this);
        Settings.initialize(this);
        boolean z = Settings.preferences.getBoolean("light", false);
        setTheme(z ? R.style.Theme.Material.Light.NoActionBar : R.style.Theme.Material.NoActionBar);
        super.onCreate(bundle);
        SettingsUi settingsUi = new SettingsUi(this, z);
        getWindow().setStatusBarColor(settingsUi.background);
        getWindow().setNavigationBarColor(settingsUi.background);
        getWindow().getDecorView().setSystemUiVisibility(z ? 8208 : 0);
        setContentView(content(settingsUi));
        this.launch = launcherIntent(this);
        if (this.launch == null) {
            fail("restart_unavailable");
        } else {
            final String stringExtra = getIntent().getStringExtra("app.hushmessenger.page");
            new Thread(new Runnable() { // from class: app.hushmessenger.extension.RestartActivity$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m247lambda$1$apphushmessengerextensionRestartActivity(stringExtra);
                }
            }, "MessengerLM-save-restart").start();
        }
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-RestartActivity, reason: not valid java name */
    /* synthetic */ void m247lambda$1$apphushmessengerextensionRestartActivity(String str) {
        final boolean zSaveBeforeRestart = saveBeforeRestart(Settings.preferences, str);
        runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.RestartActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m248lambda$2$apphushmessengerextensionRestartActivity(zSaveBeforeRestart);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-RestartActivity, reason: not valid java name */
    /* synthetic */ void m246lambda$0$apphushmessengerextensionRestartActivity() {
        this.shown = true;
        relaunchWhenReady();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: saved, reason: merged with bridge method [inline-methods] */
    public void m248lambda$2$apphushmessengerextensionRestartActivity(boolean z) {
        if (!z) {
            completeRestart(this.launch, false);
            return;
        }
        this.savedOk = true;
        if (!this.shown) {
            this.main.postDelayed(this.shownAnyway, SHOWN_WAIT_MS);
        }
        relaunchWhenReady();
    }

    @Override // android.app.Activity
    public void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        this.shown = true;
        relaunchWhenReady();
    }

    private void relaunchWhenReady() {
        if (!this.shown || !this.savedOk || this.relaunched) {
            return;
        }
        this.relaunched = true;
        this.main.removeCallbacks(this.shownAnyway);
        completeRestart(this.launch, true);
    }

    static View content(final SettingsUi settingsUi) {
        SettingsText settingsText = new SettingsText(settingsUi.context);
        final LinearLayout linearLayoutColumn = settingsUi.column();
        linearLayoutColumn.setTag("restart_page");
        linearLayoutColumn.setBackgroundColor(settingsUi.background);
        linearLayoutColumn.setPadding(settingsUi.dp(24), settingsUi.dp(24), settingsUi.dp(24), settingsUi.dp(24));
        linearLayoutColumn.setLayoutDirection(settingsText.layoutDirection());
        if (settingsText.layoutDirection() == 1) {
            linearLayoutColumn.setTextDirection(4);
        }
        linearLayoutColumn.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: app.hushmessenger.extension.RestartActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return RestartActivity.lambda$3(linearLayoutColumn, settingsUi, view, windowInsets);
            }
        });
        ScrollView scrollView = new ScrollView(settingsUi.context);
        scrollView.setFillViewport(true);
        FrameLayout frameLayout = new FrameLayout(settingsUi.context);
        LinearLayout linearLayoutColumn2 = settingsUi.column();
        linearLayoutColumn2.setGravity(17);
        linearLayoutColumn2.setPadding(settingsUi.dp(24), settingsUi.dp(32), settingsUi.dp(24), settingsUi.dp(32));
        linearLayoutColumn2.setBackground(settingsUi.cardShape());
        TextView textViewHeading = settingsUi.heading("MessengerLM");
        textViewHeading.setGravity(17);
        textViewHeading.setTextSize(11.0f);
        textViewHeading.setLetterSpacing(0.12f);
        textViewHeading.setTag("restart_brand");
        ShimmerTitle.wear(textViewHeading, settingsUi.light);
        linearLayoutColumn2.addView(textViewHeading);
        View view = new View(settingsUi.context);
        view.setBackground(settingsUi.shape(settingsUi.accent, 0, 0));
        view.setImportantForAccessibility(2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(settingsUi.dp(56), settingsUi.dp(4));
        layoutParams.topMargin = settingsUi.dp(20);
        linearLayoutColumn2.addView(view, layoutParams);
        TextView textViewTitle = settingsUi.title(settingsText.get("restarting", new Object[0]), 24);
        textViewTitle.setTag("restart_status");
        textViewTitle.setGravity(17);
        textViewTitle.setAccessibilityLiveRegion(1);
        settingsUi.add(linearLayoutColumn2, textViewTitle, 24);
        TextView textViewText = settingsUi.text(settingsText.get("restart_saving", new Object[0]), 14, settingsUi.muted, false);
        textViewText.setTag("restart_detail");
        textViewText.setGravity(17);
        textViewText.setMaxWidth(settingsUi.dp(220));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = settingsUi.dp(16);
        linearLayoutColumn2.addView(textViewText, layoutParams2);
        ProgressBar progressBar = new ProgressBar(settingsUi.context, null, R.attr.progressBarStyleHorizontal);
        progressBar.setTag("restart_progress");
        progressBar.setIndeterminate(true);
        progressBar.setBackground(settingsUi.shape(settingsUi.line, 0, 0));
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(settingsUi.accent));
        progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(settingsUi.line));
        progressBar.setImportantForAccessibility(2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, settingsUi.dp(4));
        layoutParams3.setMarginStart(settingsUi.dp(12));
        layoutParams3.setMarginEnd(settingsUi.dp(12));
        layoutParams3.topMargin = settingsUi.dp(32);
        linearLayoutColumn2.addView(progressBar, layoutParams3);
        frameLayout.addView(linearLayoutColumn2, new FrameLayout.LayoutParams(-1, -2, 17));
        scrollView.addView(frameLayout);
        linearLayoutColumn.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        TextView textViewText2 = settingsUi.text(settingsText.get("restart_account", new Object[0]), 12, settingsUi.muted, false);
        textViewText2.setGravity(17);
        settingsUi.add(linearLayoutColumn, textViewText2, 24);
        return linearLayoutColumn;
    }

    static /* synthetic */ WindowInsets lambda$3(LinearLayout linearLayout, SettingsUi settingsUi, View view, WindowInsets windowInsets) {
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        int systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        if (displayCutout != null) {
            systemWindowInsetLeft = Math.max(systemWindowInsetLeft, displayCutout.getSafeInsetLeft());
            systemWindowInsetTop = Math.max(systemWindowInsetTop, displayCutout.getSafeInsetTop());
            systemWindowInsetRight = Math.max(systemWindowInsetRight, displayCutout.getSafeInsetRight());
            systemWindowInsetBottom = Math.max(systemWindowInsetBottom, displayCutout.getSafeInsetBottom());
        }
        linearLayout.setPadding(settingsUi.dp(24) + systemWindowInsetLeft, settingsUi.dp(24) + systemWindowInsetTop, settingsUi.dp(24) + systemWindowInsetRight, settingsUi.dp(24) + systemWindowInsetBottom);
        return windowInsets.consumeSystemWindowInsets().consumeDisplayCutout();
    }

    static Intent launcherIntent(Context context) {
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        Iterator<ResolveInfo> it = packageManager.queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(packageName), 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && packageName.equals(activityInfo.packageName) && activityInfo.name != null && !activityInfo.name.startsWith("app.hushmessenger.extension.") && (activityInfo.targetActivity == null || !activityInfo.targetActivity.startsWith("app.hushmessenger.extension."))) {
                if (enabledNow(packageManager, packageName, activityInfo)) {
                    return Intent.makeRestartActivityTask(new ComponentName(packageName, activityInfo.name)).setPackage(packageName);
                }
            }
        }
        return null;
    }

    static boolean enabledNow(PackageManager packageManager, String str, ActivityInfo activityInfo) {
        try {
            int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(str, activityInfo.name));
            if (componentEnabledSetting == 1) {
                return true;
            }
            if (componentEnabledSetting != 0) {
                return false;
            }
            return activityInfo.applicationInfo != null ? activityInfo.isEnabled() : activityInfo.enabled;
        } catch (IllegalArgumentException | SecurityException e) {
            return true;
        }
    }

    static boolean saveBeforeRestart(SharedPreferences sharedPreferences) {
        return saveBeforeRestart(sharedPreferences, null);
    }

    static boolean saveBeforeRestart(SharedPreferences sharedPreferences, String str) {
        if (sharedPreferences != null) {
            try {
                if (SettingsReopen.remember(sharedPreferences.edit().putLong("restart_requested_at", System.nanoTime()), str, SystemClock.elapsedRealtime()).commit()) {
                    return true;
                }
            } catch (RuntimeException e) {
                Log.e("MessengerLM", "Couldn't save settings before restart", e);
                return false;
            }
        }
        return false;
    }

    void completeRestart(Intent intent, boolean z) {
        if (isFinishing() || isDestroyed()) {
            if (!isChangingConfigurations()) {
                SettingsReopen.forget(Settings.preferences);
            }
        } else {
            if (!z) {
                SettingsReopen.forget(Settings.preferences);
                fail("restart_save_failed");
                return;
            }
            try {
                startActivity(intent);
                finish();
                exitProcess();
            } catch (ActivityNotFoundException | SecurityException e) {
                Log.e("MessengerLM", "Couldn't restart Messenger", e);
                SettingsReopen.forget(Settings.preferences);
                fail("restart_unavailable");
            }
        }
    }

    void exitProcess() {
        System.exit(0);
    }

    private void fail(String str) {
        Log.e("MessengerLM", str);
        Toast.makeText(this, new SettingsText(this).get(str, new Object[0]), 1).show();
        finish();
    }
}
