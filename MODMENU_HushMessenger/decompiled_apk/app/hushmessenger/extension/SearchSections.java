package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class SearchSections {
    static final String AI_CHATS = "ai_chat_block";
    private static final String META_AI = "meta_ai";
    private static final String META_AI_THREAD = "META_AI_";
    static final String REELS = "search_reels";
    static final String SUGGESTED = "search_suggested";
    private static final String USER_CHECK_SHAPE = "()Z";
    private static volatile Method aiUser;
    private static volatile boolean aiUserLooked;
    static final Set<String> SUGGESTED_SECTIONS = SearchSections$$ExternalSyntheticBackport0.m(new Object[]{"NULL_STATE_SUGGESTIONS"});
    static final Set<String> REELS_SECTIONS = SearchSections$$ExternalSyntheticBackport0.m(new Object[]{"NULL_STATE_RECENTLY_VIEWED_REELS"});
    static final Set<String> AI_SECTIONS = SearchSections$$ExternalSyntheticBackport0.m(new Object[]{"NULL_STATE_AI_BOTS", "NULL_STATE_SEE_ALL_AI_BOTS", "NULL_STATE_AI_AGENT_PROMPTS"});
    static final Set<String> AI_ROWS = SearchSections$$ExternalSyntheticBackport0.m(new Object[]{"CONNECTED_AI_BOT", "UNCONNECTED_AI_BOT", "USER_GENERATED_CHARACTER_BOT", "AI_AGENT_PROMPT", "META_AI_VOICE", "META_AI_SNIPPET", "META_AI_SNIPPET_PROMPT"});
    static final Set<String> AI_THREADS = SearchSections$$ExternalSyntheticBackport0.m(new Object[]{"AI_BOT", "BIZ_AI_AGENT", "AI_PROFILE", "AI_AGENT"});
    private static final String USER = "com.facebook.user.model.User";
    private static final String USER_CHECK_OWNER = "L" + USER.replace('.', '/') + ";->";
    private static final String THREAD_KEY = "com.facebook.messaging.model.threadkey.ThreadKey";
    private static final String THREAD_SUMMARY = "com.facebook.messaging.model.threads.ThreadSummary";
    private static final Set<String> HELD = SearchSections$$ExternalSyntheticBackport0.m(new Object[]{THREAD_KEY, THREAD_SUMMARY, USER});
    private static final Map<Class<?>, List<Field>> FIELDS = new ConcurrentHashMap();

    private SearchSections() {
    }

    public static List<?> sections(List<?> list) throws PackageManager.NameNotFoundException {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    boolean zWouldUse = Settings.wouldUse(META_AI);
                    boolean zWouldUse2 = Settings.wouldUse(SUGGESTED);
                    boolean zWouldUse3 = Settings.wouldUse(REELS);
                    if (!zWouldUse && !zWouldUse2 && !zWouldUse3) {
                        return list;
                    }
                    ArrayList arrayList = null;
                    for (int i = 0; i < list.size(); i++) {
                        Object obj = list.get(i);
                        String strHiddenBy = hiddenBy(enumNames(obj), zWouldUse, zWouldUse2, zWouldUse3);
                        if (strHiddenBy != null) {
                            Settings.enabled(strHiddenBy);
                            if (arrayList == null) {
                                arrayList = new ArrayList(list.subList(0, i));
                            }
                        } else if (arrayList != null) {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList == null ? list : arrayList;
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(META_AI, "Can't look over search's sections", th);
                return list;
            }
        }
        return list;
    }

    private static String hiddenBy(List<String> list, boolean z, boolean z2, boolean z3) {
        for (String str : list) {
            if (z && AI_SECTIONS.contains(str)) {
                return META_AI;
            }
            if (z2 && SUGGESTED_SECTIONS.contains(str)) {
                return SUGGESTED;
            }
            if (z3 && REELS_SECTIONS.contains(str)) {
                return REELS;
            }
        }
        return null;
    }

    public static List<?> items(Object obj, List<?> list) throws PackageManager.NameNotFoundException {
        if (list != null) {
            try {
                if (!list.isEmpty() && Settings.wouldUse(META_AI)) {
                    if ((obj instanceof Enum) && AI_SECTIONS.contains(((Enum) obj).name())) {
                        Settings.enabled(META_AI);
                        return Collections.emptyList();
                    }
                    ArrayList arrayList = null;
                    for (int i = 0; i < list.size(); i++) {
                        Object obj2 = list.get(i);
                        if (aiRow(obj2)) {
                            Settings.enabled(META_AI);
                            if (arrayList == null) {
                                arrayList = new ArrayList(list.subList(0, i));
                            }
                        } else if (arrayList != null) {
                            arrayList.add(obj2);
                        }
                    }
                    return arrayList == null ? list : arrayList;
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(META_AI, "Can't look over search's rows", th);
                return list;
            }
        }
        return list;
    }

    static boolean aiRow(Object obj) throws ReflectiveOperationException {
        for (String str : enumNames(obj)) {
            if (AI_ROWS.contains(str) || aiThread(str)) {
                return true;
            }
        }
        Object objThreadKey = threadKey(obj);
        if (objThreadKey != null && aiThreadKey(objThreadKey)) {
            return true;
        }
        Object objHeld = held(obj, THREAD_SUMMARY);
        if (objHeld != null && aiChat(objHeld)) {
            return true;
        }
        Object objHeld2 = held(obj, USER);
        Method methodAiUser = objHeld2 == null ? null : aiUser();
        return methodAiUser != null && Boolean.TRUE.equals(methodAiUser.invoke(objHeld2, new Object[0]));
    }

    public static boolean blocksChat(Object obj) throws PackageManager.NameNotFoundException {
        Object objThreadKey;
        if (obj != null) {
            try {
                if (Settings.wouldUse(AI_CHATS) && (objThreadKey = threadKey(obj)) != null && aiThreadKey(objThreadKey)) {
                    Settings.enabled(AI_CHATS);
                    say("ai_chat_blocked");
                    return true;
                }
                return false;
            } catch (Throwable th) {
                Settings.hookFailedPrivately(AI_CHATS, "Can't check the chat being opened", th);
                return false;
            }
        }
        return false;
    }

    private static boolean aiChat(Object obj) throws IllegalAccessException {
        Object obj2;
        boolean z = false;
        for (Field field : fields(obj.getClass())) {
            if (THREAD_KEY.equals(field.getType().getName()) && (obj2 = field.get(obj)) != null) {
                if (!aiThreadKey(obj2)) {
                    return false;
                }
                z = true;
            }
        }
        return z;
    }

    private static boolean aiThreadKey(Object obj) throws IllegalAccessException {
        Iterator<String> it = enumNames(obj).iterator();
        while (it.hasNext()) {
            if (aiThread(it.next())) {
                return true;
            }
        }
        return false;
    }

    static boolean aiThread(String str) {
        return AI_THREADS.contains(str) || str.startsWith(META_AI_THREAD) || str.startsWith("OPTIMISTIC_META_AI_");
    }

    static List<String> enumNames(Object obj) throws IllegalAccessException {
        if (obj == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(2);
        Iterator<Field> it = fields(obj.getClass()).iterator();
        while (it.hasNext()) {
            Object obj2 = it.next().get(obj);
            if (obj2 instanceof Enum) {
                arrayList.add(((Enum) obj2).name());
            }
        }
        return arrayList;
    }

    private static Object threadKey(Object obj) throws IllegalAccessException {
        return held(obj, THREAD_KEY);
    }

    private static Object held(Object obj, String str) throws IllegalAccessException {
        Object obj2;
        for (Field field : fields(obj.getClass())) {
            if (str.equals(field.getType().getName()) && (obj2 = field.get(obj)) != null) {
                return obj2;
            }
        }
        return null;
    }

    static Method aiUserCheck(String str, ClassLoader classLoader) {
        if (str == null || !str.startsWith(USER_CHECK_OWNER) || !str.endsWith(USER_CHECK_SHAPE)) {
            return null;
        }
        try {
            Method declaredMethod = Class.forName(USER, false, classLoader).getDeclaredMethod(str.substring(USER_CHECK_OWNER.length(), str.length() - USER_CHECK_SHAPE.length()), new Class[0]);
            if (!Modifier.isStatic(declaredMethod.getModifiers()) && declaredMethod.getReturnType() == Boolean.TYPE) {
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
            return null;
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
            Log.w("MessengerLM", "Messenger's AI bot check doesn't resolve", e);
            return null;
        }
    }

    private static Method aiUser() {
        if (!aiUserLooked) {
            useAiUserRoute(HostScreens.aiUserRoute());
        }
        return aiUser;
    }

    static void useAiUserRoute(String str) {
        aiUser = aiUserCheck(str, SearchSections.class.getClassLoader());
        aiUserLooked = true;
    }

    private static List<Field> fields(Class<?> cls) {
        List<Field> list = FIELDS.get(cls);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    Class<?> type = field.getType();
                    if (type.isEnum() || HELD.contains(type.getName()) || type == Object.class || type == Enum.class) {
                        try {
                            field.setAccessible(true);
                            arrayList.add(field);
                        } catch (RuntimeException e) {
                        }
                    }
                }
            }
        }
        List<Field> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        FIELDS.put(cls, listUnmodifiableList);
        return listUnmodifiableList;
    }

    static void resetForTests() {
        FIELDS.clear();
        aiUser = null;
        aiUserLooked = false;
    }

    private static void say(final String str) {
        final Context context = Settings.appContext;
        if (context == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.SearchSections$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                Toast.makeText(context2, new SettingsText(context2).get(str, new Object[0]), 0).show();
            }
        });
    }
}
