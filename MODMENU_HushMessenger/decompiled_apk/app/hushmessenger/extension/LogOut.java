package app.hushmessenger.extension;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class LogOut {
    private static final String CALL = "(Landroid/content/Context;)V";

    private LogOut() {
    }

    static Method route(String str, ClassLoader classLoader) {
        int iIndexOf;
        int i;
        if (str == null || !str.startsWith("L") || !str.endsWith(CALL) || (iIndexOf = str.indexOf(";->")) < 2 || (i = iIndexOf + 3) >= str.length() - CALL.length()) {
            return null;
        }
        try {
            Method declaredMethod = Class.forName(str.substring(1, iIndexOf).replace('/', '.'), false, classLoader).getDeclaredMethod(str.substring(i, str.length() - CALL.length()), Context.class);
            if (Modifier.isStatic(declaredMethod.getModifiers()) && declaredMethod.getReturnType() == Void.TYPE) {
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
            return null;
        } catch (LinkageError | ReflectiveOperationException | SecurityException e) {
            Log.w("MessengerLM", "Messenger's log out route doesn't resolve", e);
            return null;
        }
    }

    static boolean available() {
        return route(HostScreens.logoutRoute(), LogOut.class.getClassLoader()) != null;
    }

    static boolean start(Context context, String str) {
        Method methodRoute = route(str, LogOut.class.getClassLoader());
        if (methodRoute == null) {
            return false;
        }
        try {
            methodRoute.invoke(null, context);
            return true;
        } catch (IllegalAccessException | RuntimeException | InvocationTargetException e) {
            Log.e("MessengerLM", "Can't start Messenger's log out", e);
            return false;
        }
    }
}
