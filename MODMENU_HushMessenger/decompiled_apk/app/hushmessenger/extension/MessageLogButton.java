package app.hushmessenger.extension;

import X.1i4;
import X.201;
import X.2Ux;
import X.2V0;
import X.2VC;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class MessageLogButton {
    static final String CHAT_KEY = "message_log_chat_row";
    static final int CHAT_ROW_ID = 1213530115;
    private static final String CHAT_ROW_NAME = "hush_message_log";
    static final String COMPOSER = "ComposerButton";
    static final String ID = "MessengerLMMessageLog";
    static final String KEY = "message_log_button";
    static final String MENU_KEY = "message_log_menu_row";

    static Object button(Context context, Object obj, String str) {
        if (!(obj instanceof FbUserSession)) {
            return null;
        }
        201 r1 = 2V0.A00(context, (FbUserSession) obj, 1i4.A21);
        2Ux r2 = new 2Ux();
        r2.A02 = r1;
        r2.A06 = str;
        r2.A07 = ID;
        return new 2VC(r2);
    }

    static String buttonId(Object obj) {
        if (obj instanceof 2VC) {
            return ((2VC) obj).A07;
        }
        return null;
    }

    private MessageLogButton() {
    }

    static boolean shown() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return Settings.wouldUse("message_log") && sharedPreferences != null && sharedPreferences.getBoolean(KEY, false);
    }

    static boolean inMenu() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return Settings.wouldUse("message_log") && sharedPreferences != null && sharedPreferences.getBoolean(MENU_KEY, false);
    }

    static boolean inChatMenu() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return Settings.wouldUse("message_log") && sharedPreferences != null && sharedPreferences.getBoolean(CHAT_KEY, false);
    }

    static void chatRow(ChatHiding.Route route, Object obj, ArrayList<Object> arrayList) {
        Object objRow;
        try {
            Context context = Settings.appContext;
            if (context == null || !inChatMenu() || (objRow = route.row(CHAT_ROW_ID, CHAT_ROW_NAME, label(context), "CLOCK", "TIMER")) == null) {
                return;
            }
            ChatHiding.place(arrayList, objRow);
            Settings.enabled("message_log");
        } catch (Throwable th) {
            Settings.hookFailed("message_log", "Can't add Message log to the chat menu", th);
        }
    }

    static void chatTapped(ChatHiding.Route route, Object obj) throws PackageManager.NameNotFoundException {
        try {
            Context context = Settings.appContext;
            if (context != null && route.menu.isInstance(obj) && Settings.enabled("message_log")) {
                Object obj2 = route.menuSummary.get(obj);
                if (route.summary.isInstance(obj2)) {
                    open(context, route.key(obj2));
                }
            }
        } catch (Throwable th) {
            Settings.hookFailed("message_log", "Can't open the message log", th);
        }
    }

    public static void add(List<Object> list, Context context, Object obj) throws PackageManager.NameNotFoundException {
        Object objButton;
        if (list == null || context == null) {
            return;
        }
        try {
            if (shown() && (objButton = button(context, obj, label(context))) != null) {
                place(list, objButton, new Function() { // from class: app.hushmessenger.extension.MessageLogButton$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return MessageLogButton.buttonId(obj2);
                    }
                });
            }
        } catch (Throwable th) {
            Settings.hookFailed("message_log", "Can't add the message log button", th);
        }
    }

    static void place(List<Object> list, Object obj, Function<Object, String> function) {
        int size = list.size();
        for (int i = 0; i < list.size(); i++) {
            Object obj2 = list.get(i);
            if (obj2 != null) {
                if (COMPOSER.equals(function.apply(obj2))) {
                    size = i;
                    break;
                }
            } else {
                size = Math.min(size, i);
            }
        }
        list.add(size, obj);
    }

    static String label(Context context) {
        return new SettingsText(context).get("message_log_title", new Object[0]);
    }

    public static boolean clicked(View view, String str) {
        if (!ID.equals(str) || view == null) {
            return false;
        }
        open(view.getContext());
        return true;
    }

    static void open(Context context) {
        open(context, null);
    }

    static void open(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("hush_open_message_log", true);
            if (str != null && !str.isEmpty()) {
                bundle.putString("hush_message_log_thread", str);
            }
            HostScreens.openStudio(context, bundle);
        } catch (Throwable th) {
            Settings.hookFailed("message_log", "Can't open the message log", th);
        }
    }
}
