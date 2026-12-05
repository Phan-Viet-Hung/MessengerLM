package app.hushmessenger.extension;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MenuRows {
    static final String HIDDEN = "menu_rows_hidden";
    private static final String LABEL = "menu_rows_label_";
    static final String LOG_OUT = "menu_log_out";
    private static final int REMEMBERED = 40;
    private static final String SEEN = "menu_rows_seen";
    private static final int VALUE = 48;

    private MenuRows() {
    }

    static String name(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            Object objFolderKey = folderKey(obj);
            if (objFolderKey == null) {
                return null;
            }
            String name = objFolderKey.getClass().getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf >= 0) {
                name = name.substring(iLastIndexOf + 1);
            }
            if (!name.isEmpty() && !name.endsWith("SettingsFolderKey")) {
                StringBuilder sb = new StringBuilder(name);
                for (Field field : objFolderKey.getClass().getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        String strOwn = own(field.get(objFolderKey));
                        if (strOwn != null) {
                            sb.append('#').append(strOwn);
                        }
                    }
                }
                return sb.toString();
            }
            return null;
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
            return null;
        }
    }

    private static String own(Object obj) {
        if (!(obj instanceof String) && !(obj instanceof Number) && !(obj instanceof Boolean) && !(obj instanceof Character) && !(obj instanceof Enum)) {
            return null;
        }
        String strTrim = (obj instanceof Enum ? ((Enum) obj).name() : String.valueOf(obj)).replace('\n', ' ').replace('\r', ' ').replace('#', ' ').trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        return strTrim.length() > VALUE ? strTrim.substring(0, VALUE) : strTrim;
    }

    private static Object folderKey(Object obj) throws IllegalAccessException {
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) && field.getType().getName().endsWith("DrawerFolderKey")) {
                field.setAccessible(true);
                return field.get(obj);
            }
        }
        return null;
    }

    static String title(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            String str = null;
            int i = 0;
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) && field.getType() == String.class) {
                    field.setAccessible(true);
                    i++;
                    Object obj2 = field.get(obj);
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    }
                }
            }
            if (i == 1 && str != null) {
                String strTrim = str.replace('\n', ' ').replace('\r', ' ').trim();
                if (!strTrim.isEmpty() && strTrim.length() <= 60) {
                    return strTrim;
                }
                return null;
            }
            return null;
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
            return null;
        }
    }

    static void remember(List<?> list) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null || list == null || !Settings.running()) {
            return;
        }
        List<String> listSeen = seen();
        SharedPreferences.Editor editorEdit = null;
        boolean z = false;
        for (Object obj : list) {
            String strName = name(obj);
            String strTitle = title(obj);
            if (strName != null && strTitle != null) {
                if (!listSeen.contains(strName)) {
                    listSeen.add(strName);
                    z = true;
                }
                if (!strTitle.equals(sharedPreferences.getString(LABEL + strName, ""))) {
                    if (editorEdit == null) {
                        editorEdit = sharedPreferences.edit();
                    }
                    editorEdit.putString(LABEL + strName, strTitle);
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

    static int hide(List<?> list) {
        if (list == null || list.isEmpty() || !Settings.running()) {
            return 0;
        }
        Set<String> setHidden = hidden();
        if (setHidden.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<?> it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            String strName = name(it.next());
            arrayList.add(strName);
            if (strName != null) {
                if (setHidden.contains(strName)) {
                    i++;
                } else {
                    i2++;
                }
            }
        }
        if (i == 0 || i2 == 0) {
            return 0;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            String str = (String) arrayList.get(size);
            if (str != null && setHidden.contains(str)) {
                list.remove(size);
            }
        }
        return i;
    }

    static List<String> seen() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return ChatMenuItems.split(sharedPreferences != null ? sharedPreferences.getString(SEEN, "") : "");
    }

    static Set<String> hidden() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return new LinkedHashSet(ChatMenuItems.split(sharedPreferences != null ? sharedPreferences.getString(HIDDEN, "") : ""));
    }

    static void setHidden(String str, boolean z) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null) {
            return;
        }
        Set<String> setHidden = hidden();
        if (z) {
            if (!setHidden.add(str)) {
                return;
            }
        } else if (!setHidden.remove(str)) {
            return;
        }
        sharedPreferences.edit().putString(HIDDEN, String.join("\n", setHidden)).apply();
    }

    static String label(String str) {
        SharedPreferences sharedPreferences = Settings.preferences;
        String string = sharedPreferences == null ? "" : sharedPreferences.getString(LABEL + str, "");
        if (!string.isEmpty()) {
            return string;
        }
        int iIndexOf = str.indexOf(35);
        String strTrim = (iIndexOf < 0 ? str : str.substring(0, iIndexOf)).replace("DrawerFolderKey", "").replace("FolderKey", "").replace("$", " ").replaceAll("(?<=[a-z])(?=[A-Z])", " ").replaceAll("\\s+", " ").trim();
        return strTrim.isEmpty() ? str : strTrim;
    }

    static boolean logOutInMenu() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && Settings.running() && sharedPreferences.getBoolean(LOG_OUT, false) && LogOut.available();
    }

    static String logOutLabel(Context context) {
        return new SettingsText(context).get("log_out", new Object[0]);
    }
}
