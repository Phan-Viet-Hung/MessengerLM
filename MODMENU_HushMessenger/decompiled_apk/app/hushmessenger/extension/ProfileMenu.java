package app.hushmessenger.extension;

import android.content.pm.PackageManager;
import android.view.Menu;
import android.view.MenuItem;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ProfileMenu {
    static final String HIDDEN = "profile_menu_items_hidden";
    static final String KEY = "profile_menu_items";
    private static final int LONGEST_TITLE = 60;
    private static final int REMEMBERED = 60;
    private static final String SEEN = "profile_menu_items_seen";

    private ProfileMenu() {
    }

    public static void showing(Object obj) throws PackageManager.NameNotFoundException {
        if (obj != null) {
            try {
                if (!Settings.wouldUse(KEY)) {
                    return;
                }
                Menu menuMenuOf = menuOf(obj);
                if (menuMenuOf == null) {
                    throw new IllegalStateException("No menu in " + obj.getClass().getName());
                }
                Set<String> setHidden = hidden();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < menuMenuOf.size(); i2++) {
                    MenuItem item = menuMenuOf.getItem(i2);
                    if (item.isVisible()) {
                        String strTitle = title(item);
                        if (strTitle != null) {
                            arrayList.add(strTitle);
                        }
                        if (strTitle == null || !setHidden.contains(strTitle)) {
                            i++;
                        } else {
                            arrayList2.add(item);
                        }
                    }
                }
                remember(arrayList);
                if (!arrayList2.isEmpty() && i != 0) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((MenuItem) it.next()).setVisible(false);
                    }
                    Settings.enabled(KEY);
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't hide profile menu items", th);
            }
        }
    }

    static List<String> seen() {
        return ChatMenuItems.split(Settings.preferences.getString(SEEN, ""));
    }

    static Set<String> hidden() {
        return new LinkedHashSet(ChatMenuItems.split(Settings.preferences.getString(HIDDEN, "")));
    }

    static void setHidden(String str, boolean z) {
        Set<String> setHidden = hidden();
        if (z) {
            setHidden.add(str);
        } else {
            setHidden.remove(str);
        }
        Settings.preferences.edit().putString(HIDDEN, String.join("\n", setHidden)).apply();
    }

    private static String title(MenuItem menuItem) {
        CharSequence title = menuItem.getTitle();
        if (title == null) {
            return null;
        }
        String strTrim = title.toString().replace('\n', ' ').trim();
        if (strTrim.isEmpty() || strTrim.length() > 60) {
            return null;
        }
        return strTrim;
    }

    private static void remember(List<String> list) {
        List<String> listSeen = seen();
        boolean z = false;
        for (String str : list) {
            if (!listSeen.contains(str)) {
                listSeen.add(str);
                z = true;
            }
        }
        if (z) {
            while (listSeen.size() > 60) {
                listSeen.remove(0);
            }
            Settings.preferences.edit().putString(SEEN, String.join("\n", listSeen)).apply();
        }
    }

    private static Menu menuOf(Object obj) throws IllegalAccessException {
        Menu menu = null;
        for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) && Menu.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    Menu menu2 = (Menu) field.get(obj);
                    if (menu2 != null && menu2 != menu) {
                        if (menu != null) {
                            return null;
                        }
                        menu = menu2;
                    }
                }
            }
        }
        return menu;
    }
}
