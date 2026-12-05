package app.hushmessenger.extension;

import android.content.pm.PackageInfo;
import android.util.Log;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class OwnVersion {
    private static volatile boolean announced;
    static volatile long original = -1;

    private OwnVersion() {
    }

    public static int versionCode(PackageInfo packageInfo) {
        int i = packageInfo.versionCode;
        long jOwnCode = ownCode(packageInfo.packageName);
        return jOwnCode > 0 ? (int) jOwnCode : i;
    }

    public static long longVersionCode(PackageInfo packageInfo) {
        long longVersionCode = packageInfo.getLongVersionCode();
        long jOwnCode = ownCode(packageInfo.packageName);
        return jOwnCode > 0 ? (longVersionCode & (-4294967296L)) | jOwnCode : longVersionCode;
    }

    static long ownCode(String str) {
        if (str == null || !str.equals(MessengerSignature.ownPackage())) {
            return 0L;
        }
        long jOriginalCode = original;
        if (jOriginalCode < 0) {
            jOriginalCode = originalCode(HostScreens.originalBuild());
            original = jOriginalCode;
        }
        if (jOriginalCode > 0 && !announced) {
            announced = true;
            Log.i("MessengerLM", "Messenger's own version reads answer " + jOriginalCode + ", the build it was patched from");
        }
        return jOriginalCode;
    }

    static long originalCode(String str) {
        Pattern pattern = ProblemReport.ORIGINAL;
        if (str == null) {
            str = "";
        }
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            return 0L;
        }
        long j = Long.parseLong(matcher.group(2));
        if (j <= 2147483647L) {
            return j;
        }
        return 0L;
    }

    static void reset() {
        original = -1L;
        announced = false;
    }
}
