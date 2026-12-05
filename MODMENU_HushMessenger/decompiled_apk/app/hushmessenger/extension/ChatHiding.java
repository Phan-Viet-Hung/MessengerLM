package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ChatHiding {
    static final String KEY = "hidden_chats";
    private static final long RELOAD_MILLIS = 2000;
    static final int ROW_ID = 1213530113;
    private static final String ROW_NAME = "hush_hide_chat";
    static final String SAVED = "hidden_chat_keys_";
    private static LinkedHashMap<String, String> hidden;
    private static long noAccountUntil;
    static Route route;
    private static String savedUnder;
    private static final List<WeakReference<Object>> suppliers = new ArrayList();

    private ChatHiding() {
    }

    static synchronized void resetForTests() {
        route = null;
        hidden = null;
        savedUnder = null;
        noAccountUntil = 0L;
        suppliers.clear();
    }

    static synchronized void forget() {
        hidden = null;
        savedUnder = null;
        noAccountUntil = 0L;
    }

    public static Object inboxRows(Object obj, Object obj2) throws PackageManager.NameNotFoundException {
        try {
            Route route2 = route();
            if (route2 != null && obj != null && (obj2 instanceof List)) {
                List list = (List) obj2;
                if (!list.isEmpty()) {
                    SpecialContacts.chats(route2, list);
                }
                synchronized (ChatHiding.class) {
                    remember(obj);
                    Map<String, String> mapSaved = saved();
                    if (!mapSaved.isEmpty() && !list.isEmpty() && Settings.enabled(KEY)) {
                        ArrayList arrayList = new ArrayList(list.size());
                        for (Object obj3 : list) {
                            if (!route2.summary.isInstance(obj3) || !mapSaved.containsKey(route2.key(obj3))) {
                                arrayList.add(obj3);
                            }
                        }
                        return arrayList.size() == list.size() ? obj2 : route2.copyOf(arrayList);
                    }
                    return obj2;
                }
            }
            return obj2;
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't hide chosen chats", th);
            return obj2;
        }
    }

    public static void menuRows(Object obj, ArrayList<Object> arrayList) throws PackageManager.NameNotFoundException {
        boolean z;
        try {
            Route route2 = route();
            if (route2 != null && arrayList != null && route2.menu.isInstance(obj)) {
                Object obj2 = route2.menuSummary.get(obj);
                if (route2.summary.isInstance(obj2)) {
                    if (Settings.wouldUse(KEY)) {
                        try {
                            synchronized (ChatHiding.class) {
                                z = !asked().containsKey(route2.key(obj2));
                            }
                            Object objRow = route2.row(label(z ? "hidden_chats_hide" : "hidden_chats_show"), z ? "EYE_CROSS" : "EYE");
                            if (objRow != null) {
                                place(arrayList, objRow);
                                Settings.enabled(KEY);
                            }
                        } catch (Throwable th) {
                            Settings.hookFailed(KEY, "Can't add Hide from chat list", th);
                        }
                    }
                    SpecialContacts.menuRow(route2, obj2, arrayList);
                    MessageLogButton.chatRow(route2, obj2, arrayList);
                }
            }
        } catch (Throwable th2) {
            Settings.hookFailed(KEY, "Can't add Hide from chat list", th2);
        }
    }

    static void place(ArrayList<Object> arrayList, Object obj) {
        int iIndexOf = arrayList.indexOf(null);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, obj);
        } else {
            arrayList.add(obj);
        }
    }

    public static boolean menuTapped(Object obj, int i) throws PackageManager.NameNotFoundException {
        if (i == 1213530114) {
            try {
                Route route2 = route();
                if (route2 != null) {
                    SpecialContacts.menuTapped(route2, obj);
                }
            } catch (Throwable th) {
                Settings.hookFailed("special_contacts", "Can't track this person", th);
            }
            return true;
        }
        if (i == 1213530115) {
            try {
                Route route3 = route();
                if (route3 != null) {
                    MessageLogButton.chatTapped(route3, obj);
                }
            } catch (Throwable th2) {
                Settings.hookFailed("message_log", "Can't open the message log", th2);
            }
            return true;
        }
        if (i != ROW_ID) {
            return false;
        }
        try {
            Route route4 = route();
            if (route4 != null && route4.menu.isInstance(obj) && Settings.enabled(KEY)) {
                Object obj2 = route4.menuSummary.get(obj);
                if (!route4.summary.isInstance(obj2)) {
                    return true;
                }
                String strKey = route4.key(obj2);
                synchronized (ChatHiding.class) {
                    Map<String, String> mapAsked = asked();
                    if (savedUnder == null) {
                        changed(route4, "hidden_chats_failed");
                        return true;
                    }
                    boolean z = mapAsked.remove(strKey) == null;
                    if (z) {
                        mapAsked.put(strKey, route4.name(obj2, savedUnder));
                    }
                    save();
                    changed(route4, z ? "hidden_chats_hidden" : "hidden_chats_shown");
                }
                return true;
            }
            return true;
        } catch (Throwable th3) {
            Settings.hookFailed(KEY, "Can't hide this chat", th3);
        }
    }

    static List<String[]> chosen() {
        ArrayList arrayList = new ArrayList();
        synchronized (ChatHiding.class) {
            for (Map.Entry<String, String> entry : asked().entrySet()) {
                arrayList.add(new String[]{entry.getKey(), entry.getValue()});
            }
        }
        return arrayList;
    }

    static boolean unhide(String str) throws PackageManager.NameNotFoundException {
        synchronized (ChatHiding.class) {
            if (asked().remove(str) == null) {
                return false;
            }
            save();
            try {
                Route route2 = route();
                if (route2 != null) {
                    changed(route2, null);
                    return true;
                }
                return true;
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't refresh the chat list", th);
                return true;
            }
        }
    }

    private static void changed(final Route route2, final String str) {
        final ArrayList arrayList = new ArrayList();
        synchronized (ChatHiding.class) {
            Iterator<WeakReference<Object>> it = suppliers.iterator();
            while (it.hasNext()) {
                Object obj = it.next().get();
                if (obj == null) {
                    it.remove();
                } else {
                    arrayList.add(obj);
                }
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.ChatHiding$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                ChatHiding.lambda$0(arrayList, route2, str);
            }
        });
    }

    static /* synthetic */ void lambda$0(List list, Route route2, String str) throws PackageManager.NameNotFoundException {
        for (Object obj : list) {
            try {
                InboxRefresh.Route.of(route2.refresh, obj.getClass()).subscribe(obj);
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't refresh the chat list", th);
            }
        }
        Context context = Settings.appContext;
        if (str == null || context == null) {
            return;
        }
        Toast.makeText(context, new SettingsText(context).get(str, new Object[0]), 0).show();
    }

    private static void remember(Object obj) {
        Iterator<WeakReference<Object>> it = suppliers.iterator();
        while (it.hasNext()) {
            Object obj2 = it.next().get();
            if (obj2 == null) {
                it.remove();
            } else if (obj2 == obj) {
                return;
            }
        }
        suppliers.add(new WeakReference<>(obj));
    }

    private static String label(String str) {
        Context context = Settings.appContext;
        return context == null ? SettingsText.ENGLISH.get(str) : new SettingsText(context).get(str, new Object[0]);
    }

    private static Map<String, String> asked() {
        noAccountUntil = 0L;
        return saved();
    }

    private static Map<String, String> saved() {
        if (hidden != null) {
            return hidden;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis < noAccountUntil) {
            return new LinkedHashMap();
        }
        Context context = Settings.appContext;
        String strCurrentUser = context == null ? null : LocalSearchStore.currentUser(context.getDatabasePath(KEY).getParentFile());
        if (strCurrentUser == null || Settings.preferences == null) {
            noAccountUntil = jUptimeMillis + RELOAD_MILLIS;
            return new LinkedHashMap();
        }
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        for (String str : Settings.preferences.getString(SAVED + strCurrentUser, "").split("\n")) {
            int iIndexOf = str.indexOf(9);
            if (iIndexOf > 0) {
                linkedHashMap.put(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
            } else if (!str.isEmpty()) {
                linkedHashMap.put(str, "");
            }
        }
        savedUnder = strCurrentUser;
        hidden = linkedHashMap;
        return linkedHashMap;
    }

    private static void save() {
        if (savedUnder == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : hidden.entrySet()) {
            arrayList.add(entry.getKey() + "\t" + entry.getValue());
        }
        Settings.preferences.edit().putString(SAVED + savedUnder, String.join("\n", arrayList)).apply();
    }

    private static Route route() throws ReflectiveOperationException {
        if (route != null) {
            return route;
        }
        String strHiddenChatRoute = HostScreens.hiddenChatRoute();
        if (strHiddenChatRoute == null || strHiddenChatRoute.isEmpty()) {
            return null;
        }
        route = Route.of(strHiddenChatRoute, ChatHiding.class.getClassLoader());
        return route;
    }

    static final class Route {
        final Method build;
        private final Method copyOf;
        final Setter description;
        final Method factory;
        final Method icon;
        final Field id;
        final Field key;
        final Class<?> menu;
        final Field menuSummary;
        final Field name;
        final Field participant;
        final Field participants;
        final String refresh;
        final Field secretName;
        final Field secretText;
        final Class<?> summary;
        final Method title;
        final Field user;
        final Field userId;

        private Route(Field[] fieldArr, Setter setter, Method[] methodArr, String str) throws NoSuchMethodException {
            this.key = fieldArr[0];
            this.name = fieldArr[1];
            this.participants = fieldArr[2];
            this.participant = fieldArr[3];
            this.user = fieldArr[4];
            this.userId = fieldArr[5];
            this.secretName = fieldArr[6];
            this.secretText = fieldArr[7];
            this.menuSummary = fieldArr[8];
            this.id = fieldArr[9];
            this.description = setter;
            this.factory = methodArr[0];
            this.icon = methodArr[1];
            this.title = methodArr[2];
            this.build = methodArr[3];
            this.summary = this.key.getDeclaringClass();
            this.menu = this.menuSummary.getDeclaringClass();
            this.refresh = str;
            this.copyOf = this.participants.getType().getMethod("copyOf", Collection.class);
            if (!Modifier.isStatic(this.factory.getModifiers()) || !Modifier.isStatic(this.build.getModifiers()) || this.id.getType() != Integer.TYPE || this.icon.getParameterTypes().length != 1 || this.build.getParameterTypes().length != 2) {
                throw new IllegalStateException("The hidden chat route has the wrong shape");
            }
        }

        static Route of(String str, ClassLoader classLoader) throws ReflectiveOperationException {
            String[] strArrSplit = str.split("\\|", -1);
            if (strArrSplit.length != 17) {
                throw shape();
            }
            Field[] fieldArr = new Field[10];
            for (int i = 0; i < 9; i++) {
                fieldArr[i] = field(strArrSplit[i], classLoader);
            }
            fieldArr[9] = field(strArrSplit[10], classLoader);
            return new Route(fieldArr, Setter.of(strArrSplit[13], classLoader), new Method[]{method(strArrSplit[9], classLoader), method(strArrSplit[11], classLoader), method(strArrSplit[12], classLoader), method(strArrSplit[14], classLoader)}, strArrSplit[15] + "|" + strArrSplit[16]);
        }

        static final class Setter {
            private final Field field;
            private final Method method;

            private Setter(Field field, Method method) {
                this.field = field;
                this.method = method;
            }

            static Setter of(String str, ClassLoader classLoader) throws ReflectiveOperationException {
                if (str.indexOf(40) < 0) {
                    Field field = Route.field(str, classLoader);
                    if (field.getType() != String.class) {
                        throw Route.shape();
                    }
                    return new Setter(field, null);
                }
                Method method = Route.method(str, classLoader);
                if (Modifier.isStatic(method.getModifiers()) || method.getReturnType() != Void.TYPE || method.getParameterTypes().length != 1 || method.getParameterTypes()[0] != String.class) {
                    throw Route.shape();
                }
                return new Setter(null, method);
            }

            void set(Object obj, String str) throws Throwable {
                if (this.field == null) {
                    Route.call(this.method, obj, str);
                } else {
                    this.field.set(obj, str);
                }
            }
        }

        String key(Object obj) throws IllegalAccessException {
            return String.valueOf(this.key.get(obj));
        }

        String name(Object obj, String str) throws IllegalAccessException {
            Object obj2;
            Object obj3;
            Object obj4 = this.name.get(obj);
            if (obj4 instanceof String) {
                String str2 = (String) obj4;
                if (!str2.trim().isEmpty()) {
                    return clean(str2);
                }
            }
            ArrayList arrayList = new ArrayList();
            Object obj5 = this.participants.get(obj);
            if (obj5 instanceof Iterable) {
                for (Object obj6 : (Iterable) obj5) {
                    if (this.participant.getDeclaringClass().isInstance(obj6) && (obj2 = this.participant.get(obj6)) != null && ((obj3 = this.user.get(obj2)) == null || !String.valueOf(this.userId.get(obj3)).equals(str))) {
                        Object obj7 = this.secretName.get(obj2);
                        Object obj8 = obj7 == null ? null : this.secretText.get(obj7);
                        if (obj8 instanceof String) {
                            String str3 = (String) obj8;
                            if (!str3.trim().isEmpty()) {
                                arrayList.add(str3.trim());
                            }
                        }
                    }
                }
            }
            return clean(String.join(", ", arrayList));
        }

        String[] other(Object obj, String str) throws IllegalAccessException {
            if (str == null) {
                return null;
            }
            Object obj2 = this.participants.get(obj);
            if (!(obj2 instanceof Iterable)) {
                return null;
            }
            boolean z = false;
            String[] strArr = null;
            for (Object obj3 : (Iterable) obj2) {
                if (this.participant.getDeclaringClass().isInstance(obj3)) {
                    Object obj4 = this.participant.get(obj3);
                    Object obj5 = obj4 == null ? null : this.user.get(obj4);
                    Object obj6 = obj5 == null ? null : this.userId.get(obj5);
                    if (obj6 instanceof String) {
                        String str2 = (String) obj6;
                        if (!str2.isEmpty()) {
                            if (obj6.equals(str) && !z) {
                                z = true;
                            } else {
                                if (strArr != null) {
                                    return null;
                                }
                                Object obj7 = this.secretName.get(obj4);
                                Object obj8 = obj7 == null ? null : this.secretText.get(obj7);
                                strArr = new String[]{str2, obj8 instanceof String ? clean((String) obj8) : ""};
                            }
                        }
                    }
                    return null;
                }
            }
            if (z) {
                return strArr;
            }
            return null;
        }

        private static String clean(String str) {
            return str.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ').trim();
        }

        Object row(String str, String str2) throws Throwable {
            return row(ChatHiding.ROW_ID, ChatHiding.ROW_NAME, str, str2);
        }

        Object row(int i, String str, String str2, String... strArr) throws Throwable {
            Class<?> cls = this.icon.getParameterTypes()[0];
            Object obj = null;
            for (int i2 = 0; obj == null && i2 < strArr.length; i2++) {
                for (Field field : cls.getDeclaredFields()) {
                    if (Modifier.isStatic(field.getModifiers()) && field.getType() == cls) {
                        field.setAccessible(true);
                        Object obj2 = field.get(null);
                        if ((obj2 instanceof Enum) && ((Enum) obj2).name().equals(strArr[i2])) {
                            obj = obj2;
                        }
                    }
                }
            }
            if (obj == null) {
                return null;
            }
            Object objCall = call(this.factory, null, new Object[0]);
            this.id.setInt(objCall, i);
            call(this.icon, objCall, obj);
            call(this.title, objCall, str2);
            this.description.set(objCall, str2);
            return call(this.build, null, objCall, str);
        }

        Object copyOf(List<Object> list) throws Throwable {
            return call(this.copyOf, null, list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Object call(Method method, Object obj, Object... objArr) throws Throwable {
            try {
                return method.invoke(obj, objArr);
            } catch (InvocationTargetException e) {
                if (e.getCause() != null) {
                    throw e.getCause();
                }
                throw e;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static IllegalStateException shape() {
            return new IllegalStateException("The hidden chat route has the wrong shape");
        }

        static Field field(String str, ClassLoader classLoader) throws ReflectiveOperationException {
            int iIndexOf = str.indexOf(";->");
            int iIndexOf2 = str.indexOf(58, iIndexOf);
            if (!str.startsWith("L") || iIndexOf < 0 || iIndexOf2 < 0) {
                throw shape();
            }
            Field declaredField = type(str.substring(0, iIndexOf + 1), classLoader).getDeclaredField(str.substring(iIndexOf + 3, iIndexOf2));
            if (!type(str.substring(iIndexOf2 + 1), classLoader).equals(declaredField.getType())) {
                throw shape();
            }
            declaredField.setAccessible(true);
            return declaredField;
        }

        static Method method(String str, ClassLoader classLoader) throws ReflectiveOperationException {
            int iIndexOf = str.indexOf(";->");
            int iIndexOf2 = str.indexOf(40, iIndexOf);
            int iIndexOf3 = str.indexOf(41, iIndexOf2);
            if (!str.startsWith("L") || iIndexOf < 0 || iIndexOf2 < 0 || iIndexOf3 < 0) {
                throw shape();
            }
            ArrayList arrayList = new ArrayList();
            String strSubstring = str.substring(iIndexOf2 + 1, iIndexOf3);
            int i = 0;
            while (i < strSubstring.length()) {
                int i2 = i;
                while (i2 < strSubstring.length() && strSubstring.charAt(i2) == '[') {
                    i2++;
                }
                if (i2 == strSubstring.length()) {
                    throw shape();
                }
                int iIndexOf4 = strSubstring.charAt(i2) == 'L' ? strSubstring.indexOf(59, i2) + 1 : i2 + 1;
                if (iIndexOf4 <= i) {
                    throw shape();
                }
                arrayList.add(type(strSubstring.substring(i, iIndexOf4), classLoader));
                i = iIndexOf4;
            }
            Method declaredMethod = type(str.substring(0, iIndexOf + 1), classLoader).getDeclaredMethod(str.substring(iIndexOf + 3, iIndexOf2), (Class[]) arrayList.toArray(new Class[0]));
            if (!type(str.substring(iIndexOf3 + 1), classLoader).equals(declaredMethod.getReturnType())) {
                throw shape();
            }
            declaredMethod.setAccessible(true);
            return declaredMethod;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private static Class<?> type(String str, ClassLoader classLoader) throws ClassNotFoundException {
            switch (str.hashCode()) {
                case 66:
                    if (str.equals("B")) {
                        return Byte.TYPE;
                    }
                    break;
                case 67:
                    if (str.equals("C")) {
                        return Character.TYPE;
                    }
                    break;
                case 68:
                    if (str.equals("D")) {
                        return Double.TYPE;
                    }
                    break;
                case 70:
                    if (str.equals("F")) {
                        return Float.TYPE;
                    }
                    break;
                case 73:
                    if (str.equals("I")) {
                        return Integer.TYPE;
                    }
                    break;
                case 74:
                    if (str.equals("J")) {
                        return Long.TYPE;
                    }
                    break;
                case 83:
                    if (str.equals("S")) {
                        return Short.TYPE;
                    }
                    break;
                case 86:
                    if (str.equals("V")) {
                        return Void.TYPE;
                    }
                    break;
                case 90:
                    if (str.equals("Z")) {
                        return Boolean.TYPE;
                    }
                    break;
            }
            if (str.startsWith("[")) {
                return Class.forName(str.replace('/', '.'), false, classLoader);
            }
            if (str.length() >= 3 && str.startsWith("L") && str.endsWith(";")) {
                return Class.forName(str.substring(1, str.length() - 1).replace('/', '.'), false, classLoader);
            }
            throw shape();
        }
    }
}
