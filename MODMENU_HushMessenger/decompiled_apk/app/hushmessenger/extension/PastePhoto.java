package app.hushmessenger.extension;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class PastePhoto {
    private static final int CHATS = 8;
    private static final String GIF = "image/gif";
    static final String KEY = "paste_photo";
    private static final List<Chat> chats = new ArrayList();

    private PastePhoto() {
    }

    private static final class Chat {
        final WeakReference<Object> fragment;
        final WeakReference<View> view;

        Chat(Object obj, View view) {
            this.fragment = new WeakReference<>(obj);
            this.view = new WeakReference<>(view);
        }
    }

    public static void chatShown(Object obj, View view) throws PackageManager.NameNotFoundException {
        if (obj == null || view == null) {
            return;
        }
        try {
            if (!Settings.wouldUse(KEY)) {
                return;
            }
            synchronized (chats) {
                for (int size = chats.size() - 1; size >= 0; size--) {
                    Chat chat = chats.get(size);
                    Object obj2 = chat.fragment.get();
                    if (obj2 == null || chat.view.get() == null || obj2 == obj) {
                        chats.remove(size);
                    }
                }
                chats.add(new Chat(obj, view));
                while (chats.size() > CHATS) {
                    chats.remove(0);
                }
            }
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't follow the chat you opened", e);
        }
    }

    public static boolean pasted(View view, ClipData clipData) throws PackageManager.NameNotFoundException {
        Uri uri;
        String type;
        Object objChatFor;
        try {
            Context context = Settings.appContext;
            if (view == null || clipData == null || context == null || clipData.getItemCount() != 1 || !Settings.wouldUse(KEY) || (uri = clipData.getItemAt(0).getUri()) == null || !"content".equals(uri.getScheme()) || (type = context.getContentResolver().getType(uri)) == null) {
                return false;
            }
            String lowerCase = type.toLowerCase(Locale.ROOT);
            if (lowerCase.startsWith("image/") && !lowerCase.startsWith(GIF) && (objChatFor = chatFor(view)) != null && Settings.enabled(KEY)) {
                return handOver(objChatFor, GalleryPicker.chatItem(uri, type));
            }
            return false;
        } catch (RuntimeException e) {
            Settings.hookFailed(KEY, "Couldn't put the pasted photo in the chat", e);
            return false;
        }
    }

    private static Object chatFor(View view) {
        synchronized (chats) {
            for (int size = chats.size() - 1; size >= 0; size--) {
                Chat chat = chats.get(size);
                Object obj = chat.fragment.get();
                View view2 = chat.view.get();
                if (obj == null || view2 == null) {
                    chats.remove(size);
                } else if (holds(view2, view)) {
                    return obj;
                }
            }
            return null;
        }
    }

    private static boolean holds(View view, View view2) {
        while (view2 != null) {
            if (view2 == view) {
                return true;
            }
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    private static boolean handOver(Object obj, Intent intent) throws PackageManager.NameNotFoundException {
        try {
            obj.getClass().getMethod("onActivityResult", Integer.TYPE, Integer.TYPE, Intent.class).invoke(obj, 1112, -1, intent);
            return true;
        } catch (ReflectiveOperationException | RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Couldn't hand the pasted photo to the chat", e);
            return false;
        }
    }
}
