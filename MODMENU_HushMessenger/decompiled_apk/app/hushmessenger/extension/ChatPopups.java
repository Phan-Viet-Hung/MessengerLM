package app.hushmessenger.extension;

import android.app.NotificationChannel;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ChatPopups {
    private static final String CHATS_CHANNEL = "messenger_orca_050_messaging";
    private static final String KEY = "chat_popups";

    private ChatPopups() {
    }

    public static boolean keepChannel(NotificationChannel notificationChannel, int i) throws PackageManager.NameNotFoundException {
        if (notificationChannel != null) {
            try {
                if (i < notificationChannel.getImportance() && isChats(notificationChannel) && inEffect()) {
                    return true;
                }
            } catch (RuntimeException e) {
                Settings.hookFailed(KEY, "Couldn't check the Chats channel", e);
                return false;
            }
        }
        return false;
    }

    public static boolean raiseChannel(NotificationChannel notificationChannel) throws PackageManager.NameNotFoundException {
        if (notificationChannel != null) {
            try {
                if (Build.VERSION.SDK_INT >= 29 && isChats(notificationChannel) && !notificationChannel.hasUserSetImportance() && inEffect()) {
                    return true;
                }
            } catch (RuntimeException e) {
                Settings.hookFailed(KEY, "Couldn't check the Chats channel", e);
                return false;
            }
        }
        return false;
    }

    private static boolean isChats(NotificationChannel notificationChannel) {
        String id = notificationChannel.getId();
        return id != null && id.startsWith(CHATS_CHANNEL);
    }

    private static boolean inEffect() {
        return Settings.running() && !Settings.forceChatHeads();
    }
}
