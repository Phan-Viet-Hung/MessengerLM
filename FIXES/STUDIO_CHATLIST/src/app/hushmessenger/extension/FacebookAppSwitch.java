package app.hushmessenger.extension;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;

/**
 * Hand a Messenger-to-Facebook appswitch to the native Facebook app instead of
 * Messenger's in-app browser. Falls back to the app's launcher when a target
 * page cannot be opened directly; callers may still use their original fallback
 * when no supported Facebook app is installed.
 */
public final class FacebookAppSwitch {
    private static final String KATANA = "com.facebook.katana";

    private FacebookAppSwitch() {
    }

    public static boolean open(Context context, Uri uri) {
        if (context == null) {
            return false;
        }
        try {
            PackageManager pm = context.getPackageManager();
            if (pm == null || pm.getPackageInfo(KATANA, 0) == null) {
                return false;
            }

            Intent intent = new Intent(Intent.ACTION_VIEW);
            Uri target = uri == null ? Uri.parse("https://www.facebook.com/") : uri;
            intent.setData(target);
            intent.setPackage(KATANA);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            if (hasTarget(pm, intent)) {
                context.startActivity(intent);
                return true;
            }

            // Preserve the hand-off target when Facebook cannot resolve the web
            // URL directly; launching the native app is still better than IAB.
            Intent launch = pm.getLaunchIntentForPackage(KATANA);
            if (launch != null) {
                launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                // Carry the original URL as an extra for apps that inspect it.
                launch.putExtra("messengerlm_original_url", target.toString());
                context.startActivity(launch);
                return true;
            }
        } catch (Throwable ignored) {
            ErrorLog.record("FacebookAppSwitch.open", ignored);
        }
        return false;
    }

    private static boolean hasTarget(PackageManager pm, Intent intent) {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                return !pm.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0)).isEmpty();
            }
            return !pm.queryIntentActivities(intent, 0).isEmpty();
        } catch (Throwable ignored) {
            ErrorLog.record("FacebookAppSwitch.hasTarget", ignored);
            return false;
        }
    }
}
