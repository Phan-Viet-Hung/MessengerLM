package app.hushmessenger.extension;

import android.content.pm.PackageManager;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class PinnedBar {
    static final String KEY = "pinned_bar";

    private PinnedBar() {
    }

    public static boolean show(boolean z) throws PackageManager.NameNotFoundException {
        if (z) {
            return true;
        }
        try {
            return Settings.enabled(KEY);
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't look over the pinned message bar", th);
            return z;
        }
    }
}
