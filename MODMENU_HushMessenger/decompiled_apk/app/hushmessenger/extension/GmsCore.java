package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class GmsCore {
    static final String MICROG_RECEIVE = "app.revanced.android.c2dm.permission.RECEIVE";
    static final String PACKAGE = "app.revanced.android.gms";
    static final String PLAY_SERVICES = "com.google.android.gms";
    static final int SERVICE_DISABLED = 3;
    static final int SERVICE_MISSING = 1;
    static final int SUCCESS = 0;

    private GmsCore() {
    }

    static boolean bundled() {
        return false;
    }

    static boolean patchedIn(Context context) {
        if (bundled()) {
            return true;
        }
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                for (String str : strArr) {
                    if (MICROG_RECEIVE.equals(str)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
        } catch (RuntimeException e2) {
        }
        return false;
    }

    static boolean withoutPush(Context context) {
        try {
            return patchedIn(context) && availability(context) != 0;
        } catch (RuntimeException e) {
            return false;
        }
    }

    static String pushRoute(Context context) {
        try {
            return route(context);
        } catch (RuntimeException e) {
            return "unknown, the package manager didn't answer";
        }
    }

    private static String route(Context context) {
        if (patchedIn(context)) {
            switch (availability(context)) {
                case 0:
                    return "microG-RE";
                case SERVICE_DISABLED /* 3 */:
                    return "none, GmsCore support is patched in and microG-RE is turned off";
                default:
                    return "none, GmsCore support is patched in and microG-RE isn't installed";
            }
        }
        try {
            return context.getPackageManager().getApplicationInfo(PLAY_SERVICES, 0).enabled ? "Google Play services" : "none, Google Play services is turned off";
        } catch (PackageManager.NameNotFoundException e) {
            return "none, no Google Play services";
        }
    }

    public static int availability(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(PACKAGE, 512).applicationInfo;
            if (applicationInfo == null || applicationInfo.enabled) {
                return 0;
            }
            return SERVICE_DISABLED;
        } catch (PackageManager.NameNotFoundException e) {
            return 1;
        }
    }

    public static boolean signsInThroughMicroG() {
        Context context = Settings.appContext;
        return context != null && availability(context) == 0;
    }
}
