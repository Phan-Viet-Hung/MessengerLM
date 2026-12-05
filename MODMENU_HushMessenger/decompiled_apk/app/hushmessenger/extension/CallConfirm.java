package app.hushmessenger.extension;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class CallConfirm {
    static final String KEY = "call_confirm";
    static final String VIDEO_TAG = "video_call_button";
    static volatile Asker asker = new Asker() { // from class: app.hushmessenger.extension.CallConfirm$$ExternalSyntheticLambda1
        @Override // app.hushmessenger.extension.CallConfirm.Asker
        public final void ask(View view, boolean z, Runnable runnable) {
            CallConfirm.showQuestion(view, z, runnable);
        }
    };
    private static Object passing;

    interface Asker {
        void ask(View view, boolean z, Runnable runnable);
    }

    private CallConfirm() {
    }

    static void guard(List<Object> list) {
        if (list != null) {
            try {
                if (!Settings.enabled(KEY)) {
                    return;
                }
                for (Object obj : list) {
                    if (obj != null && MarkReadButton.isCall(obj)) {
                        guard(obj, MarkReadButton.hasTag(obj, VIDEO_TAG));
                    }
                }
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't ask before a call", th);
            }
        }
    }

    public static boolean profileCall(final Object obj, final Context context, final View view, final Object obj2, int i) throws PackageManager.NameNotFoundException {
        if (obj != null) {
            try {
                if (obj != passing && Settings.enabled(KEY)) {
                    final Method methodProfileTap = profileTap(obj, obj2);
                    if (methodProfileTap == null) {
                        throw new IllegalStateException("No tap on " + obj.getClass().getName());
                    }
                    asker.ask(view, i != 0, new Runnable() { // from class: app.hushmessenger.extension.CallConfirm$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CallConfirm.placeProfileCall(methodProfileTap, obj, context, view, obj2);
                        }
                    });
                    return true;
                }
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't ask before the call", th);
                return false;
            }
        }
        return false;
    }

    private static Method profileTap(Object obj, Object obj2) {
        Method method = null;
        for (Method method2 : obj.getClass().getDeclaredMethods()) {
            Class<?>[] parameterTypes = method2.getParameterTypes();
            if (!Modifier.isStatic(method2.getModifiers()) && method2.getReturnType() == Boolean.TYPE && parameterTypes.length == 3 && parameterTypes[0] == Context.class && parameterTypes[1] == View.class && !parameterTypes[2].isPrimitive() && (obj2 == null || parameterTypes[2].isInstance(obj2))) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static void placeProfileCall(Method method, Object obj, Context context, View view, Object obj2) {
        passing = obj;
        try {
            method.invoke(obj, context, view, obj2);
        } catch (Throwable th) {
            try {
                Settings.hookFailed(KEY, "The call didn't start after Call", th);
            } finally {
                passing = null;
            }
        }
    }

    public static void built(Object obj) throws PackageManager.NameNotFoundException {
        if (obj != null) {
            try {
                if (Settings.enabled(KEY) && MarkReadButton.isCall(obj)) {
                    guard(obj, MarkReadButton.hasTag(obj, VIDEO_TAG));
                }
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't ask before a call", th);
            }
        }
    }

    static int guard(Object obj, boolean z) throws IllegalAccessException {
        int i = 0;
        for (Object obj2 : MarkReadButton.layers(obj)) {
            for (Class<?> superclass = obj2.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers()) && isTapListener(field.getType())) {
                        field.setAccessible(true);
                        Object obj3 = field.get(obj2);
                        if (obj3 != null && asking(obj3) == null) {
                            field.set(obj2, Proxy.newProxyInstance(field.getType().getClassLoader(), new Class[]{field.getType()}, new Asking(obj3, z)));
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    static boolean isTapListener(Class<?> cls) {
        if (!cls.isInterface()) {
            return false;
        }
        Method method = null;
        for (Method method2 : cls.getMethods()) {
            if (Modifier.isAbstract(method2.getModifiers())) {
                if (method != null) {
                    return false;
                }
                method = method2;
            }
        }
        return method != null && "onClick".equals(method.getName()) && method.getReturnType() == Void.TYPE && method.getParameterTypes().length == 1 && method.getParameterTypes()[0] == View.class;
    }

    static Asking asking(Object obj) {
        if (obj == null || !Proxy.isProxyClass(obj.getClass())) {
            return null;
        }
        InvocationHandler invocationHandler = Proxy.getInvocationHandler(obj);
        if (invocationHandler instanceof Asking) {
            return (Asking) invocationHandler;
        }
        return null;
    }

    static void showQuestion(View view, boolean z, final Runnable runnable) {
        Context context = view.getContext();
        SettingsText settingsText = new SettingsText(context);
        ChatJump.showOverChat(new AlertDialog.Builder(context, MaterialYouTheme.chatDialogTheme()).setMessage(settingsText.get(z ? "call_confirm_video" : "call_confirm_audio", new Object[0])).setPositiveButton(settingsText.get("call_confirm_call", new Object[0]), new DialogInterface.OnClickListener() { // from class: app.hushmessenger.extension.CallConfirm$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                runnable.run();
            }
        }).setNegativeButton(settingsText.get("call_confirm_cancel", new Object[0]), (DialogInterface.OnClickListener) null).create(), context);
    }

    static final class Asking implements InvocationHandler {
        final Object listener;
        final boolean video;

        Asking(Object obj, boolean z) {
            this.listener = obj;
            this.video = z;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, final Method method, final Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                String name = method.getName();
                switch (name.hashCode()) {
                    case -1295482945:
                        if (name.equals("equals")) {
                            Asking asking = CallConfirm.asking(objArr[0]);
                            if (objArr[0] != obj) {
                                if (!this.listener.equals(asking != null ? asking.listener : objArr[0])) {
                                    return false;
                                }
                            }
                            return true;
                        }
                        break;
                    case 147696667:
                        if (name.equals("hashCode")) {
                            return Integer.valueOf(this.listener.hashCode());
                        }
                        break;
                }
                return this.listener.toString();
            }
            if ("onClick".equals(method.getName()) && objArr != null && objArr.length == 1 && (objArr[0] instanceof View)) {
                View view = (View) objArr[0];
                try {
                    if (Settings.enabled(CallConfirm.KEY)) {
                        CallConfirm.asker.ask(view, this.video, new Runnable() { // from class: app.hushmessenger.extension.CallConfirm$Asking$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() throws PackageManager.NameNotFoundException {
                                this.f$0.m28lambda$0$apphushmessengerextensionCallConfirm$Asking(method, objArr);
                            }
                        });
                        return null;
                    }
                } catch (Throwable th) {
                    Settings.hookFailed(CallConfirm.KEY, "Can't ask before the call", th);
                }
            }
            return call(method, objArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: pass, reason: merged with bridge method [inline-methods] */
        public void m28lambda$0$apphushmessengerextensionCallConfirm$Asking(Method method, Object[] objArr) throws PackageManager.NameNotFoundException {
            try {
                call(method, objArr);
            } catch (Throwable th) {
                Settings.hookFailed(CallConfirm.KEY, "The call didn't start after Call", th);
            }
        }

        private Object call(Method method, Object[] objArr) throws Throwable {
            method.setAccessible(true);
            try {
                return method.invoke(this.listener, objArr);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }
}
