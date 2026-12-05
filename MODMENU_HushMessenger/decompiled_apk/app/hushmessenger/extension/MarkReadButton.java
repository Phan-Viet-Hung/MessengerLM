package app.hushmessenger.extension;

import X.19I;
import X.1i4;
import X.4sW;
import X.55h;
import X.ANR;
import X.BlY;
import X.DBg;
import X.HqA;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class MarkReadButton {
    static final String DETAILS_TAG = "settings_button";
    static final String GROUP_HOME = "HomebaseRepository";
    static final String KEY = "mark_read_button";
    static final String META_AI_TAG = "thread_view_meta_ai_button";
    static final int MOST_BUTTONS = 3;
    static final int MOST_HELD = 32;
    static final int MOST_LAYERS = 3;
    static final String VIEW_TAG = "hush_mark_read_button";
    static final Map<Object, HeldSeen> held = new LinkedHashMap<Object, HeldSeen>(16, 0.75f, true) { // from class: app.hushmessenger.extension.MarkReadButton.1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Object, HeldSeen> entry) {
            return size() > MarkReadButton.MOST_HELD;
        }
    };
    private static final ThreadLocal<Boolean> replaying = new ThreadLocal<>();
    static final String[] CALL_TAGS = {"audio_call_button", "audio_call_button_green_dot", "audio_call_button_green_icon_and_subheader", "call_request_button", "video_call_button"};

    static Object build(Object obj) {
        if (!(obj instanceof BlY)) {
            return null;
        }
        BlY blY = (BlY) obj;
        FbUserSession fbUserSession = blY.A0b;
        ThreadKey threadKey = blY.A0V;
        ThreadViewColorScheme threadViewColorScheme = blY.A0Y;
        if (threadViewColorScheme != null) {
            return button(fbUserSession, threadKey, threadViewColorScheme.A0G);
        }
        return null;
    }

    static Object button(Object obj, Object obj2, Object obj3) {
        Object objTag = tag(obj, obj2);
        if (objTag == null || !(obj3 instanceof MigColorScheme)) {
            return null;
        }
        55h r3 = new 55h(label());
        r3.A08 = (MigColorScheme) obj3;
        HqA.A1F(1i4.A2l, 19I.A07(ANR.A0R()), r3);
        r3.A0A = VIEW_TAG;
        r3.A06 = new DBg(objTag, 2);
        return new 4sW(r3);
    }

    private MarkReadButton() {
    }

    static final class Tag {
        final WeakReference<Object> session;
        final WeakReference<Object> thread;

        Tag(Object obj, Object obj2) {
            this.session = new WeakReference<>(obj);
            this.thread = new WeakReference<>(obj2);
        }
    }

    static final class HeldSeen {
        final WeakReference<Object> handler;
        final String messageId;
        final WeakReference<Object> session;

        HeldSeen(Object obj, Object obj2, String str) {
            this.session = new WeakReference<>(obj);
            this.handler = new WeakReference<>(obj2);
            this.messageId = str;
        }
    }

    static boolean shown() {
        return Settings.wouldUse("hide_read_receipts") && Settings.enabled(KEY);
    }

    static boolean replaying() {
        return Boolean.TRUE.equals(replaying.get());
    }

    static void hold(Object obj, Object obj2, Object obj3, String str) {
        if (obj == null || obj2 == null || obj3 == null || !Settings.wouldUse("hide_read_receipts")) {
            return;
        }
        synchronized (held) {
            held.put(obj2, new HeldSeen(obj, obj3, str));
        }
    }

    static boolean reacted(final Object obj) {
        HeldSeen heldSeen;
        synchronized (held) {
            heldSeen = held.get(obj);
        }
        final Object obj2 = heldSeen == null ? null : heldSeen.session.get();
        if (obj2 == null) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: app.hushmessenger.extension.MarkReadButton$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                MarkReadButton.lambda$0(obj2, obj);
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(runnable);
            return true;
        }
        runnable.run();
        return true;
    }

    static /* synthetic */ void lambda$0(Object obj, Object obj2) throws PackageManager.NameNotFoundException {
        try {
            sendHeld(obj, obj2);
        } catch (Throwable th) {
            Settings.hookFailed("hide_read_receipts", "Can't send Seen for the chat you reacted in", th);
        }
    }

    public static void add(List<Object> list, Object obj) throws PackageManager.NameNotFoundException {
        CallButtons.blank(list);
        CallConfirm.guard(list);
        if (list != null) {
            try {
                if (shown()) {
                    place(list, build(obj));
                }
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't add the Mark as read button", th);
            }
        }
    }

    public static List<Object> addTo(List<Object> list, Object obj, Object obj2, Object obj3) throws PackageManager.NameNotFoundException {
        List<Object> listWithout = CallButtons.without(list);
        CallConfirm.guard(listWithout);
        if (listWithout != null) {
            try {
                if (shown()) {
                    Object objButton = button(obj, obj2, obj3);
                    if (objButton == null) {
                        return listWithout;
                    }
                    ArrayList arrayList = new ArrayList(listWithout);
                    return place(arrayList, objButton) ? arrayList : listWithout;
                }
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't add the Mark as read button", th);
                return listWithout;
            }
        }
        return listWithout;
    }

    static boolean place(List<Object> list, Object obj) throws IllegalAccessException {
        if (obj == null) {
            return false;
        }
        int i = -1;
        int i2 = 0;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Object obj2 = list.get(i4);
            if (obj2 != null && (i2 = i2 + 1) <= 3) {
                if (i < 0 && isDetails(obj2)) {
                    i = i4;
                } else if ((obj2.getClass() == obj.getClass() || givesWay(obj2)) && !isCall(obj2)) {
                    i3 = i4;
                }
            }
        }
        if (i < 0 || i2 < 3) {
            if (i < 0) {
                if (i2 >= 3) {
                    if (i3 < 0) {
                        return false;
                    }
                    list.set(i3, obj);
                    return true;
                }
                list.add(obj);
                return true;
            }
            list.add(i, obj);
            return true;
        }
        list.set(i, obj);
        return true;
    }

    static boolean isDetails(Object obj) throws IllegalAccessException {
        return hasTag(obj, DETAILS_TAG);
    }

    static boolean givesWay(Object obj) throws IllegalAccessException {
        if (hasTag(obj, META_AI_TAG)) {
            return true;
        }
        Iterator<Object> it = layers(obj).iterator();
        while (it.hasNext()) {
            for (Class<?> superclass = it.next().getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers()) && GROUP_HOME.equals(field.getType().getSimpleName())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static List<Object> layers(Object obj) throws IllegalAccessException {
        ArrayList arrayList = new ArrayList(2);
        while (obj != null && arrayList.size() < 3 && !arrayList.contains(obj)) {
            arrayList.add(obj);
            obj = wrapped(obj);
        }
        return arrayList;
    }

    static Object wrapped(Object obj) throws IllegalAccessException {
        Class<?> cls = obj.getClass();
        for (Class<?> superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                Class<?> type = field.getType();
                if (!Modifier.isStatic(field.getModifiers()) && type != Object.class && type != cls && !type.isInterface() && type.isAssignableFrom(cls)) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null && obj2 != obj) {
                        return obj2;
                    }
                }
            }
        }
        return null;
    }

    static boolean isCall(Object obj) throws IllegalAccessException {
        for (String str : CALL_TAGS) {
            if (hasTag(obj, str)) {
                return true;
            }
        }
        return false;
    }

    static boolean hasTag(Object obj, String str) throws IllegalAccessException {
        for (Object obj2 : layers(obj)) {
            for (Class<?> superclass = obj2.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers()) && field.getType() == String.class) {
                        field.setAccessible(true);
                        if (str.equals(field.get(obj2))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static Object tag(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return new Tag(obj, obj2);
    }

    public static String label() {
        Context context = Settings.appContext;
        return context == null ? SettingsText.ENGLISH.get("mark_read") : new SettingsText(context).get("mark_read", new Object[0]);
    }

    public static boolean clicked(Object obj, View view) throws PackageManager.NameNotFoundException {
        if (!(obj instanceof Tag)) {
            return false;
        }
        try {
            boolean zMarkRead = markRead((Tag) obj);
            Context context = view == null ? Settings.appContext : view.getContext();
            if (context != null) {
                Toast.makeText(context, new SettingsText(context).get(zMarkRead ? "mark_read_done" : "mark_read_nothing", new Object[0]), 0).show();
                return true;
            }
            return true;
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't mark the chat read", th);
            return true;
        }
    }

    static boolean markRead(Tag tag) throws ReflectiveOperationException {
        return sendHeld(tag.session.get(), tag.thread.get());
    }

    static boolean sendHeld(Object obj, Object obj2) throws ReflectiveOperationException {
        HeldSeen heldSeen;
        Method job;
        if (obj == null || obj2 == null) {
            return false;
        }
        synchronized (held) {
            heldSeen = held.get(obj2);
        }
        Object obj3 = heldSeen == null ? null : heldSeen.handler.get();
        if (obj3 == null || !obj.equals(heldSeen.session.get()) || (job = readJob(obj3.getClass(), obj)) == null) {
            return false;
        }
        replaying.set(Boolean.TRUE);
        try {
            job.invoke(null, obj, obj3, heldSeen.messageId);
            replaying.remove();
            synchronized (held) {
                held.remove(obj2, heldSeen);
            }
            return true;
        } catch (Throwable th) {
            replaying.remove();
            throw th;
        }
    }

    static Method readJob(Class<?> cls, Object obj) {
        Method method = null;
        for (Method method2 : cls.getDeclaredMethods()) {
            Class<?>[] parameterTypes = method2.getParameterTypes();
            if (Modifier.isStatic(method2.getModifiers()) && method2.getReturnType() == Void.TYPE && parameterTypes.length == 3 && parameterTypes[0].isInstance(obj) && parameterTypes[1] == cls && parameterTypes[2] == String.class) {
                if (method != null) {
                    return null;
                }
                method = method2;
            }
        }
        if (method != null) {
            method.setAccessible(true);
        }
        return method;
    }
}
