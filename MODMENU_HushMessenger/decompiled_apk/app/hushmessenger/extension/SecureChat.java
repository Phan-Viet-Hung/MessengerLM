package app.hushmessenger.extension;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.view.View;
import android.view.Window;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class SecureChat {
    static final String KEY = "secure_chat";
    private static final int SECURE = 8192;
    private static final Set<View> watched = Collections.newSetFromMap(new WeakHashMap());
    private static final Map<View, Window> securing = new WeakHashMap();
    private static final Set<Window> theirs = Collections.newSetFromMap(new WeakHashMap());

    private SecureChat() {
    }

    public static void chatShown(Object obj, View view) throws PackageManager.NameNotFoundException {
        if (view == null) {
            return;
        }
        try {
            if (watched.add(view)) {
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: app.hushmessenger.extension.SecureChat.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view2) throws PackageManager.NameNotFoundException {
                        SecureChat.secure(view2);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view2) throws PackageManager.NameNotFoundException {
                        SecureChat.release(view2);
                    }
                });
            }
            if (view.isAttachedToWindow()) {
                secure(view);
            }
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't hold the chat's window secure", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void secure(View view) throws PackageManager.NameNotFoundException {
        Window windowWindowOf;
        try {
            if (!Settings.enabled(KEY) || securing.containsKey(view) || (windowWindowOf = windowOf(view)) == null) {
                return;
            }
            if (!securing.containsValue(windowWindowOf) && (windowWindowOf.getAttributes().flags & SECURE) != 0) {
                theirs.add(windowWindowOf);
            }
            securing.put(view, windowWindowOf);
            windowWindowOf.addFlags(SECURE);
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't hold the chat's window secure", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void release(View view) throws PackageManager.NameNotFoundException {
        try {
            Window windowRemove = securing.remove(view);
            if (windowRemove == null || securing.containsValue(windowRemove) || theirs.remove(windowRemove)) {
                return;
            }
            windowRemove.clearFlags(SECURE);
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't give the chat's window back", th);
        }
    }

    private static Window windowOf(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow();
            }
        }
        return null;
    }
}
