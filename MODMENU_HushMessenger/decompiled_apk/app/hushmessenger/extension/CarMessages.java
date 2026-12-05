package app.hushmessenger.extension;

import android.app.PendingIntent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class CarMessages {
    static final String ALLOW_GENERATED_REPLIES = "android.support.allowGeneratedReplies";
    static final String CONVERSATION = "car_conversation";
    static final String EXTRAS = "extras";
    static final String ICON = "icon";
    static final String INTENT = "actionIntent";
    static final String INVISIBLE_ACTIONS = "invisible_actions";
    static final String KEY = "car_messages";
    static final int MARK_AS_READ = 2;
    static final String ON_READ = "on_read";
    static final String SEMANTIC_ACTION = "semanticAction";
    static final String SHOWS_USER_INTERFACE = "showsUserInterface";
    static final String TITLE = "title";

    private CarMessages() {
    }

    public static boolean carExtension(boolean z) {
        return z || Settings.enabled(KEY);
    }

    public static void markRead(Bundle bundle) throws PackageManager.NameNotFoundException {
        if (bundle == null || !Settings.enabled(KEY)) {
            return;
        }
        try {
            Bundle bundle2 = bundle.getBundle(CONVERSATION);
            Parcelable parcelable = bundle2 == null ? null : bundle2.getParcelable(ON_READ);
            if (parcelable instanceof PendingIntent) {
                Bundle bundle3 = bundle.getBundle(INVISIBLE_ACTIONS);
                if (bundle3 == null) {
                    bundle3 = new Bundle();
                }
                for (int i = 0; i < bundle3.size(); i++) {
                    Bundle bundle4 = bundle3.getBundle(Integer.toString(i));
                    if (bundle4 == null || bundle4.getInt(SEMANTIC_ACTION) == 2) {
                        return;
                    }
                }
                bundle3.putBundle(Integer.toString(bundle3.size()), action((PendingIntent) parcelable));
                bundle.putBundle(INVISIBLE_ACTIONS, bundle3);
            }
        } catch (RuntimeException e) {
            Settings.hookFailed(KEY, "Couldn't add the Android Auto mark-as-read action", e);
        }
    }

    static Bundle action(PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(ALLOW_GENERATED_REPLIES, false);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ICON, 0);
        bundle2.putCharSequence(TITLE, "Mark as read");
        bundle2.putParcelable(INTENT, pendingIntent);
        bundle2.putBundle(EXTRAS, bundle);
        bundle2.putBoolean(SHOWS_USER_INTERFACE, false);
        bundle2.putInt(SEMANTIC_ACTION, 2);
        return bundle2;
    }
}
