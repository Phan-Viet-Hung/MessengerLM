package app.hushmessenger.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class MessageActions {
    static final String HIDDEN = "message_actions_hidden_";
    static final String KEY = "message_actions";
    private static final String LABEL = "message_actions_label_";
    static final String MORE = "MORE";
    static final String ORDER = "message_actions_order_";
    private static final int REMEMBERED = 40;
    private static final String SEEN = "message_actions_seen_";
    private static volatile Menu last;
    static final String SENT = "sent";
    static final String GOT = "got";
    static final List<String> SIDES = HostScreens$$ExternalSyntheticBackport0.m(new Object[]{SENT, GOT});
    private static final Map<Class<?>, Field[]> fields = new ConcurrentHashMap();
    private static final Map<String, String> savedLabels = new ConcurrentHashMap();

    private static final class Menu {
        final List<WeakReference<Object>> items;
        final String side;

        Menu(List<?> list, String str) {
            int iMin = Math.min(list.size(), MessageActions.REMEMBERED);
            this.items = new ArrayList(iMin);
            for (int i = 0; i < iMin; i++) {
                this.items.add(new WeakReference<>(list.get(i)));
            }
            this.side = str;
        }

        boolean holds(Object obj) {
            for (WeakReference<Object> weakReference : this.items) {
                if (obj != null && weakReference.get() == obj) {
                    return true;
                }
            }
            return false;
        }
    }

    private MessageActions() {
    }

    static void resetForTests() {
        last = null;
        fields.clear();
        savedLabels.clear();
    }

    public static List<?> arrange(List<?> list, int i) throws PackageManager.NameNotFoundException {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    if (i < 0) {
                        last = null;
                        return list;
                    }
                    String str = i != 0 ? SENT : GOT;
                    last = new Menu(list, str);
                    if (!Settings.enabled(KEY)) {
                        return list;
                    }
                    List<String> listNames = names(list);
                    remember(str, list, listNames);
                    if (!customized(str)) {
                        return list;
                    }
                    List<?> listOrder = order(list, listNames, order(str), hidden(str));
                    return same(listOrder, list) ? list : listOrder;
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't arrange the message's actions", th);
                return list;
            }
        }
        return list;
    }

    public static List<?> more(List<?> list, List<?> list2) throws PackageManager.NameNotFoundException {
        String strSideOf;
        if (list2 != null) {
            try {
                if (!list2.isEmpty() && Settings.enabled(KEY) && (strSideOf = sideOf(list2)) != null && customized(strSideOf)) {
                    List<?> listOrder = order(list2, names(list2), order(strSideOf), hidden(strSideOf));
                    return (list == null || !same(listOrder, list)) ? listOrder : list;
                }
                return list;
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't keep the More sheet's order", th);
                return list;
            }
        }
        return list;
    }

    static String sideOf(List<?> list) {
        Menu menu = last;
        if (menu == null) {
            return null;
        }
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            if (menu.holds(it.next())) {
                return menu.side;
            }
        }
        return null;
    }

    private static List<String> names(List<?> list) throws IllegalAccessException {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(name(it.next()));
        }
        return arrayList;
    }

    static List<Object> order(List<?> list, final List<String> list2, final List<String> list3, Set<String> set) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            String str = list2.get(i);
            if (str == null || MORE.equals(str) || !set.contains(str)) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        arrayList.sort(new Comparator() { // from class: app.hushmessenger.extension.MessageActions$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                List list4 = list2;
                List list5 = list3;
                return Integer.compare(MessageActions.rank((String) list4.get(((Integer) obj).intValue()), list5), MessageActions.rank((String) list4.get(((Integer) obj2).intValue()), list5));
            }
        });
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(list.get(((Integer) it.next()).intValue()));
        }
        return arrayList2;
    }

    private static int rank(String str, List<String> list) {
        int iIndexOf = (str == null || MORE.equals(str)) ? -1 : list.indexOf(str);
        return iIndexOf < 0 ? list.size() : iIndexOf;
    }

    static boolean same(List<?> list, List<?> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != list2.get(i)) {
                return false;
            }
        }
        return true;
    }

    static boolean customized(String str) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences != null) {
            return (sharedPreferences.getString(new StringBuilder().append(ORDER).append(str).toString(), "").isEmpty() && sharedPreferences.getString(new StringBuilder().append(HIDDEN).append(str).toString(), "").isEmpty()) ? false : true;
        }
        return false;
    }

    static List<String> order(String str) {
        return split(Settings.preferences.getString(ORDER + str, ""));
    }

    static Set<String> hidden(String str) {
        return new LinkedHashSet(split(Settings.preferences.getString(HIDDEN + str, "")));
    }

    static List<String> seen(String str) {
        return split(Settings.preferences.getString(SEEN + str, ""));
    }

    static List<String> shown(String str) {
        ArrayList arrayList = new ArrayList(order(str));
        for (String str2 : seen(str)) {
            if (!arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    static boolean move(String str, String str2, int i) {
        List<String> listShown = shown(str);
        int iIndexOf = listShown.indexOf(str2);
        int i2 = i + iIndexOf;
        if (iIndexOf < 0 || i2 < 0 || i2 >= listShown.size()) {
            return false;
        }
        Collections.swap(listShown, iIndexOf, i2);
        Settings.preferences.edit().putString(ORDER + str, String.join(",", listShown)).apply();
        return true;
    }

    static void setHidden(String str, String str2, boolean z) {
        Set<String> setHidden = hidden(str);
        if (z) {
            if (!setHidden.add(str2)) {
                return;
            }
        } else if (!setHidden.remove(str2)) {
            return;
        }
        Settings.preferences.edit().putString(HIDDEN + str, String.join(",", setHidden)).apply();
    }

    static String[] saved(String str) {
        SharedPreferences sharedPreferences = Settings.preferences;
        return new String[]{sharedPreferences.getString(ORDER + str, ""), sharedPreferences.getString(HIDDEN + str, "")};
    }

    static void restore(String str, String[] strArr) {
        Settings.preferences.edit().putString(ORDER + str, strArr[0]).putString(HIDDEN + str, strArr[1]).apply();
    }

    static void reset(String str) {
        Settings.preferences.edit().remove(ORDER + str).remove(HIDDEN + str).apply();
    }

    static String label(String str) {
        String string = Settings.preferences.getString(LABEL + str, "");
        if (!string.isEmpty()) {
            return string;
        }
        String lowerCase = str.replace('_', ' ').toLowerCase(Locale.ROOT);
        if (lowerCase.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(lowerCase.charAt(0)) + lowerCase.substring(1);
    }

    private static void remember(String str, List<?> list, List<String> list2) {
        SharedPreferences sharedPreferences = Settings.preferences;
        List<String> listSeen = seen(str);
        SharedPreferences.Editor editorEdit = null;
        boolean z = false;
        for (int i = 0; i < list.size(); i++) {
            String str2 = list2.get(i);
            if (str2 != null && !MORE.equals(str2)) {
                if (!listSeen.contains(str2)) {
                    listSeen.add(str2);
                    z = true;
                }
                String strTitle = title(list.get(i));
                if (strTitle != null && !strTitle.equals(savedLabels.get(str2))) {
                    savedLabels.put(str2, strTitle);
                    if (!strTitle.equals(sharedPreferences.getString(LABEL + str2, ""))) {
                        if (editorEdit == null) {
                            editorEdit = sharedPreferences.edit();
                        }
                        editorEdit.putString(LABEL + str2, strTitle);
                    }
                }
            }
        }
        if (z) {
            if (editorEdit == null) {
                editorEdit = sharedPreferences.edit();
            }
            editorEdit.putString(SEEN + str, String.join(",", listSeen));
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
    }

    static String name(Object obj) throws IllegalAccessException {
        if (obj == null) {
            return null;
        }
        Field[] fieldArrFieldsOf = fieldsOf(obj.getClass());
        if (fieldArrFieldsOf.length == 0) {
            return null;
        }
        Object obj2 = fieldArrFieldsOf[0].get(obj);
        if (obj2 instanceof Enum) {
            return ((Enum) obj2).name();
        }
        return null;
    }

    private static String title(Object obj) {
        Context context = Settings.appContext;
        if (obj == null || context == null) {
            return null;
        }
        Field[] fieldArrFieldsOf = fieldsOf(obj.getClass());
        if (fieldArrFieldsOf.length == 0) {
            return null;
        }
        try {
            Resources resources = context.getResources();
            if (fieldArrFieldsOf[1] == null) {
                fieldArrFieldsOf[1] = titleField(obj, resources);
                if (fieldArrFieldsOf[1] == null) {
                    return null;
                }
            }
            String strReplace = String.valueOf(resources.getText(fieldArrFieldsOf[1].getInt(obj))).trim().replace('\n', ' ');
            if (strReplace.isEmpty() || strReplace.length() > 60) {
                return null;
            }
            return strReplace;
        } catch (IllegalAccessException | RuntimeException e) {
            return null;
        }
    }

    private static Field titleField(Object obj, Resources resources) throws IllegalAccessException {
        Field field = null;
        for (Field field2 : obj.getClass().getDeclaredFields()) {
            if (!Modifier.isStatic(field2.getModifiers()) && field2.getType() == Integer.TYPE) {
                field2.setAccessible(true);
                int i = field2.getInt(obj);
                if ((i >>> 24) == 0) {
                    continue;
                } else {
                    try {
                        if (!"string".equals(resources.getResourceTypeName(i))) {
                            continue;
                        } else {
                            if (field != null) {
                                return null;
                            }
                            field = field2;
                        }
                    } catch (Resources.NotFoundException e) {
                    }
                }
            }
        }
        return field;
    }

    private static Field[] fieldsOf(Class<?> cls) {
        Field[] fieldArr = fields.get(cls);
        if (fieldArr != null) {
            return fieldArr;
        }
        Field field = null;
        int i = 0;
        for (Field field2 : cls.getDeclaredFields()) {
            if (!Modifier.isStatic(field2.getModifiers()) && field2.getType().isEnum() && hasConstants(field2.getType(), "REPLY", MORE)) {
                i++;
                field = field2;
            }
        }
        Field[] fieldArr2 = new Field[0];
        if (i == 1) {
            field.setAccessible(true);
            fieldArr2 = new Field[2];
            fieldArr2[0] = field;
        }
        Field[] fieldArrPutIfAbsent = fields.putIfAbsent(cls, fieldArr2);
        return fieldArrPutIfAbsent != null ? fieldArrPutIfAbsent : fieldArr2;
    }

    private static boolean hasConstants(Class<?> cls, String... strArr) {
        Object[] enumConstants = cls.getEnumConstants();
        if (enumConstants == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumConstants) {
            arrayList.add(((Enum) obj).name());
        }
        return arrayList.containsAll(Arrays.asList(strArr));
    }

    static List<String> split(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        for (String str2 : str.split(",")) {
            if (!str2.isEmpty() && !arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }
}
