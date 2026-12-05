package app.hushmessenger.extension;

import android.content.pm.PackageManager;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class StoryTray {
    static final String KEY = "story_create_tile";

    private StoryTray() {
    }

    public static Object ownTile(Object obj) throws PackageManager.NameNotFoundException {
        if (obj != null) {
            try {
                if (Settings.enabled(KEY)) {
                    return null;
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't look over the Create story tile", th);
                return obj;
            }
        }
        return obj;
    }
}
