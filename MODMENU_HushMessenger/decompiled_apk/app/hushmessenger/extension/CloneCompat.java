package app.hushmessenger.extension;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class CloneCompat {
    private static final String DEDUP = ".ClientMessagePushDedupInfoProvider";
    static final String MESSENGER = "com.facebook.orca";
    private static final String RUNNING = running();
    public static final String ATTACHMENTS = own("com.messenger.lovemeizu.tam-attachment");
    public static final String PUSH_DEDUP = own("com.messenger.lovemeizu.ClientMessagePushDedupInfoProvider");
    public static final String MUTED_CHATS = own("content://com.facebook.orca.ClientMessagePushDedupInfoProvider/mutestatus");
    public static final String FRIENDSHIPS = own("content://com.facebook.orca.ClientMessagePushDedupInfoProvider/userfriendship");

    private CloneCompat() {
    }

    static String own(String str) {
        return swap(str, RUNNING);
    }

    static String swap(String str, String str2) {
        try {
            if (!str2.equals(MESSENGER)) {
                str = str.replace(MESSENGER, str2);
            }
            return str;
        } catch (Throwable th) {
            return str;
        }
    }

    private static String running() {
        try {
            return packageOf(Settings.appContext, Application.getProcessName());
        } catch (Throwable th) {
            return MESSENGER;
        }
    }

    static String packageOf(Context context, String str) {
        if (context != null) {
            return context.getPackageName();
        }
        if (str == null || str.isEmpty()) {
            return MESSENGER;
        }
        int iIndexOf = str.indexOf(58);
        return iIndexOf < 0 ? str : str.substring(0, iIndexOf);
    }
}
