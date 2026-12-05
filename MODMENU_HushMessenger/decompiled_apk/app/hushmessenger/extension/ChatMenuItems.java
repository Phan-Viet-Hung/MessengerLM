package app.hushmessenger.extension;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ChatMenuItems {
    static final String HIDDEN = "chat_menu_items_hidden";
    static final String KEY = "chat_menu_items";
    private static final String LABEL = "chat_menu_items_label_";
    private static final String OWN = "hush_";
    private static final String PROBE_DESCRIPTION = "hush_probe_description";
    private static final String PROBE_NAME = "hush_probe_name";
    private static final String PROBE_TITLE = "hush_probe_title";
    private static final int REMEMBERED = 60;
    private static final String SEEN = "chat_menu_items_seen";
    private static final Map<String, String> savedLabels = new ConcurrentHashMap();
    private static volatile Rows shape;

    private ChatMenuItems() {
    }

    static void resetForTests() {
        shape = null;
        savedLabels.clear();
    }

    public static void rows(ArrayList<Object> arrayList, String str) throws PackageManager.NameNotFoundException {
        if (arrayList == null || str == null) {
            return;
        }
        try {
            if (!Settings.wouldUse(KEY)) {
                return;
            }
            Rows rowsShape = shape(str);
            ArrayList<String> arrayList2 = new ArrayList(arrayList.size());
            Iterator<Object> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(rowsShape.name(it.next()));
            }
            remember(arrayList, arrayList2, rowsShape);
            Set<String> setHidden = hidden();
            if (setHidden.isEmpty()) {
                return;
            }
            int i = 0;
            int i2 = 0;
            for (String str2 : arrayList2) {
                if (str2 != null && !str2.startsWith(OWN)) {
                    if (setHidden.contains(str2)) {
                        i++;
                    } else {
                        i2++;
                    }
                }
            }
            if (i == 0 || i2 == 0) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str3 = (String) arrayList2.get(size);
                if (str3 != null && !str3.startsWith(OWN) && setHidden.contains(str3)) {
                    arrayList.remove(size);
                }
            }
            Settings.enabled(KEY);
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't hide chat menu items", th);
        }
    }

    static List<String> seen() {
        return split(Settings.preferences.getString(SEEN, ""));
    }

    static Set<String> hidden() {
        return new LinkedHashSet(split(Settings.preferences.getString(HIDDEN, "")));
    }

    static void setHidden(String str, boolean z) {
        Set<String> setHidden = hidden();
        if (z) {
            if (!setHidden.add(str)) {
                return;
            }
        } else if (!setHidden.remove(str)) {
            return;
        }
        Settings.preferences.edit().putString(HIDDEN, String.join("\n", setHidden)).apply();
    }

    static String label(String str) {
        String string = Settings.preferences.getString(LABEL + str, "");
        if (!string.isEmpty()) {
            return string;
        }
        String strTrim = str.replace('_', ' ').trim();
        if (strTrim.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(strTrim.charAt(0)) + strTrim.substring(1);
    }

    private static void remember(List<Object> list, List<String> list2, Rows rows) throws IllegalAccessException {
        SharedPreferences sharedPreferences = Settings.preferences;
        List<String> listSeen = seen();
        SharedPreferences.Editor editorEdit = null;
        boolean z = false;
        for (int i = 0; i < list.size(); i++) {
            String str = list2.get(i);
            if (str != null && !str.isEmpty() && !str.startsWith(OWN) && str.indexOf(10) < 0) {
                if (!listSeen.contains(str)) {
                    listSeen.add(str);
                    z = true;
                }
                String strTitle = rows.title(list.get(i));
                if (strTitle != null && !strTitle.equals(savedLabels.get(str))) {
                    savedLabels.put(str, strTitle);
                    if (!strTitle.equals(sharedPreferences.getString(LABEL + str, ""))) {
                        if (editorEdit == null) {
                            editorEdit = sharedPreferences.edit();
                        }
                        editorEdit.putString(LABEL + str, strTitle);
                    }
                }
            }
        }
        if (z) {
            while (listSeen.size() > REMEMBERED) {
                listSeen.remove(0);
            }
            if (editorEdit == null) {
                editorEdit = sharedPreferences.edit();
            }
            editorEdit.putString(SEEN, String.join("\n", listSeen));
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
    }

    private static Rows shape(String str) throws Throwable {
        Rows rows = shape;
        if (rows != null && rows.route.equals(str)) {
            return rows;
        }
        Rows rowsOf = Rows.of(str, ChatMenuItems.class.getClassLoader());
        shape = rowsOf;
        return rowsOf;
    }

    static List<String> split(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        for (String str2 : str.split("\n")) {
            if (!str2.isEmpty() && !arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    static final class Rows {
        final Field name;
        final String route;
        final Field title;
        final Class<?> type;

        private Rows(String str, Class<?> cls, Field field, Field field2) {
            this.route = str;
            this.type = cls;
            this.name = field;
            this.title = field2;
        }

        static Rows of(String str, ClassLoader classLoader) throws Throwable {
            String[] strArrSplit = str.split("\\|", -1);
            if (strArrSplit.length != 4) {
                throw new IllegalStateException("The chat menu route has the wrong shape");
            }
            Method method = ChatHiding.Route.method(strArrSplit[0], classLoader);
            Method method2 = ChatHiding.Route.method(strArrSplit[1], classLoader);
            ChatHiding.Route.Setter setterOf = ChatHiding.Route.Setter.of(strArrSplit[2], classLoader);
            Method method3 = ChatHiding.Route.method(strArrSplit[3], classLoader);
            Field field = null;
            Object objCall = call(method, null, new Object[0]);
            call(method2, objCall, ChatMenuItems.PROBE_TITLE);
            setterOf.set(objCall, ChatMenuItems.PROBE_DESCRIPTION);
            Object objCall2 = call(method3, null, objCall, ChatMenuItems.PROBE_NAME);
            if (objCall2 == null) {
                throw new IllegalStateException("The chat menu built no row");
            }
            Field field2 = null;
            for (Field field3 : objCall2.getClass().getDeclaredFields()) {
                if (!Modifier.isStatic(field3.getModifiers())) {
                    field3.setAccessible(true);
                    Object obj = field3.get(objCall2);
                    if (field3.getType() == String.class && ChatMenuItems.PROBE_NAME.equals(obj)) {
                        if (field != null) {
                            throw new IllegalStateException("The chat menu row has two names");
                        }
                        field = field3;
                    }
                    if (field3.getType() == CharSequence.class && obj != null && ChatMenuItems.PROBE_TITLE.equals(obj.toString())) {
                        if (field2 != null) {
                            throw new IllegalStateException("The chat menu row has two titles");
                        }
                        field2 = field3;
                    }
                }
            }
            if (field == null || field2 == null) {
                throw new IllegalStateException("The chat menu row keeps no name or title");
            }
            return new Rows(str, objCall2.getClass(), field, field2);
        }

        String name(Object obj) throws IllegalAccessException {
            if (!this.type.isInstance(obj)) {
                return null;
            }
            Object obj2 = this.name.get(obj);
            if (obj2 instanceof String) {
                return (String) obj2;
            }
            return null;
        }

        String title(Object obj) throws IllegalAccessException {
            Object obj2;
            if (!this.type.isInstance(obj) || (obj2 = this.title.get(obj)) == null) {
                return null;
            }
            String strTrim = obj2.toString().replace('\n', ' ').replace('\r', ' ').trim();
            if (strTrim.isEmpty() || strTrim.length() > ChatMenuItems.REMEMBERED) {
                return null;
            }
            return strTrim;
        }

        private static Object call(Method method, Object obj, Object... objArr) throws Throwable {
            try {
                return method.invoke(obj, objArr);
            } catch (InvocationTargetException e) {
                if (e.getCause() != null) {
                    throw e.getCause();
                }
                throw e;
            }
        }
    }
}
