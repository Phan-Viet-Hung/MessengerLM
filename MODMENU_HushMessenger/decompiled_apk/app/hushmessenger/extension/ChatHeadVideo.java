package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ChatHeadVideo {
    static final String KEY = "chat_head_video";
    static final Set<String> LAYER_LEAVES_A_BOX = Collections.unmodifiableSet(new HashSet(Arrays.asList("huawei", "honor")));

    private ChatHeadVideo() {
    }

    public static boolean textureView(Context context, boolean z) throws PackageManager.NameNotFoundException {
        if (z) {
            return true;
        }
        if (context != null) {
            try {
                if (Settings.running() && (layerLeavesABox() || inChatHead(context))) {
                    return true;
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Couldn't tell where a video plays", th);
                return false;
            }
        }
        return false;
    }

    static boolean layerLeavesABox() {
        String str = Build.MANUFACTURER;
        return str != null && LAYER_LEAVES_A_BOX.contains(str.trim().toLowerCase(Locale.US));
    }

    static boolean inChatHead(Context context) {
        return ChatJump.activity(context) == null;
    }
}
