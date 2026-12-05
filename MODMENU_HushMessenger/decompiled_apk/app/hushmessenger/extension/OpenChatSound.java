package app.hushmessenger.extension;

import android.content.pm.PackageManager;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class OpenChatSound {
    static final String KEY = "open_chat_sound";

    private OpenChatSound() {
    }

    public static boolean play(boolean z) throws PackageManager.NameNotFoundException {
        if (z) {
            try {
                if (Settings.enabled(KEY)) {
                    return true;
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't play the open chat sound", th);
                return false;
            }
        }
        return false;
    }
}
