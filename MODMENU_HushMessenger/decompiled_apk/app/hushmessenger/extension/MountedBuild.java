package app.hushmessenger.extension;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MountedBuild {
    static volatile String result;

    private MountedBuild() {
    }

    static boolean mismatched(long j, long j2, long j3) {
        return j > 0 && j2 > 0 && j3 > 0 && j != j2 && j != j3;
    }

    static String compare(long j, long j2, LongSupplier longSupplier) {
        if (j <= 0 || j2 <= 0 || j == j2) {
            return "";
        }
        long asLong = longSupplier.getAsLong();
        if (!mismatched(j, j2, asLong)) {
            return "";
        }
        Log.w("MessengerLM", "Android has Messenger " + j + " installed, but this was patched from " + j2 + " and the running APK says " + asLong + ". Patch " + j + " for Root Mount.");
        return j + "|" + j2;
    }

    static long[] find(Context context) {
        String strCompare = result;
        if (strCompare == null) {
            try {
                final PackageManager packageManager = context.getPackageManager();
                long longVersionCode = packageManager.getPackageInfo(context.getPackageName(), 0).getLongVersionCode();
                final String str = context.getApplicationInfo().sourceDir;
                strCompare = compare(longVersionCode, OwnVersion.originalCode(HostScreens.originalBuild()), new LongSupplier() { // from class: app.hushmessenger.extension.MountedBuild$$ExternalSyntheticLambda0
                    @Override // java.util.function.LongSupplier
                    public final long getAsLong() {
                        return MountedBuild.lambda$0(packageManager, str);
                    }
                });
            } catch (PackageManager.NameNotFoundException | RuntimeException e) {
                Log.w("MessengerLM", "Couldn't compare the installed and patched builds", e);
                strCompare = "";
            }
            result = strCompare;
        }
        if (strCompare.isEmpty()) {
            return null;
        }
        int iIndexOf = strCompare.indexOf(124);
        return new long[]{Long.parseLong(strCompare.substring(0, iIndexOf)), Long.parseLong(strCompare.substring(iIndexOf + 1))};
    }

    static /* synthetic */ long lambda$0(PackageManager packageManager, String str) {
        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 0);
        if (packageArchiveInfo == null) {
            return 0L;
        }
        return packageArchiveInfo.getLongVersionCode();
    }

    static String notice(SettingsText settingsText) {
        String str = result;
        if (str == null || str.isEmpty()) {
            return null;
        }
        int iIndexOf = str.indexOf(124);
        return settingsText.get("mounted_build_mismatch", Long.valueOf(Long.parseLong(str.substring(iIndexOf + 1))), Long.valueOf(Long.parseLong(str.substring(0, iIndexOf))));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void check(final Context context) {
        if (find(context) == null) {
            return;
        }
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        if (runningAppProcessInfo.importance > 100) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.MountedBuild$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MountedBuild.lambda$1(context);
            }
        });
    }

    static /* synthetic */ void lambda$1(Context context) {
        String strNotice = notice(new SettingsText(context));
        if (strNotice != null) {
            Toast.makeText(context, strNotice, 1).show();
        }
    }

    static void reset() {
        result = null;
    }
}
