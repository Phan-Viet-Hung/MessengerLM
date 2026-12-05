package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class SettingsReopen {
    static final String EXTRA = "app.hushmessenger.page";
    static final long HANDOVER_MS = 1500;
    static final long MAX_AGE_MS = 90000;
    static final String PAGE_KEY = "reopen_settings_page";
    static final String START_SCREEN = "com.facebook.orca.auth.StartScreenActivity";
    static final String TIME_KEY = "reopen_settings_at";

    private SettingsReopen() {
    }

    static String page(String str) {
        if ("style".equalsIgnoreCase(str)) {
            return "style";
        }
        return "app".equalsIgnoreCase(str) ? "app" : "controls";
    }

    static SharedPreferences.Editor remember(SharedPreferences.Editor editor, String str, long j) {
        return str == null ? editor.remove(PAGE_KEY).remove(TIME_KEY) : editor.putString(PAGE_KEY, page(str)).putLong(TIME_KEY, j);
    }

    static void forget(SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            if (sharedPreferences.contains(PAGE_KEY) || sharedPreferences.contains(TIME_KEY)) {
                sharedPreferences.edit().remove(PAGE_KEY).remove(TIME_KEY).apply();
            }
        }
    }

    static String takeFresh(SharedPreferences sharedPreferences, long j) {
        String string;
        if (!sharedPreferences.contains(PAGE_KEY) && !sharedPreferences.contains(TIME_KEY)) {
            return null;
        }
        long j2 = -1;
        try {
            string = sharedPreferences.getString(PAGE_KEY, null);
            j2 = sharedPreferences.getLong(TIME_KEY, -1L);
        } catch (ClassCastException e) {
            string = null;
        }
        sharedPreferences.edit().remove(PAGE_KEY).remove(TIME_KEY).commit();
        long j3 = j - j2;
        if (string == null || j2 < 0 || j3 < 0 || j3 >= MAX_AGE_MS) {
            return null;
        }
        return page(string);
    }

    static boolean isStartScreen(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent == null) {
            return false;
        }
        ComponentName component = intent.getComponent();
        if (component != null && START_SCREEN.equals(component.getClassName())) {
            return true;
        }
        if (!"android.intent.action.MAIN".equals(intent.getAction()) || !intent.hasCategory("android.intent.category.LAUNCHER")) {
            return false;
        }
        return true;
    }

    static boolean standIn(Activity activity) {
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0);
            return !activity.getClass().getName().equals(activityInfo.targetActivity != null ? activityInfo.targetActivity : activityInfo.name);
        } catch (PackageManager.NameNotFoundException | RuntimeException e) {
            return false;
        }
    }

    static void watch(Application application) {
        application.registerActivityLifecycleCallbacks(new FirstScreen(application));
    }

    static final class FirstScreen implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: app, reason: collision with root package name */
        private final Application f2app;
        private String page;
        private Activity startScreen;
        private long writtenAt;
        private final Handler main = new Handler(Looper.getMainLooper());
        private final Runnable stayedInFront = new Runnable() { // from class: app.hushmessenger.extension.SettingsReopen$FirstScreen$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m253lambda$0$apphushmessengerextensionSettingsReopen$FirstScreen();
            }
        };

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-SettingsReopen$FirstScreen, reason: not valid java name */
        /* synthetic */ void m253lambda$0$apphushmessengerextensionSettingsReopen$FirstScreen() {
            if (this.startScreen != null) {
                open(this.startScreen);
            }
        }

        FirstScreen(Application application) {
            this.f2app = application;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            try {
                if (this.page == null) {
                    if (!activity.getPackageName().equals(Application.getProcessName())) {
                        done();
                        return;
                    }
                    SharedPreferences sharedPreferences = Settings.preferences != null ? Settings.preferences : activity.getApplicationContext().getSharedPreferences("hushmessenger", 0);
                    long j = -1;
                    try {
                        j = sharedPreferences.getLong(SettingsReopen.TIME_KEY, -1L);
                    } catch (ClassCastException e) {
                    }
                    this.page = SettingsReopen.takeFresh(sharedPreferences, SystemClock.elapsedRealtime());
                    if (this.page == null) {
                        done();
                        return;
                    }
                    this.writtenAt = j;
                } else if (SystemClock.elapsedRealtime() - this.writtenAt >= SettingsReopen.MAX_AGE_MS) {
                    done();
                    return;
                }
                if (!(activity instanceof SettingsActivity) && !(activity instanceof RestartActivity)) {
                    if (HostScreens.studioBlocked(activity)) {
                        return;
                    }
                    if (SettingsReopen.isStartScreen(activity)) {
                        this.startScreen = activity;
                        this.main.removeCallbacks(this.stayedInFront);
                        if (!SettingsReopen.standIn(activity)) {
                            this.main.postDelayed(this.stayedInFront, SettingsReopen.HANDOVER_MS);
                            return;
                        }
                        return;
                    }
                    open(activity);
                    return;
                }
                done();
            } catch (LinkageError | RuntimeException e2) {
                done();
                Log.w("MessengerLM", "Couldn't reopen settings after the restart", e2);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (activity == this.startScreen) {
                this.startScreen = null;
                this.main.removeCallbacks(this.stayedInFront);
            }
        }

        private void done() {
            this.f2app.unregisterActivityLifecycleCallbacks(this);
            this.main.removeCallbacks(this.stayedInFront);
            this.page = null;
            this.startScreen = null;
        }

        private void open(Activity activity) {
            if (HostScreens.studioBlocked(activity)) {
                return;
            }
            String str = this.page;
            done();
            try {
                activity.startActivity(HostScreens.intentFor(activity, "settings").putExtra(SettingsReopen.EXTRA, str));
            } catch (LinkageError | RuntimeException e) {
                Log.w("MessengerLM", "Couldn't reopen settings after the restart", e);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }
    }
}
