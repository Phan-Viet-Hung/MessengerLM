package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class Settings {
    static final String APPEAR_OFFLINE = "appear_offline";
    static final int AVATAR_CIRCLE = 0;
    static final float AVATAR_CORNER_DP = 8.0f;
    static final String AVATAR_ROUNDED = "avatar_shape_rounded";
    static final int AVATAR_ROUNDED_SQUARE = 2;
    static final String AVATAR_SHAPE = "avatar_shape";
    private static final Object AVATAR_SHAPE_LOCK;
    static final int AVATAR_SQUARE = 1;
    private static final String AVATAR_TAB_EVENT = "com.facebook.xapp.messaging.composer.avatar.composertab.event.ActivateAvatarSticker";
    static final String BLOCKED_LIST_PICTURES = "blocked_list_pictures";
    static final String BUBBLE_CHAT_HEADS = "bubble_chat_heads";
    static final String CHAT_CAMERA_MARK = "app.hushmessenger.chat_camera";
    static final String CHAT_CAPTURE_MARK = "app.hushmessenger.chat_capture";
    static final String CHAT_GALLERY_MARK = "app.hushmessenger.chat_gallery";
    private static final Object CUSTOM_FONT;
    static final String DWELL_TRACKING = "dwell_tracking";
    private static final Object EMOJI_DRAWER;
    static final String EMOJI_FONT_PATH = "messenger_emoji_font";
    static final String EMOJI_PROBE = "😀";
    static final String FLOATING_TAB_BAR = "floating_tab_bar";
    private static final Object HIDDEN_BADGES;
    static final String HIDDEN_CHATS = "hidden_chats";
    static final String HIDDEN_WIFI_BSSID = "02:00:00:00:00:00";
    static final String HIDDEN_WIFI_NAME = "<unknown ssid>";
    static final String HIDE_DELIVERED = "hide_delivered";
    static final String HIDE_ICON_SHORTCUTS = "hide_icon_shortcuts";
    static final String HIDE_LOGO_PRESS = "hide_logo_press";
    static final String HIDE_TAB_LABELS = "hide_tab_labels";
    private static final String HOOK_ERROR = "hook_error_";
    static final String HOOK_ERRORS_BUILD = "failed_hooks_build";
    private static final ThreadLocal<String> INCOMING_ID;
    private static final ThreadLocal<MessageLogAttachment.Found> INCOMING_MEDIA;
    static final String INSTANTS_TAB = "CREATION";
    static final Map<String, String> KEEP_BADGES;
    static final String KEEP_FACEBOOK_PROFILE = "facebook_keep_profile";
    private static final String KEPT_UNSENT_KEY = "kept_unsent_ids";
    static final int KEPT_UNSENT_LIMIT = 4096;
    private static final Object KEPT_UNSENT_LOCK;
    private static final String KEPT_UNSENT_ORDER_KEY = "kept_unsent_order";
    static final String LANDSCAPE = "landscape";
    private static final Object LANDSCAPE_LOCK;
    private static final String LIKE;
    static final String LOCAL_READ_CHATS = "local_read_chats";
    static final int LOCAL_READ_CHATS_MAX = 512;
    static final String LOCAL_READ_KEY = "read_chats_locally";
    private static final Object LOCAL_READ_LOCK;
    static final long LOCAL_READ_TTL = 2592000000L;
    static final String LOGO_LONG_PRESS = "logo_long_press";
    static final String LOGO_USED = "logo_used_build";
    private static final AtomicBoolean MENU_LISTENER_LOGGED;
    static final String MQTT_TELEMETRY = "mqtt_telemetry";
    static final Set<String> MQTT_TELEMETRY_TOPICS;
    static final String NOTO_EMOJI_FONT = "/system/fonts/NotoColorEmoji.ttf";
    static final long ORIGINAL_VIDEO_MAX_BYTES = 26214400;
    static final String PASSKEY_LOGIN = "passkey_login";
    static final String PINNED_CHATS = "pinned_chats";
    static final int PINNED_CHAT_LIMIT = 20;
    static final long REPLY_READ_MS = 5000;
    static final String RESTRICTED_NOTIFY = "restricted_notify";
    static final Map<String, String> ROW_TEXT;
    static final int ROW_TEXT_LIMIT = 1024;
    static final String SEARCH_BAR = "inbox_search_bar";
    private static final Object SEARCH_BAR_LOCK;
    static final String SEEN_STORIES = "anonymous_seen_stories";
    private static final Object SEEN_STORIES_LOCK;
    static final long SEEN_STORY_TTL = 172800000;
    static final String SETTINGS_TAB = "ME_SETTING";
    static final String SHARED_STAMP = "";
    static final String SHARE_STORY = "share_story";
    static final String SHORTCUT_USED = "shortcut_used";
    static final Map<String, String> STAMP_OWNER;
    static final int STORY_RING_CARDS = 512;
    private static final int STORY_RING_COPIES = 8;
    static final String STORY_RING_HELPER = "hushmessengerStoryRing";
    static final String STORY_SHARE_ACTIVITY = "com.facebook.messenger.intents.MediaEditShareIntentHandler";
    static final Map<String, String> SUB_SWITCHES;
    static final String TAB_BADGES = "tab_badges";
    private static final Object TAB_BAR_LOCK;
    static final String TAB_BAR_SCROLL_AWAY = "tab_bar_scroll_away";
    private static final Object TAB_SWIPE_LOCK;
    static final float THIN_RING = 0.5f;
    static final String THIN_STORY_RINGS = "thin_story_rings";
    private static final String THUMBS_UP;
    static final int UNSENT_PLACEHOLDER_SUBTYPE = 1;
    static final int UNSENT_PLACEHOLDER_TYPE = 5;
    static final String UPLOAD_STARTER = "_messenger";
    private static final Set<String> UPRIGHT_SCREENS;
    private static Method allocateMethod;
    static volatile Context appContext;
    static volatile int avatarShape;
    static boolean bubbleRoutes;
    static volatile boolean chatTray;
    static volatile Boolean customFont;
    static volatile Boolean floatingBar;
    static volatile Set<String> hiddenBadges;
    private static volatile Enum<?> inboxFolder;
    private static volatile Long installedAt;
    static volatile Boolean keptSearchBar;
    static volatile Boolean landscape;
    static volatile String lastEmojiLog;
    static volatile ReplyMarker lastReply;
    private static Object legacyDrawerKey;
    static volatile boolean likeWithoutFont;
    static volatile ConcurrentHashMap<String, Long> localReadChats;
    static int mergeTries;
    static Typeface mergedEmoji;
    static File mergedEmojiFile;
    static volatile File messengerEmojiFile;
    static volatile Boolean metaAiTab;
    static volatile Boolean oldEmojiDrawer;
    static volatile SharedPreferences preferences;
    static boolean preview;
    private static final Set<Object> ringDrawables;
    static volatile Boolean scrollAwayBar;
    static final Map<String, List<WeakReference<Object>>> storyRings;
    static volatile Boolean storyTargetWanted;
    static volatile Typeface systemEmoji;
    static volatile String systemEmojiFont;
    static volatile boolean systemEmojiMissing;
    static volatile Object systemEmojiShaped;
    static volatile String systemEmojiSource;
    static volatile Boolean tabSwiping;
    private static Object unsafeInstance;
    static volatile Set<String> installed = Collections.emptySet();
    static final ConcurrentHashMap<String, Long> activeAt = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<String, String> hookErrors = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<String, Long> hookErrorLogged = new ConcurrentHashMap<>();
    private static final Object META_AI_TAB = new Object();
    static final String SHOW_PEOPLE_TAB = "tab_people_show";
    static final String SHOW_SETTINGS_TAB = "tab_settings_show";
    static final String SHOW_INSTANTS_TAB = "tab_instants_show";
    static final List<String> BOTTOM_TABS = Collections.unmodifiableList(Arrays.asList("tab_people", "tab_notifications", "tab_stories", SHOW_PEOPLE_TAB, SHOW_SETTINGS_TAB, SHOW_INSTANTS_TAB));
    static final ConcurrentHashMap<String, Boolean> bottomTabs = new ConcurrentHashMap<>();
    static final List<String> TAB_CONTROLS = Collections.unmodifiableList(Arrays.asList("tab_people", "tab_notifications", "tab_stories", "meta_ai", SHOW_PEOPLE_TAB, SHOW_SETTINGS_TAB, SHOW_INSTANTS_TAB));

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("inbox", "tab_badges_keep_chats");
        linkedHashMap.put("people", "tab_badges_keep_people");
        linkedHashMap.put("jewel", "tab_badges_keep_notifications");
        linkedHashMap.put("more", "tab_badges_keep_menu");
        linkedHashMap.put("facebook", "tab_badges_keep_facebook");
        KEEP_BADGES = Collections.unmodifiableMap(linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(BUBBLE_CHAT_HEADS, "bubbles");
        linkedHashMap2.put(KEEP_FACEBOOK_PROFILE, "facebook");
        linkedHashMap2.put(AVATAR_ROUNDED, AVATAR_SHAPE);
        Iterator<String> it = KEEP_BADGES.values().iterator();
        while (it.hasNext()) {
            linkedHashMap2.put(it.next(), TAB_BADGES);
        }
        linkedHashMap2.put("quiet_calls_chosen", "quiet_calls");
        linkedHashMap2.put("quiet_mode_daily", "quiet_mode");
        linkedHashMap2.put("system_camera_ask", "system_camera");
        linkedHashMap2.put("message_log_save_expiring", "message_log");
        linkedHashMap2.put("message_log_keep_voice", "message_log");
        linkedHashMap2.put("message_log_keep_photos", "message_log");
        linkedHashMap2.put("message_log_keep_videos", "message_log");
        linkedHashMap2.put("message_log_quiet_chats", "message_log");
        linkedHashMap2.put("message_log_button", "message_log");
        linkedHashMap2.put("message_log_menu_row", "message_log");
        linkedHashMap2.put("message_log_chat_row", "message_log");
        linkedHashMap2.put("story_seen_button", "anonymous_stories");
        linkedHashMap2.put("call_captions_speak", "call_captions");
        linkedHashMap2.put("call_captions_duck", "call_captions");
        linkedHashMap2.put("save_view_once", "allow_screenshot");
        linkedHashMap2.put("floating_menu", "menu_blur");
        linkedHashMap2.put(HIDE_DELIVERED, "hide_read_receipts");
        linkedHashMap2.put("chat_page_buttons", "chat_jump");
        SUB_SWITCHES = Collections.unmodifiableMap(linkedHashMap2);
        HIDDEN_BADGES = new Object();
        EMOJI_DRAWER = new Object();
        SEARCH_BAR_LOCK = new Object();
        LANDSCAPE_LOCK = new Object();
        UPRIGHT_SCREENS = Settings$$ExternalSyntheticBackport0.m(new Object[]{"com.facebook.messaging.quicksnap.QuicksnapActivity", "com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.scanner.NetworkVerificationQrCodeScannerActivity"});
        MQTT_TELEMETRY_TOPICS = Collections.unmodifiableSet(new HashSet(Arrays.asList("/mqtt_health_stats", "/fbns_exp_logging")));
        TAB_BAR_LOCK = new Object();
        TAB_SWIPE_LOCK = new Object();
        avatarShape = -1;
        AVATAR_SHAPE_LOCK = new Object();
        ringDrawables = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        INCOMING_ID = new ThreadLocal<>();
        INCOMING_MEDIA = new ThreadLocal<>();
        LOCAL_READ_LOCK = new Object();
        SEEN_STORIES_LOCK = new Object();
        float f = 0.75f;
        boolean z = true;
        storyRings = new LinkedHashMap<String, List<WeakReference<Object>>>(16, f, z) { // from class: app.hushmessenger.extension.Settings.1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, List<WeakReference<Object>>> entry) {
                return size() > 512;
            }
        };
        KEPT_UNSENT_LOCK = new Object();
        int i = 64;
        ROW_TEXT = Collections.synchronizedMap(new LinkedHashMap<String, String>(i, f, z) { // from class: app.hushmessenger.extension.Settings.2
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, String> entry) {
                return size() > Settings.ROW_TEXT_LIMIT;
            }
        });
        STAMP_OWNER = Collections.synchronizedMap(new LinkedHashMap<String, String>(i, f, z) { // from class: app.hushmessenger.extension.Settings.3
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, String> entry) {
                return size() > Settings.ROW_TEXT_LIMIT;
            }
        });
        LIKE = new String(Character.toChars(983040));
        THUMBS_UP = new String(Character.toChars(128077));
        CUSTOM_FONT = new Object();
        MENU_LISTENER_LOGGED = new AtomicBoolean();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[Catch: NameNotFoundException -> 0x0080, TryCatch #1 {NameNotFoundException -> 0x0080, blocks: (B:26:0x0052, B:27:0x005a, B:30:0x0061, B:32:0x0070, B:34:0x0076), top: B:62:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0106  */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public static void initialize(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        SharedPreferences.Editor editorPutBoolean;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        appContext = applicationContext;
        HashSet hashSet = new HashSet();
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                try {
                    if (bundle.getBoolean("hush.preview", false)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = true;
                    } else {
                        try {
                            if (!HostScreens.nativeBubbleRoutes() || (bundle != null && bundle.getBoolean("hush.native_bubble_routes", false))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } catch (PackageManager.NameNotFoundException e) {
                            e = e;
                            z3 = true;
                            z2 = false;
                            Log.e("MessengerLM", "Can't read installed controls", e);
                            hashSet.addAll(bundled(HostScreens.bundledControls()));
                            preview = z;
                            bubbleRoutes = z2;
                            installed = Collections.unmodifiableSet(hashSet);
                            hookErrorLogged.clear();
                            preferences = appContext.getSharedPreferences("hushmessenger", 0);
                            if (installed.contains("chat_preview")) {
                                editorPutBoolean = preferences.edit().putBoolean("chat_preview", true).putBoolean("lm_private_peek_14", true);
                                if (installed.contains("chat_preview_size")) {
                                    editorPutBoolean.putBoolean("chat_preview_size", true);
                                }
                                editorPutBoolean.apply();
                            }
                            if (appContext.getPackageName().equals(Application.getProcessName())) {
                                if (installed.contains("message_log")) {
                                    if (z3) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                MessageLog.scheduleExpiry();
                            }
                        }
                    }
                    if (bundle != null) {
                        try {
                            for (String str : bundle.keySet()) {
                                if (!str.startsWith("hush.feature.") && bundle.getBoolean(str, false)) {
                                    hashSet.add(str.substring(13));
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e2) {
                            e = e2;
                            z3 = true;
                            Log.e("MessengerLM", "Can't read installed controls", e);
                        }
                    }
                    z3 = true;
                } catch (PackageManager.NameNotFoundException e3) {
                    e = e3;
                    z3 = true;
                    z = false;
                    z2 = false;
                    Log.e("MessengerLM", "Can't read installed controls", e);
                    hashSet.addAll(bundled(HostScreens.bundledControls()));
                    preview = z;
                    bubbleRoutes = z2;
                    installed = Collections.unmodifiableSet(hashSet);
                    hookErrorLogged.clear();
                    preferences = appContext.getSharedPreferences("hushmessenger", 0);
                    if (installed.contains("chat_preview")) {
                        editorPutBoolean = preferences.edit().putBoolean("chat_preview", true).putBoolean("lm_private_peek_14", true);
                        if (installed.contains("chat_preview_size")) {
                            editorPutBoolean.putBoolean("chat_preview_size", true);
                        }
                        editorPutBoolean.apply();
                    }
                    if (appContext.getPackageName().equals(Application.getProcessName())) {
                        if (installed.contains("message_log")) {
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        MessageLog.scheduleExpiry();
                    }
                }
            } else {
                z = false;
                if (!z) {
                    z2 = true;
                } else if (HostScreens.nativeBubbleRoutes()) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (bundle != null) {
                    while (r5.hasNext()) {
                        if (!str.startsWith("hush.feature.")) {
                        }
                    }
                }
                z3 = true;
            }
        } catch (PackageManager.NameNotFoundException e4) {
            e = e4;
            z = false;
            z2 = false;
            z3 = false;
        }
        hashSet.addAll(bundled(HostScreens.bundledControls()));
        preview = z;
        bubbleRoutes = z2;
        installed = Collections.unmodifiableSet(hashSet);
        hookErrorLogged.clear();
        preferences = appContext.getSharedPreferences("hushmessenger", 0);
        if (installed.contains("chat_preview") && !preferences.getBoolean("lm_private_peek_14", false)) {
            editorPutBoolean = preferences.edit().putBoolean("chat_preview", true).putBoolean("lm_private_peek_14", true);
            if (installed.contains("chat_preview_size")) {
                editorPutBoolean.putBoolean("chat_preview_size", true);
            }
            editorPutBoolean.apply();
        }
        if (appContext.getPackageName().equals(Application.getProcessName())) {
            if (installed.contains("message_log")) {
                MessageLog.scheduleExpiry();
            } else {
                if (z3 || preview) {
                    return;
                }
                MessageLog.dropLeftovers(appContext);
            }
        }
    }

    static Set<String> bundled(String str) {
        HashSet hashSet = new HashSet();
        if (str != null) {
            for (String str2 : str.split(",")) {
                if (!str2.isEmpty()) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    public static boolean enabled(String str) {
        boolean zWouldUse = wouldUse(str);
        if (zWouldUse) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = activeAt.get(str);
            if (l == null || jCurrentTimeMillis - l.longValue() >= 1000 || jCurrentTimeMillis < l.longValue() || hookErrors.containsKey(str)) {
                activeAt.put(str, Long.valueOf(jCurrentTimeMillis));
            }
        }
        return zWouldUse;
    }

    static boolean wouldUse(String str) {
        if (!HostScreens.started) {
            HostScreens.initializeLate();
        }
        if (HostScreens.failed) {
            return false;
        }
        SharedPreferences sharedPreferences = preferences;
        return (!installed.contains(str) || sharedPreferences == null || sharedPreferences.getBoolean("paused", false) || CrashGuard.isSafeMode() || !sharedPreferences.getBoolean(str, false)) ? false : true;
    }

    static boolean running() {
        SharedPreferences sharedPreferences;
        if (!HostScreens.started) {
            HostScreens.initializeLate();
        }
        return (HostScreens.failed || (sharedPreferences = preferences) == null || sharedPreferences.getBoolean("paused", false) || CrashGuard.isSafeMode()) ? false : true;
    }

    public static long lastActive(String str) {
        Long l = activeAt.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    static void hookFailed(String str, String str2, Throwable th) throws PackageManager.NameNotFoundException {
        String strDescribeHookError = describeHookError(th);
        if (logDue(str, strDescribeHookError)) {
            Log.e("MessengerLM", str2, th);
        }
        recordHookError(str, strDescribeHookError);
    }

    static void hookFailedPrivately(String str, String str2, Throwable th) throws PackageManager.NameNotFoundException {
        String strDescribeHookError = describeHookError(th);
        if (logDue(str, strDescribeHookError)) {
            Log.e("MessengerLM", str2 + ": " + strDescribeHookError);
        }
        recordHookError(str, strDescribeHookError);
    }

    private static synchronized boolean logDue(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = hookErrorLogged.get(str + "|" + str2);
        if (l != null && jCurrentTimeMillis - l.longValue() < 60000 && jCurrentTimeMillis >= l.longValue()) {
            return false;
        }
        hookErrorLogged.put(str + "|" + str2, Long.valueOf(jCurrentTimeMillis));
        return true;
    }

    private static String describeHookError(Throwable th) {
        String str;
        StackTraceElement[] stackTrace = th.getStackTrace();
        StackTraceElement stackTraceElement = stackTrace.length == 0 ? null : stackTrace[0];
        for (StackTraceElement stackTraceElement2 : stackTrace) {
            if (stackTraceElement2.getClassName().startsWith("app.hushmessenger.")) {
                stackTraceElement = stackTraceElement2;
                break;
            }
        }
        if (stackTraceElement == null) {
            str = "unknown";
        } else {
            str = stackTraceElement.getClassName().substring(stackTraceElement.getClassName().lastIndexOf(46) + 1) + "." + stackTraceElement.getMethodName() + (stackTraceElement.getLineNumber() >= 0 ? ":" + stackTraceElement.getLineNumber() : SHARED_STAMP);
        }
        return th.getClass().getName() + " at " + str;
    }

    private static synchronized void recordHookError(String str, String str2) throws PackageManager.NameNotFoundException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        hookErrors.put(str, str2 + "|" + jCurrentTimeMillis);
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences != null) {
            String strPatchedBuild = patchedBuild(appContext);
            boolean z = (strPatchedBuild == null || strPatchedBuild.equals(sharedPreferences.getString(HOOK_ERRORS_BUILD, null))) ? false : true;
            String string = z ? null : sharedPreferences.getString(HOOK_ERROR + str, null);
            if (string == null || jCurrentTimeMillis - hookErrorTime(string) >= 60000 || jCurrentTimeMillis < hookErrorTime(string)) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (z) {
                    for (String str3 : sharedPreferences.getAll().keySet()) {
                        if (str3.startsWith(HOOK_ERROR)) {
                            editorEdit.remove(str3);
                        }
                    }
                    editorEdit.putString(HOOK_ERRORS_BUILD, strPatchedBuild);
                }
                editorEdit.putString(HOOK_ERROR + str, str2 + "|" + jCurrentTimeMillis).apply();
            }
        }
    }

    private static String savedHookError(SharedPreferences sharedPreferences, String str) {
        if (savedHookErrorsCurrent(sharedPreferences)) {
            return sharedPreferences.getString(HOOK_ERROR + str, null);
        }
        return null;
    }

    private static boolean savedHookErrorsCurrent(SharedPreferences sharedPreferences) throws PackageManager.NameNotFoundException {
        String strPatchedBuild = patchedBuild(appContext);
        return strPatchedBuild == null || strPatchedBuild.equals(sharedPreferences.getString(HOOK_ERRORS_BUILD, null));
    }

    static long hookErrorTime(String str) {
        try {
            return Long.parseLong(str.substring(str.lastIndexOf(124) + 1));
        } catch (RuntimeException e) {
            return 0L;
        }
    }

    static long hookErrorAt(String str) {
        String strSavedHookError = hookErrors.get(str);
        SharedPreferences sharedPreferences = preferences;
        if (strSavedHookError == null && sharedPreferences != null) {
            strSavedHookError = savedHookError(sharedPreferences, str);
        }
        if (strSavedHookError == null) {
            return 0L;
        }
        return hookErrorTime(strSavedHookError);
    }

    static Map<String, String> lastHookErrors() {
        TreeMap treeMap = new TreeMap();
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences != null && savedHookErrorsCurrent(sharedPreferences)) {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                if (entry.getKey().startsWith(HOOK_ERROR) && (entry.getValue() instanceof String)) {
                    treeMap.put(entry.getKey().substring(HOOK_ERROR.length()), (String) entry.getValue());
                }
            }
        }
        treeMap.putAll(hookErrors);
        return treeMap;
    }

    public static boolean hideStories() {
        return enabled("stories");
    }

    public static boolean hideInstantsButton() {
        return enabled("instants_button");
    }

    public static boolean hideFacebook() {
        return enabled("facebook");
    }

    public static boolean hideFacebookProfile() {
        return hideFacebook() && !preferences.getBoolean(KEEP_FACEBOOK_PROFILE, false);
    }

    public static List<?> withoutViewProfile(List<?> list) throws PackageManager.NameNotFoundException {
        if (list != null) {
            try {
                if (hideFacebookProfile()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (Object obj : list) {
                        if (!(obj instanceof Enum) || !"VIEW_PROFILE".equals(((Enum) obj).name())) {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList.size() == list.size() ? list : arrayList;
                }
            } catch (RuntimeException e) {
                hookFailed("facebook", "Can't hide View profile on an empty chat", e);
                return list;
            }
        }
        return list;
    }

    public static boolean hideMetaAi() {
        return enabled("meta_ai");
    }

    public static Object hideMetaAiRow(Object obj, Object obj2) throws PackageManager.NameNotFoundException {
        try {
            return hideMetaAi() ? obj2 : obj;
        } catch (RuntimeException e) {
            hookFailed("meta_ai", "Can't hide Meta AI in @ suggestions", e);
            return obj;
        }
    }

    public static boolean metaAiRowShown(int i) throws PackageManager.NameNotFoundException {
        if (i == 0) {
            return false;
        }
        try {
            return true ^ hideMetaAi();
        } catch (RuntimeException e) {
            hookFailed("meta_ai", "Can't hide Meta AI in @ suggestions", e);
            return true;
        }
    }

    public static boolean metaAiSearchHint(boolean z) throws PackageManager.NameNotFoundException {
        if (!z) {
            return false;
        }
        try {
            return true ^ hideMetaAi();
        } catch (RuntimeException e) {
            hookFailed("meta_ai", "Can't change the search hint", e);
            return true;
        }
    }

    public static boolean hideMetaAiTab() {
        boolean zBooleanValue;
        Boolean bool = metaAiTab;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!HostScreens.started) {
            HostScreens.initializeLate();
        }
        synchronized (META_AI_TAB) {
            if (metaAiTab == null) {
                metaAiTab = Boolean.valueOf(hideMetaAi());
            }
            zBooleanValue = metaAiTab.booleanValue();
        }
        return zBooleanValue;
    }

    public static boolean hidePeopleTab() {
        return hideBottomTab("tab_people");
    }

    public static boolean hideNotificationsTab() {
        return hideBottomTab("tab_notifications");
    }

    private static boolean hideBottomTab(String str) {
        boolean zHeldBottomTab = heldBottomTab(str);
        if (zHeldBottomTab) {
            activeAt.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        return zHeldBottomTab;
    }

    private static boolean heldBottomTab(String str) {
        Boolean boolValueOf = bottomTabs.get(str);
        if (boolValueOf == null) {
            boolean zWouldUse = wouldUse(str);
            Boolean boolPutIfAbsent = bottomTabs.putIfAbsent(str, Boolean.valueOf(zWouldUse));
            boolValueOf = boolPutIfAbsent == null ? Boolean.valueOf(zWouldUse) : boolPutIfAbsent;
        }
        return boolValueOf.booleanValue();
    }

    public static <T> List<T> visibleTabs(List<T> list) throws PackageManager.NameNotFoundException {
        boolean z = false;
        try {
            ArrayList arrayList = new ArrayList(list.size() + 3);
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            for (Object obj : list) {
                String strBarTabKey = null;
                String strName = obj instanceof Enum ? ((Enum) obj).name() : null;
                if ("PEOPLE".equals(strName)) {
                    z2 = true;
                } else if (SETTINGS_TAB.equals(strName)) {
                    z3 = true;
                } else if (INSTANTS_TAB.equals(strName)) {
                    z4 = true;
                }
                if (strName != null) {
                    strBarTabKey = barTabKey(strName);
                }
                if (strBarTabKey != null) {
                    if ("meta_ai".equals(strBarTabKey)) {
                        if (!hideMetaAiTab()) {
                        }
                    } else if (!hideBottomTab(strBarTabKey)) {
                    }
                }
                arrayList.add(obj);
            }
            boolean z5 = !z2 && heldBottomTab(SHOW_PEOPLE_TAB) && !heldBottomTab("tab_people") && addPeopleTab(arrayList);
            if (z5) {
                activeAt.put(SHOW_PEOPLE_TAB, Long.valueOf(System.currentTimeMillis()));
            }
            if (!z3 && heldBottomTab(SHOW_SETTINGS_TAB) && addSettingsTab(arrayList)) {
                activeAt.put(SHOW_SETTINGS_TAB, Long.valueOf(System.currentTimeMillis()));
                z5 = true;
            }
            if (!z4 && heldBottomTab(SHOW_INSTANTS_TAB) && addInstantsTab(arrayList)) {
                activeAt.put(SHOW_INSTANTS_TAB, Long.valueOf(System.currentTimeMillis()));
                z5 = true;
            }
            return (z5 || arrayList.size() != list.size()) ? arrayList : list;
        } catch (RuntimeException e) {
            for (String str : TAB_CONTROLS) {
                if (wouldUse(str)) {
                    hookFailed(str, "Can't line up the tab bar", e);
                    z = true;
                }
            }
            if (!z) {
                Log.e("MessengerLM", "Can't line up the tab bar", e);
            }
            return list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> boolean addPeopleTab(List<T> list) throws PackageManager.NameNotFoundException {
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            if (obj instanceof Enum) {
                Enum r2 = (Enum) obj;
                if ("INBOX".equals(r2.name())) {
                    for (Object obj2 : r2.getDeclaringClass().getEnumConstants()) {
                        if ("PEOPLE".equals(((Enum) obj2).name())) {
                            list.add(i + 1, obj2);
                            return true;
                        }
                    }
                    break;
                }
            }
        }
        hookFailed(SHOW_PEOPLE_TAB, "Can't find the People tab", new IllegalStateException("no INBOX and PEOPLE tabs"));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> boolean addSettingsTab(List<T> list) throws PackageManager.NameNotFoundException {
        for (Object obj : list) {
            if (obj instanceof Enum) {
                for (Object obj2 : ((Enum) obj).getDeclaringClass().getEnumConstants()) {
                    if (SETTINGS_TAB.equals(((Enum) obj2).name())) {
                        list.add(obj2);
                        return true;
                    }
                }
                break;
            }
        }
        hookFailed(SHOW_SETTINGS_TAB, "Can't find the settings tab", new IllegalStateException("no ME_SETTING tab"));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> boolean addInstantsTab(List<T> list) throws PackageManager.NameNotFoundException {
        for (Object obj : list) {
            if (obj instanceof Enum) {
                for (Object obj2 : ((Enum) obj).getDeclaringClass().getEnumConstants()) {
                    if (INSTANTS_TAB.equals(((Enum) obj2).name())) {
                        list.add((list.size() + 1) / 2, obj2);
                        return true;
                    }
                }
                break;
            }
        }
        hookFailed(SHOW_INSTANTS_TAB, "Can't find the Instants tab", new IllegalStateException("no CREATION tab"));
        return false;
    }

    static String barTabKey(String str) {
        switch (str) {
            case "PEOPLE":
                return "tab_people";
            case "AI":
                return "meta_ai";
            case "MUSE":
                return "meta_ai";
            case "JEWEL":
                return "tab_notifications";
            case "MONTAGE":
                return "tab_stories";
            default:
                return null;
        }
    }

    static Set<String> badgesToHide() {
        if (!wouldUse(TAB_BADGES)) {
            return Collections.emptySet();
        }
        SharedPreferences sharedPreferences = preferences;
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, String> entry : KEEP_BADGES.entrySet()) {
            if (!sharedPreferences.getBoolean(entry.getValue(), false)) {
                hashSet.add(entry.getKey());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static Set<String> hiddenBadges() {
        Set<String> set;
        Set<String> set2 = hiddenBadges;
        if (set2 != null) {
            return set2;
        }
        if (!HostScreens.started) {
            HostScreens.initializeLate();
        }
        synchronized (HIDDEN_BADGES) {
            if (hiddenBadges == null) {
                hiddenBadges = badgesToHide();
            }
            set = hiddenBadges;
        }
        return set;
    }

    public static boolean hideTabBadge(String str) throws PackageManager.NameNotFoundException {
        if (str != null) {
            try {
                if (hiddenBadges().contains(str)) {
                    activeAt.put(TAB_BADGES, Long.valueOf(System.currentTimeMillis()));
                    return true;
                }
            } catch (RuntimeException e) {
                hookFailed(TAB_BADGES, "Can't hide a tab badge", e);
                return false;
            }
        }
        return false;
    }

    public static boolean facebookButtonBadge(boolean z) {
        return z && !hideTabBadge("facebook");
    }

    public static boolean hideTabLabels() throws PackageManager.NameNotFoundException {
        try {
            if (!enabled(HIDE_TAB_LABELS)) {
                return false;
            }
            activeAt.put(HIDE_TAB_LABELS, Long.valueOf(System.currentTimeMillis()));
            return true;
        } catch (RuntimeException e) {
            hookFailed(HIDE_TAB_LABELS, "Can't hide a tab label", e);
            return false;
        }
    }

    public static boolean redesignedEmojiDrawer(boolean z) {
        if (!z) {
            return false;
        }
        Boolean bool = oldEmojiDrawer;
        if (bool == null) {
            if (!HostScreens.started) {
                HostScreens.initializeLate();
            }
            synchronized (EMOJI_DRAWER) {
                if (oldEmojiDrawer == null) {
                    oldEmojiDrawer = Boolean.valueOf(wouldUse("emoji_drawer"));
                }
                bool = oldEmojiDrawer;
            }
        }
        if (!bool.booleanValue()) {
            return true;
        }
        activeAt.put("emoji_drawer", Long.valueOf(System.currentTimeMillis()));
        return false;
    }

    public static boolean inboxSearchIcon(Object obj, long j) {
        return searchIcon(searchIconFlag(obj, j));
    }

    static boolean searchIcon(boolean z) {
        if (!z) {
            return false;
        }
        Boolean bool = keptSearchBar;
        if (bool == null) {
            if (!HostScreens.started) {
                HostScreens.initializeLate();
            }
            synchronized (SEARCH_BAR_LOCK) {
                if (keptSearchBar == null) {
                    keptSearchBar = Boolean.valueOf(wouldUse(SEARCH_BAR));
                }
                bool = keptSearchBar;
            }
        }
        if (!bool.booleanValue()) {
            return true;
        }
        activeAt.put(SEARCH_BAR, Long.valueOf(System.currentTimeMillis()));
        return false;
    }

    static boolean searchIconFlag(Object obj, long j) {
        return false;
    }

    private static boolean landscapeHeld() {
        Boolean bool = landscape;
        if (bool == null) {
            if (!HostScreens.started) {
                HostScreens.initializeLate();
            }
            synchronized (LANDSCAPE_LOCK) {
                if (landscape == null) {
                    landscape = Boolean.valueOf(wouldUse(LANDSCAPE));
                }
                bool = landscape;
            }
        }
        if (bool.booleanValue()) {
            activeAt.put(LANDSCAPE, Long.valueOf(System.currentTimeMillis()));
        }
        return bool.booleanValue();
    }

    static boolean keepsUpright(String str) {
        return UPRIGHT_SCREENS.contains(str);
    }

    public static boolean portraitLock(boolean z, Activity activity) throws PackageManager.NameNotFoundException {
        if (!z) {
            return false;
        }
        if (activity != null) {
            try {
                if (keepsUpright(activity.getClass().getName())) {
                    return true;
                }
            } catch (RuntimeException e) {
                hookFailed(LANDSCAPE, "Can't let Messenger turn sideways", e);
                return true;
            }
        }
        return true ^ landscapeHeld();
    }

    public static int mediaOrientation(int i) throws PackageManager.NameNotFoundException {
        if (i != 1) {
            return i;
        }
        try {
            if (landscapeHeld()) {
                return -1;
            }
            return i;
        } catch (RuntimeException e) {
            hookFailed(LANDSCAPE, "Can't keep a viewer from locking portrait", e);
            return i;
        }
    }

    static Boolean heldUntilRestart(String str) {
        Boolean bool;
        if (TAB_BADGES.equals(str)) {
            Set<String> set = hiddenBadges;
            if (set == null) {
                return null;
            }
            Set<String> setBadgesToHide = badgesToHide();
            if (set.equals(setBadgesToHide)) {
                return null;
            }
            return Boolean.valueOf(!set.isEmpty() && setBadgesToHide.isEmpty());
        }
        if (AVATAR_SHAPE.equals(str)) {
            int i = avatarShape;
            int iAvatarShapeNow = avatarShapeNow();
            if (i < 0 || i == iAvatarShapeNow) {
                return null;
            }
            return Boolean.valueOf(iAvatarShapeNow == 0);
        }
        if ("call_recording".equals(str) || "call_captions".equals(str)) {
            return CallRecording.heldPlayout(str);
        }
        if ("tab_swipe".equals(str)) {
            Boolean bool2 = tabSwiping;
            return (bool2 == null || bool2.booleanValue() || !wouldUse(str)) ? null : false;
        }
        if ("meta_ai".equals(str)) {
            bool = metaAiTab;
        } else if ("emoji_drawer".equals(str)) {
            bool = oldEmojiDrawer;
        } else if (SEARCH_BAR.equals(str)) {
            bool = keptSearchBar;
        } else if (LANDSCAPE.equals(str)) {
            bool = landscape;
        } else if ("custom_font".equals(str)) {
            bool = customFont;
        } else if (FLOATING_TAB_BAR.equals(str)) {
            bool = floatingBar;
        } else {
            bool = TAB_BAR_SCROLL_AWAY.equals(str) ? scrollAwayBar : bottomTabs.get(str);
        }
        if (bool == null || bool.booleanValue() == wouldUse(str)) {
            return null;
        }
        return bool;
    }

    public static String emojiSearchMode(String str) throws PackageManager.NameNotFoundException {
        if (!"expression_search".equals(str)) {
            return str;
        }
        try {
            return enabled("emoji_search") ? "expression" : str;
        } catch (RuntimeException e) {
            hookFailed("emoji_search", "Can't keep emoji search on emoji", e);
            return str;
        }
    }

    public static boolean showSubtabs(boolean z) {
        return z && !enabled("subtabs");
    }

    public static boolean hidePeopleSection(boolean z) {
        return z || enabled("people");
    }

    public static boolean keepPeopleSection(boolean z) {
        return z && !enabled("people");
    }

    public static boolean suppressTyping() {
        return ChatPreviewSize.privatePreview() || enabled("typing");
    }

    public static boolean stopAnalyticsUploads() {
        return enabled("analytics_uploads");
    }

    public static void releaseUploadStarter(Intent intent) throws PackageManager.NameNotFoundException {
        if (intent == null) {
            return;
        }
        try {
            Bundle extras = intent.getExtras();
            Object obj = extras == null ? null : extras.get(UPLOAD_STARTER);
            if (obj instanceof Messenger) {
                ((Messenger) obj).send(Message.obtain());
            }
        } catch (DeadObjectException e) {
        } catch (RemoteException e2) {
            e = e2;
            hookFailed("analytics_uploads", "Couldn't answer the analytics upload starter", e);
        } catch (RuntimeException e3) {
            e = e3;
            hookFailed("analytics_uploads", "Couldn't answer the analytics upload starter", e);
        }
    }

    public static boolean stopAttributionUploads() {
        return enabled("attribution_uploads");
    }

    public static boolean stopAdEvents() {
        return enabled("ad_events");
    }

    public static boolean dwellLogged(boolean z) throws PackageManager.NameNotFoundException {
        if (!z) {
            return false;
        }
        try {
            return !enabled(DWELL_TRACKING);
        } catch (RuntimeException e) {
            hookFailed(DWELL_TRACKING, "Can't drop the attention report", e);
            return z;
        }
    }

    public static boolean playVideoLink(Context context, Uri uri) throws PackageManager.NameNotFoundException {
        try {
            return enabled("link_player") && LinkPlayer.play(context, uri);
        } catch (LinkageError | RuntimeException e) {
            hookFailedPrivately("link_player", "Can't play that link in the chat", e);
            return false;
        }
    }

    public static boolean dropMqttPublish(String str) throws PackageManager.NameNotFoundException {
        if (str != null) {
            try {
                if (MQTT_TELEMETRY_TOPICS.contains(str) && enabled(MQTT_TELEMETRY)) {
                    return true;
                }
            } catch (RuntimeException e) {
                hookFailed(MQTT_TELEMETRY, "Can't check an MQTT publish", e);
                return false;
            }
        }
        return false;
    }

    public static boolean mqttHealthKeepalive(boolean z) throws PackageManager.NameNotFoundException {
        if (!z) {
            return false;
        }
        try {
            return !enabled(MQTT_TELEMETRY);
        } catch (RuntimeException e) {
            hookFailed(MQTT_TELEMETRY, "Can't check the MQTT keepalive", e);
            return z;
        }
    }

    public static boolean stopNearbyScans() {
        return enabled("nearby_scans");
    }

    public static boolean stopPhoneIdSync() {
        return enabled("phone_id_sync");
    }

    public static boolean skipPasskeySignIn() {
        return enabled(PASSKEY_LOGIN);
    }

    public static boolean holdStoryAtEnd() {
        return enabled("story_hold");
    }

    public static boolean chatPreview(boolean z) {
        return enabled("chat_preview") || z;
    }

    public static boolean inboxTyping(boolean z) {
        return enabled("inbox_typing") || z;
    }

    public static boolean captionBeforeMedia(String str) {
        return (str == null || str.trim().isEmpty() || !enabled("media_caption")) ? false : true;
    }

    public static boolean quietIncomingCalls() {
        return (QuietCalls.chosen() && enabled("quiet_calls")) || QuietMode.call();
    }

    public static String wifiName(String str) {
        return hideWifi(str, HIDDEN_WIFI_NAME);
    }

    public static String wifiBssid(String str) {
        return hideWifi(str, HIDDEN_WIFI_BSSID);
    }

    private static String hideWifi(String str, String str2) throws PackageManager.NameNotFoundException {
        if (str == null) {
            return null;
        }
        try {
            return enabled("nearby_scans") ? str2 : str;
        } catch (RuntimeException e) {
            hookFailed("nearby_scans", "Can't check Stop nearby scans", e);
            return str;
        }
    }

    public static int pinnedChatLimit(int i) throws PackageManager.NameNotFoundException {
        try {
            return enabled(PINNED_CHATS) ? Math.max(i, PINNED_CHAT_LIMIT) : i;
        } catch (RuntimeException e) {
            hookFailed(PINNED_CHATS, "Can't check the pinned chat limit", e);
            return i;
        }
    }

    public static boolean blockDisappearingSwipe() {
        return enabled("disappearing_swipe");
    }

    public static boolean hideRecentMedia() {
        return enabled("recent_media");
    }

    public static boolean viewOnceOffered(boolean z) {
        return z || enabled("view_once_anywhere");
    }

    public static boolean keepShareStory(boolean z) {
        return z && !enabled(SHARE_STORY);
    }

    public static Object shareStorySection(Object obj, Object obj2) {
        return (obj == obj2 || !enabled(SHARE_STORY)) ? obj : obj2;
    }

    public static boolean storyShareTarget(int i) {
        storyTargetWanted = Boolean.valueOf(i != 0);
        return (i == 0 || enabled(SHARE_STORY)) ? false : true;
    }

    static void syncStoryShareTarget(Context context) throws PackageManager.NameNotFoundException {
        if (installed.contains(SHARE_STORY)) {
            Boolean bool = wouldUse(SHARE_STORY) ? Boolean.FALSE : storyTargetWanted;
            if (bool == null) {
                return;
            }
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, STORY_SHARE_ACTIVITY);
            int i = bool.booleanValue() ? 1 : 2;
            try {
                if (packageManager.getComponentEnabledSetting(componentName) != i) {
                    packageManager.setComponentEnabledSetting(componentName, i, 1);
                }
            } catch (IllegalArgumentException | SecurityException e) {
                hookFailed(SHARE_STORY, "Can't change the Your story share target", e);
            }
        }
    }

    private static boolean heldTabBar(String str) {
        Boolean bool = FLOATING_TAB_BAR.equals(str) ? floatingBar : scrollAwayBar;
        if (bool == null) {
            if (!HostScreens.started) {
                HostScreens.initializeLate();
            }
            synchronized (TAB_BAR_LOCK) {
                if (FLOATING_TAB_BAR.equals(str)) {
                    if (floatingBar == null) {
                        floatingBar = Boolean.valueOf(wouldUse(str));
                    }
                    bool = floatingBar;
                } else {
                    if (scrollAwayBar == null) {
                        scrollAwayBar = Boolean.valueOf(wouldUse(str));
                    }
                    bool = scrollAwayBar;
                }
            }
        }
        if (bool.booleanValue()) {
            activeAt.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        return bool.booleanValue();
    }

    public static boolean floatingTabBar(int i) {
        return i != 0 || heldTabBar(FLOATING_TAB_BAR);
    }

    public static boolean tabBarOverlay(int i) {
        return i != 0 || heldTabBar(TAB_BAR_SCROLL_AWAY);
    }

    public static boolean tabBarScrollAway(int i) {
        if (i != 0) {
            return true;
        }
        Boolean bool = scrollAwayBar;
        if (bool == null) {
            return enabled(TAB_BAR_SCROLL_AWAY);
        }
        if (bool.booleanValue()) {
            activeAt.put(TAB_BAR_SCROLL_AWAY, Long.valueOf(System.currentTimeMillis()));
        }
        return bool.booleanValue();
    }

    public static boolean tabSwipe() {
        Boolean bool = tabSwiping;
        if (bool == null) {
            if (!HostScreens.started) {
                HostScreens.initializeLate();
            }
            synchronized (TAB_SWIPE_LOCK) {
                if (tabSwiping == null) {
                    tabSwiping = Boolean.valueOf(wouldUse("tab_swipe"));
                }
                bool = tabSwiping;
            }
        }
        return bool.booleanValue();
    }

    public static Object blockedListPicture(Object obj) {
        if (enabled(BLOCKED_LIST_PICTURES)) {
            return null;
        }
        return obj;
    }

    public static Object notificationFolder(Object obj) throws PackageManager.NameNotFoundException {
        boolean z = (obj instanceof Enum) && "RESTRICTED".equals(((Enum) obj).name());
        boolean z2 = z && enabled(RESTRICTED_NOTIFY);
        boolean z3 = z && !z2 && QuietChats.wanted();
        QuietChats.restrictedForLog(z3);
        if (!z2 && !z3) {
            return obj;
        }
        try {
            Class<?> declaringClass = ((Enum) obj).getDeclaringClass();
            Enum<?> r5 = inboxFolder;
            if (r5 == null || r5.getDeclaringClass() != declaringClass) {
                Enum<?> r8 = null;
                for (Field field : declaringClass.getDeclaredFields()) {
                    if (field.isEnumConstant() && field.getType() == declaringClass) {
                        field.setAccessible(true);
                        Enum<?> r10 = (Enum) field.get(null);
                        if ("INBOX".equals(r10.name())) {
                            r8 = r10;
                        }
                    }
                }
                if (r8 == null) {
                    throw new IllegalStateException("No INBOX folder in " + declaringClass.getName());
                }
                inboxFolder = r8;
                return r8;
            }
            return r5;
        } catch (ReflectiveOperationException | RuntimeException e) {
            QuietChats.restrictedForLog(false);
            if (z2) {
                hookFailed(RESTRICTED_NOTIFY, "Can't notify for a restricted chat", e);
            } else {
                hookFailed("message_log", "Can't log a restricted chat", e);
            }
            return obj;
        }
    }

    public static boolean quietChat(Object obj) {
        return QuietChats.muted(obj);
    }

    public static void loudChat(Object obj) {
        QuietChats.notifies(obj);
    }

    public static boolean logQuietChats() {
        return QuietChats.wanted() || HiddenWords.wanted();
    }

    public static boolean dropQuiet(Object obj, String str, String str2) {
        if (HiddenWords.marked(str)) {
            return true;
        }
        if (!QuietChats.isQuiet(obj)) {
            return false;
        }
        MessageLog.noteSender(String.valueOf(obj), str, str2);
        return true;
    }

    static int avatarShapeNow() {
        if (!wouldUse(AVATAR_SHAPE)) {
            return 0;
        }
        SharedPreferences sharedPreferences = preferences;
        return (sharedPreferences == null || !sharedPreferences.getBoolean(AVATAR_ROUNDED, false)) ? 1 : 2;
    }

    static int avatarShape() {
        int i = avatarShape;
        if (i < 0) {
            if (!HostScreens.started) {
                HostScreens.initializeLate();
            }
            synchronized (AVATAR_SHAPE_LOCK) {
                if (avatarShape < 0) {
                    avatarShape = avatarShapeNow();
                }
                i = avatarShape;
            }
        }
        if (i != 0) {
            activeAt.put(AVATAR_SHAPE, Long.valueOf(System.currentTimeMillis()));
        }
        return i;
    }

    static float avatarCornerPx() {
        return Resources.getSystem().getDisplayMetrics().density * AVATAR_CORNER_DP;
    }

    public static boolean avatarCircle(boolean z) throws PackageManager.NameNotFoundException {
        if (!z) {
            return false;
        }
        try {
            if (avatarShape() != 0) {
                return false;
            }
            return true;
        } catch (RuntimeException e) {
            hookFailed(AVATAR_SHAPE, "Can't change the profile picture shape", e);
            return true;
        }
    }

    public static float avatarRadius(boolean z, float f) throws PackageManager.NameNotFoundException {
        if (!z) {
            return f;
        }
        try {
            int iAvatarShape = avatarShape();
            if (iAvatarShape != 0) {
                if (iAvatarShape == 1) {
                    return 0.0f;
                }
                f = avatarCornerPx();
            }
            return f;
        } catch (RuntimeException e) {
            hookFailed(AVATAR_SHAPE, "Can't change the profile picture shape", e);
            return f;
        }
    }

    public static float[] avatarVitoRadii(boolean z, float[] fArr) throws PackageManager.NameNotFoundException {
        if (!z) {
            return fArr;
        }
        try {
            if (avatarShape() == 0) {
                return fArr;
            }
            return null;
        } catch (RuntimeException e) {
            hookFailed(AVATAR_SHAPE, "Can't change the profile picture shape", e);
            return fArr;
        }
    }

    public static float[] avatarRadii(float[] fArr, boolean z) throws PackageManager.NameNotFoundException {
        if (!z) {
            return fArr;
        }
        try {
            int iAvatarShape = avatarShape();
            if (iAvatarShape == 0) {
                return fArr;
            }
            float[] fArr2 = new float[STORY_RING_COPIES];
            if (iAvatarShape == 2) {
                Arrays.fill(fArr2, avatarCornerPx());
            }
            return fArr2;
        } catch (RuntimeException e) {
            hookFailed(AVATAR_SHAPE, "Can't change the profile picture shape", e);
            return fArr;
        }
    }

    public static Path avatarPath(Path path) throws PackageManager.NameNotFoundException {
        if (path == null) {
            return null;
        }
        try {
            int iAvatarShape = avatarShape();
            if (iAvatarShape == 0) {
                return path;
            }
            RectF rectFCoveredBounds = coveredBounds(path);
            Path path2 = new Path();
            if (iAvatarShape == 1) {
                path2.addRect(rectFCoveredBounds, Path.Direction.CW);
            } else {
                float fMin = Math.min(avatarCornerPx(), Math.min(rectFCoveredBounds.width(), rectFCoveredBounds.height()) / 2.0f);
                path2.addRoundRect(rectFCoveredBounds, fMin, fMin, Path.Direction.CW);
            }
            return path2;
        } catch (RuntimeException e) {
            hookFailed(AVATAR_SHAPE, "Can't change the profile picture shape", e);
            return path;
        }
    }

    static RectF coveredBounds(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        if (path.isConvex()) {
            return rectF;
        }
        Region region = new Region((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        Region region2 = new Region();
        return region2.setPath(path, region) ? new RectF(region2.getBounds()) : rectF;
    }

    public static void avatarOval(Canvas canvas, RectF rectF, Paint paint) throws PackageManager.NameNotFoundException {
        int iAvatarShape;
        try {
            iAvatarShape = avatarShape();
        } catch (RuntimeException e) {
            hookFailed(AVATAR_SHAPE, "Can't change the profile picture shape", e);
            iAvatarShape = 0;
        }
        if (iAvatarShape == 0) {
            canvas.drawOval(rectF, paint);
        } else if (iAvatarShape == 1) {
            canvas.drawRect(rectF, paint);
        } else {
            float fMin = Math.min(avatarCornerPx(), Math.min(rectF.width(), rectF.height()) / 2.0f);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    public static void storyRingMade(Object obj) {
        if (obj != null) {
            ringDrawables.add(obj);
        }
    }

    public static void storyRingArc(Canvas canvas, RectF rectF, float f, float f2, boolean z, Paint paint, Object obj) throws PackageManager.NameNotFoundException {
        int iAvatarShape;
        boolean z2 = false;
        boolean z3 = !z && ringDrawables.contains(obj);
        if (z3 && hideStories()) {
            return;
        }
        if (!z3) {
            iAvatarShape = 0;
        } else {
            try {
                iAvatarShape = avatarShape();
            } catch (RuntimeException e) {
                hookFailed(AVATAR_SHAPE, "Can't change the profile picture shape", e);
                iAvatarShape = 0;
            }
        }
        float strokeWidth = paint.getStrokeWidth();
        if (z3 && strokeWidth > 0.0f && paint.getStyle() == Paint.Style.STROKE && enabled(THIN_STORY_RINGS)) {
            z2 = true;
        }
        if (z2) {
            paint.setStrokeWidth(THIN_RING * strokeWidth);
        }
        try {
            if (iAvatarShape == 0) {
                canvas.drawArc(rectF, f, f2, z, paint);
                if (z2) {
                    paint.setStrokeWidth(strokeWidth);
                    return;
                }
                return;
            }
            canvas.drawPath(ringPath(rectF, f, f2, iAvatarShape != 1 ? Math.min(avatarCornerPx(), Math.min(rectF.width(), rectF.height()) / 2.0f) : 0.0f), paint);
            if (z2) {
                paint.setStrokeWidth(strokeWidth);
            }
        } catch (Throwable th) {
            if (z2) {
                paint.setStrokeWidth(strokeWidth);
            }
            throw th;
        }
    }

    static Path ringPath(RectF rectF, float f, float f2, float f3) {
        float f4;
        float f5 = f2;
        float f6 = rectF.left;
        float f7 = rectF.top;
        float f8 = rectF.right;
        float f9 = rectF.bottom;
        Path path = new Path();
        path.moveTo(rectF.centerX(), f7);
        path.lineTo(f8 - f3, f7);
        if (f3 > 0.0f) {
            float f10 = f3 * 2.0f;
            path.arcTo(new RectF(f8 - f10, f7, f8, f10 + f7), 270.0f, 90.0f, false);
        }
        path.lineTo(f8, f9 - f3);
        if (f3 > 0.0f) {
            float f11 = f3 * 2.0f;
            path.arcTo(new RectF(f8 - f11, f9 - f11, f8, f9), 0.0f, 90.0f, false);
        }
        path.lineTo(f6 + f3, f9);
        if (f3 > 0.0f) {
            float f12 = f3 * 2.0f;
            path.arcTo(new RectF(f6, f9 - f12, f12 + f6, f9), 90.0f, 90.0f, false);
        }
        path.lineTo(f6, f7 + f3);
        if (f3 > 0.0f) {
            float f13 = f3 * 2.0f;
            path.arcTo(new RectF(f6, f7, f6 + f13, f13 + f7), 180.0f, 90.0f, false);
        }
        path.close();
        if (Math.abs(f2) >= 360.0f) {
            return path;
        }
        if (f5 >= 0.0f) {
            f4 = f;
        } else {
            f4 = f + f5;
            f5 = -f5;
        }
        PathMeasure pathMeasure = new PathMeasure(path, true);
        float length = pathMeasure.getLength();
        float f14 = (((((f4 - 270.0f) % 360.0f) + 360.0f) % 360.0f) / 360.0f) * length;
        float f15 = ((f5 / 360.0f) * length) + f14;
        Path path2 = new Path();
        pathMeasure.getSegment(f14, Math.min(f15, length), path2, true);
        if (f15 > length) {
            pathMeasure.getSegment(0.0f, f15 - length, path2, false);
        }
        return path2;
    }

    public static int videoPassthrough(int i, long j) {
        if (i < 0 || j <= 0 || j > ORIGINAL_VIDEO_MAX_BYTES || !enabled("original_video")) {
            return i;
        }
        return -1;
    }

    public static boolean logReceivedMessages() {
        return wouldUse("message_log") || HiddenWords.wanted();
    }

    public static void incomingMessageId(String str) {
        INCOMING_ID.set(str);
    }

    static String takeIncomingMessageId() {
        String str = INCOMING_ID.get();
        INCOMING_ID.remove();
        return str;
    }

    public static void incomingMessageMedia(Object obj) {
        if (!wouldUse("message_log")) {
            INCOMING_MEDIA.remove();
            return;
        }
        MessageLogAttachment.Found found = MessageLogAttachment.found(obj);
        if (found != null) {
            INCOMING_MEDIA.set(found);
        } else {
            INCOMING_MEDIA.remove();
        }
    }

    static MessageLogAttachment.Found takeIncomingMessageMedia() {
        MessageLogAttachment.Found found = INCOMING_MEDIA.get();
        INCOMING_MEDIA.remove();
        return found;
    }

    public static void recordReceivedMessage(String str, String str2) {
        String strTakeIncomingMessageId = takeIncomingMessageId();
        MessageLogAttachment.Found foundTakeIncomingMessageMedia = takeIncomingMessageMedia();
        HiddenWords.received(str, strTakeIncomingMessageId);
        if (wouldUse("message_log")) {
            MessageLog.record(str, str2, strTakeIncomingMessageId, foundTakeIncomingMessageMedia);
        }
    }

    public static boolean autoReplyWanted() {
        return AutoReply.wanted();
    }

    public static void autoReplyTo(String str, String str2) {
        String strTakeIncomingMessageId = takeIncomingMessageId();
        if (!QuietChats.isQuiet(str2)) {
            AutoReply.received(str, str2, strTakeIncomingMessageId);
        }
    }

    public static Intent systemCamera(Intent intent) throws PackageManager.NameNotFoundException {
        Intent intentCaptureIntent;
        try {
            Context context = appContext;
            return (intent == null || context == null || !wouldUse("system_camera") || (intentCaptureIntent = CameraActivity.captureIntent(context)) == null || !enabled("system_camera")) ? intent : intentCaptureIntent;
        } catch (RuntimeException e) {
            hookFailed("system_camera", "Can't open the phone's camera app", e);
            return intent;
        }
    }

    public static int cameraRequestCode(Intent intent, int i) {
        if (GalleryPicker.isPick(appContext, intent) || CameraActivity.isCapture(appContext, intent)) {
            return 1112;
        }
        return i;
    }

    public static void markChatCamera(Bundle bundle) {
        if (bundle != null) {
            bundle.putBoolean(CHAT_CAMERA_MARK, true);
        }
    }

    public static void markChatCapture(Bundle bundle) {
        if (bundle != null) {
            bundle.putBoolean(CHAT_CAPTURE_MARK, true);
        }
    }

    public static Intent chatCamera(Intent intent) throws PackageManager.NameNotFoundException {
        Intent intentScreenIntent;
        if (intent == null) {
            return null;
        }
        boolean z = false;
        try {
            boolean booleanExtra = intent.getBooleanExtra(CHAT_GALLERY_MARK, false);
            if (intent.getBooleanExtra(CHAT_CAMERA_MARK, false) && intent.getBooleanExtra(CHAT_CAPTURE_MARK, false)) {
                z = true;
            }
            intent.removeExtra(CHAT_GALLERY_MARK);
            intent.removeExtra(CHAT_CAMERA_MARK);
            intent.removeExtra(CHAT_CAPTURE_MARK);
            if (!booleanExtra || (intentScreenIntent = GalleryPicker.screenIntent(appContext)) == null) {
                return !z ? intent : systemCamera(intent);
            }
            return intentScreenIntent;
        } catch (RuntimeException e) {
            hookFailed("system_camera", "Couldn't read the chat camera's launch", e);
            return intent;
        }
    }

    public static Bundle chatGallery() throws PackageManager.NameNotFoundException {
        try {
            Context context = appContext;
            if (context != null && wouldUse("external_gallery") && GalleryPicker.screenIntent(context) != null && enabled("external_gallery")) {
                Bundle bundle = new Bundle();
                bundle.putBoolean(CHAT_GALLERY_MARK, true);
                return bundle;
            }
            return null;
        } catch (RuntimeException e) {
            hookFailed("external_gallery", "Can't open your gallery app", e);
            return null;
        }
    }

    public static File inboundTempFile(String str, String str2, File file) throws IOException {
        try {
            return File.createTempFile(str, str2, file);
        } catch (IOException e) {
            File fileSpareTempFile = GalleryPicker.spareTempFile(appContext, str, str2, file, e);
            if (fileSpareTempFile == null) {
                throw e;
            }
            return fileSpareTempFile;
        }
    }

    public static boolean inboundFolderRefused(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        return !(file.isDirectory() && file.canRead() && file.canWrite()) && enabled("external_gallery");
    }

    public static void externalMediaResult(int i, int i2, Intent intent) throws PackageManager.NameNotFoundException {
        String type;
        if (i != 1112 || i2 != -1 || intent == null) {
            return;
        }
        try {
            if (intent.getType() == null && !intent.getBooleanExtra("app.hushmessenger.gallery_prepared", false)) {
                Uri data = intent.getData();
                Context context = appContext;
                if (data == null || context == null || !"content".equals(data.getScheme()) || !wouldUse("external_gallery") || !enabled("external_gallery") || (type = context.getContentResolver().getType(data)) == null) {
                    return;
                }
                intent.setDataAndType(data, type);
            }
        } catch (RuntimeException e) {
            hookFailed("external_gallery", "Couldn't read what your gallery app picked", e);
        }
    }

    public static boolean galleryItems(Object obj, Intent intent) throws PackageManager.NameNotFoundException {
        try {
            Context context = appContext;
            ClipData clipData = intent == null ? null : intent.getClipData();
            if (context != null && clipData != null && clipData.getItemCount() >= 2 && intent.getBooleanExtra("app.hushmessenger.gallery_items", false) && !picksGoToChat(intent) && enabled("external_gallery")) {
                if (intent.getBooleanExtra("app.hushmessenger.gallery_items_sent", false)) {
                    return true;
                }
                context.startActivity(GalleryPicker.sendIntent(context, obj, clipData));
                intent.putExtra("app.hushmessenger.gallery_items_sent", true);
                return true;
            }
            return false;
        } catch (RuntimeException e) {
            hookFailedPrivately("external_gallery", "Couldn't send everything you picked", e);
            return false;
        }
    }

    private static boolean picksGoToChat(Intent intent) {
        return intent.getBooleanExtra("app.hushmessenger.gallery_prepared", false) && !intent.getBooleanExtra("app.hushmessenger.gallery_one_item", false) && chatTray && wouldUse("gallery_to_chat") && wouldUse("external_gallery");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    public static boolean galleryTray(boolean z) throws PackageManager.NameNotFoundException {
        if (!z) {
            try {
                if ((wouldUse("external_gallery") && enabled("gallery_to_chat")) || wouldUse("paste_photo")) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (RuntimeException e) {
                hookFailedPrivately("gallery_to_chat", "Couldn't add the tray for what you pick", e);
            }
        } else {
            z = true;
        }
        chatTray = z;
        return z;
    }

    public static Intent[] galleryToChat(Intent intent) throws PackageManager.NameNotFoundException {
        if (intent != null) {
            try {
                if (intent.getData() != null && picksGoToChat(intent)) {
                    if (intent.getBooleanExtra("app.hushmessenger.gallery_in_chat", false)) {
                        return new Intent[0];
                    }
                    if (!enabled("gallery_to_chat")) {
                        return null;
                    }
                    Intent[] intentArrChatItems = GalleryPicker.chatItems(intent);
                    intent.putExtra("app.hushmessenger.gallery_in_chat", true);
                    return intentArrChatItems;
                }
            } catch (RuntimeException e) {
                hookFailedPrivately("gallery_to_chat", "Couldn't put what you picked in the chat", e);
                return null;
            }
        }
        return null;
    }

    public static List<Object> galleryChatItem(Intent intent, Object obj) throws PackageManager.NameNotFoundException {
        if (intent != null && obj != null) {
            try {
                if (intent.getBooleanExtra("app.hushmessenger.gallery_one_item", false)) {
                    return Collections.singletonList(obj);
                }
            } catch (RuntimeException e) {
                hookFailedPrivately("gallery_to_chat", "Couldn't put what you picked in the chat", e);
                return null;
            }
        }
        return null;
    }

    public static boolean trustCapturedPhoto(Uri uri) throws PackageManager.NameNotFoundException {
        try {
            Context context = appContext;
            File fileFileFor = context == null ? null : CameraProvider.fileFor(context, uri);
            return fileFileFor != null && fileFileFor.getName().equals(CameraActivity.handedBack) && fileFileFor.isFile();
        } catch (RuntimeException e) {
            hookFailed("system_camera", "Couldn't check the camera photo", e);
            return false;
        }
    }

    public static boolean internalFile(boolean z, Uri uri) {
        return z && !trustCapturedPhoto(uri);
    }

    public static boolean outgoingTyping(boolean z) {
        return (!z || ChatPreviewSize.privatePreview() || enabled("typing")) ? false : true;
    }

    static boolean available(String str) {
        if ("system_camera".equals(str)) {
            Context context = appContext;
            return context == null || CameraActivity.captureIntent(context) != null;
        }
        if ("external_gallery".equals(str) || "gallery_to_chat".equals(str)) {
            Context context2 = appContext;
            return context2 == null || GalleryPicker.screenIntent(context2) != null;
        }
        if ("instant_gallery".equals(str)) {
            Context context3 = appContext;
            return context3 == null || InstantGallery.screenIntent(context3) != null;
        }
        if ("local_chat_search".equals(str)) {
            Context context4 = appContext;
            return context4 == null || LocalSearchActivity.present(context4);
        }
        if ("hide_menu_row".equals(str)) {
            return menuRowCanHide();
        }
        if (HIDE_ICON_SHORTCUTS.equals(str) || HIDE_LOGO_PRESS.equals(str)) {
            return anotherWayIn(str);
        }
        if ("save_voice".equals(str) || "save_voice_menu".equals(str) || "call_recording".equals(str)) {
            return Build.VERSION.SDK_INT >= 29;
        }
        if ("menu_blur".equals(str)) {
            return Build.VERSION.SDK_INT >= 31;
        }
        if ("call_captions".equals(str)) {
            return Build.VERSION.SDK_INT >= 33;
        }
        if (!"bubbles".equals(str)) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        if (!HostScreens.started) {
            HostScreens.initializeLate();
        }
        return !HostScreens.failed && bubbleRoutes;
    }

    public static boolean enableBubbles() {
        return available("bubbles") && enabled("bubbles") && !preferences.getBoolean(BUBBLE_CHAT_HEADS, false);
    }

    public static boolean forceChatHeads() {
        return available("bubbles") && enabled("bubbles") && preferences.getBoolean(BUBBLE_CHAT_HEADS, false);
    }

    public static boolean nativeBubbleRollout(boolean z) {
        return z || enableBubbles();
    }

    static String selectedBubbleMode() {
        if (preferences == null || !preferences.getBoolean("bubbles", false)) {
            return "stock";
        }
        return preferences.getBoolean(BUBBLE_CHAT_HEADS, false) ? "chat_heads" : "native";
    }

    public static boolean allowScreenshot() {
        return enabled("allow_screenshot");
    }

    public static void addScreenshotFlags(Window window, int i) {
        if (allowScreenshot()) {
            i &= -8193;
        }
        window.addFlags(i);
        ViewOnceSave.offer(window);
    }

    public static void setScreenshotFlags(Window window, int i, int i2) {
        if (allowScreenshot()) {
            i &= -8193;
        }
        window.setFlags(i, i2);
        ViewOnceSave.offer(window);
    }

    static final class ReplyMarker {
        final long sentAt;
        final WeakReference<Object> session;
        final WeakReference<Object> thread;

        ReplyMarker(Object obj, Object obj2, long j) {
            this.session = new WeakReference<>(obj);
            this.thread = new WeakReference<>(obj2);
            this.sentAt = j;
        }
    }

    public static boolean hideChatSeen(Object obj, Object obj2) {
        if (ChatPreviewSize.privatePreview()) {
            return true;
        }
        if (!wouldUse("hide_read_receipts")) {
            return false;
        }
        ReplyMarker replyMarker = lastReply;
        if (obj != null && obj2 != null && replyMarker != null && replyMarker.session.get() == obj) {
            Object obj3 = replyMarker.thread.get();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - replyMarker.sentAt;
            if (obj3 != null && jElapsedRealtime >= 0 && jElapsedRealtime < REPLY_READ_MS && obj3.equals(obj2)) {
                return false;
            }
        }
        return enabled("hide_read_receipts");
    }

    public static boolean hideChatSeen(Object obj, Object obj2, Object obj3, String str) throws PackageManager.NameNotFoundException {
        if (MarkReadButton.replaying()) {
            return false;
        }
        if (ChatPreviewSize.privatePreview()) {
            return true;
        }
        if (!hideChatSeen(obj, obj2)) {
            return false;
        }
        try {
            MarkReadButton.hold(obj, obj2, obj3, str);
        } catch (RuntimeException e) {
            hookFailed("mark_read_button", "Can't keep the chat's Seen for Mark as read", e);
        }
        markChatReadLocally(obj2);
        return true;
    }

    public static void reactionSent(Object obj) throws PackageManager.NameNotFoundException {
        if (obj == null || MarkReadButton.replaying() || !enabled("hide_read_receipts")) {
            return;
        }
        try {
            MarkReadButton.reacted(obj);
        } catch (Throwable th) {
            hookFailed("hide_read_receipts", "Can't send Seen for the chat you reacted in", th);
        }
    }

    public static boolean hideDeliveryReceipts() {
        SharedPreferences sharedPreferences;
        return enabled("hide_read_receipts") && (sharedPreferences = preferences) != null && sharedPreferences.getBoolean(HIDE_DELIVERED, false);
    }

    public static boolean availableToOthers(boolean z) throws PackageManager.NameNotFoundException {
        if (!z) {
            return false;
        }
        try {
            return true ^ enabled(APPEAR_OFFLINE);
        } catch (RuntimeException e) {
            hookFailed(APPEAR_OFFLINE, "Can't hold back your active status", e);
            return true;
        }
    }

    static ConcurrentHashMap<String, Long> localReadMarks() {
        ConcurrentHashMap<String, Long> concurrentHashMap = localReadChats;
        if (concurrentHashMap != null) {
            return concurrentHashMap;
        }
        synchronized (LOCAL_READ_LOCK) {
            if (localReadChats != null) {
                return localReadChats;
            }
            ConcurrentHashMap<String, Long> concurrentHashMap2 = new ConcurrentHashMap<>();
            SharedPreferences sharedPreferences = preferences;
            if (sharedPreferences != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (String str : sharedPreferences.getStringSet(LOCAL_READ_CHATS, Collections.emptySet())) {
                    int iLastIndexOf = str.lastIndexOf(58);
                    if (iLastIndexOf > 0) {
                        try {
                            long j = Long.parseLong(str.substring(iLastIndexOf + 1));
                            if (jCurrentTimeMillis - j <= LOCAL_READ_TTL) {
                                concurrentHashMap2.put(str.substring(0, iLastIndexOf), Long.valueOf(j));
                            }
                        } catch (NumberFormatException e) {
                        }
                    }
                }
            }
            localReadChats = concurrentHashMap2;
            return concurrentHashMap2;
        }
    }

    static void markChatReadLocally(Object obj) throws PackageManager.NameNotFoundException {
        if (obj == null) {
            return;
        }
        try {
            if (enabled(LOCAL_READ_KEY)) {
                final String strValueOf = String.valueOf(obj);
                if (strValueOf.isEmpty()) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                ConcurrentHashMap<String, Long> concurrentHashMapLocalReadMarks = localReadMarks();
                Long l = concurrentHashMapLocalReadMarks.get(strValueOf);
                if (l == null || l.longValue() < jCurrentTimeMillis) {
                    concurrentHashMapLocalReadMarks.put(strValueOf, Long.valueOf(jCurrentTimeMillis));
                    synchronized (LOCAL_READ_LOCK) {
                        try {
                            ArrayList<Map.Entry> arrayList = new ArrayList(concurrentHashMapLocalReadMarks.entrySet());
                            Collections.sort(arrayList, new Comparator() { // from class: app.hushmessenger.extension.Settings$$ExternalSyntheticLambda4
                                @Override // java.util.Comparator
                                public final int compare(Object obj2, Object obj3) {
                                    return Settings.lambda$0(strValueOf, (Map.Entry) obj2, (Map.Entry) obj3);
                                }
                            });
                            HashSet hashSet = new HashSet();
                            for (Map.Entry entry : arrayList) {
                                if (hashSet.size() >= 512 || jCurrentTimeMillis - ((Long) entry.getValue()).longValue() > LOCAL_READ_TTL) {
                                    concurrentHashMapLocalReadMarks.remove(entry.getKey(), entry.getValue());
                                } else {
                                    hashSet.add(((String) entry.getKey()) + ":" + String.valueOf(entry.getValue()));
                                }
                            }
                            SharedPreferences sharedPreferences = preferences;
                            if (sharedPreferences != null) {
                                sharedPreferences.edit().putStringSet(LOCAL_READ_CHATS, hashSet).apply();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } catch (RuntimeException e) {
            hookFailed(LOCAL_READ_KEY, "Can't keep a chat read on this phone", e);
        }
    }

    static /* synthetic */ int lambda$0(String str, Map.Entry entry, Map.Entry entry2) {
        if (((String) entry.getKey()).equals(entry2.getKey())) {
            return 0;
        }
        if (str.equals(entry.getKey())) {
            return -1;
        }
        if (str.equals(entry2.getKey())) {
            return 1;
        }
        return Long.compare(((Long) entry2.getValue()).longValue(), ((Long) entry.getValue()).longValue());
    }

    public static boolean chatReadLocally(Object obj, long j) throws PackageManager.NameNotFoundException {
        Long l;
        if (obj != null) {
            try {
                return enabled(LOCAL_READ_KEY) && (l = localReadMarks().get(String.valueOf(obj))) != null && l.longValue() >= j;
            } catch (RuntimeException e) {
                hookFailed(LOCAL_READ_KEY, "Can't tell whether a chat was read on this phone", e);
                return false;
            }
        }
        return false;
    }

    public static void noteMessageSent(Object obj, Object obj2) {
        if (obj != null && obj2 != null && wouldUse("hide_read_receipts")) {
            lastReply = new ReplyMarker(obj, obj2, SystemClock.elapsedRealtime());
        }
    }

    public static boolean keepUnsent() {
        return wouldUse("keep_unsent");
    }

    public static boolean viewStoriesAnonymously() {
        return enabled("anonymous_stories");
    }

    public static boolean holdStorySeen(Object obj, Object obj2, int i) throws PackageManager.NameNotFoundException {
        if (StoryEye.replaying() || !viewStoriesAnonymously()) {
            return false;
        }
        try {
            StoryEye.hold(obj, obj2, i != 0);
        } catch (RuntimeException e) {
            hookFailed("anonymous_stories", "Can't keep the story for the Mark as seen button", e);
        }
        return true;
    }

    public static boolean saveAnyStory() {
        return enabled("save_stories");
    }

    static String storyAccount(Object obj) {
        return obj == null ? "-" : Integer.toHexString(obj.hashCode());
    }

    public static void markStorySeen(Object obj, String str) throws PackageManager.NameNotFoundException {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            if (enabled("anonymous_stories")) {
                String str2 = storyAccount(obj) + ":" + str + ":";
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (SEEN_STORIES_LOCK) {
                    HashSet hashSet = new HashSet();
                    for (String str3 : preferences.getStringSet(SEEN_STORIES, Collections.emptySet())) {
                        if (!str3.startsWith(str2) && !seenStoryExpired(str3, jCurrentTimeMillis)) {
                            hashSet.add(str3);
                        }
                    }
                    hashSet.add(str2 + jCurrentTimeMillis);
                    preferences.edit().putStringSet(SEEN_STORIES, hashSet).apply();
                }
                clearStoryRings(str);
            }
        } catch (RuntimeException e) {
            hookFailed("anonymous_stories", "Can't keep a story marked seen", e);
        }
    }

    public static boolean storyRingSeen(final Object obj, String str) throws PackageManager.NameNotFoundException {
        if (obj == null || str == null || str.isEmpty()) {
            return false;
        }
        try {
            if (!wouldUse("anonymous_stories")) {
                return false;
            }
            if (storyKept(str, System.currentTimeMillis())) {
                return enabled("anonymous_stories");
            }
            synchronized (storyRings) {
                List<WeakReference<Object>> list = storyRings.get(str);
                if (list == null) {
                    Map<String, List<WeakReference<Object>>> map = storyRings;
                    ArrayList arrayList = new ArrayList();
                    map.put(str, arrayList);
                    list = arrayList;
                }
                list.removeIf(new Predicate() { // from class: app.hushmessenger.extension.Settings$$ExternalSyntheticLambda3
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return Settings.lambda$1(obj, (WeakReference) obj2);
                    }
                });
                if (list.size() >= STORY_RING_COPIES) {
                    list.remove(0);
                }
                list.add(new WeakReference<>(obj));
            }
            return false;
        } catch (RuntimeException e) {
            hookFailed("anonymous_stories", "Can't check a story ring", e);
            return false;
        }
    }

    static /* synthetic */ boolean lambda$1(Object obj, WeakReference weakReference) {
        return weakReference.get() == null || weakReference.get() == obj;
    }

    static boolean storyKept(String str, long j) {
        for (String str2 : preferences.getStringSet(SEEN_STORIES, Collections.emptySet())) {
            int iIndexOf = str2.indexOf(58);
            int iLastIndexOf = str2.lastIndexOf(58);
            if (iIndexOf >= 0 && iLastIndexOf > iIndexOf && str2.substring(iIndexOf + 1, iLastIndexOf).equals(str) && !seenStoryExpired(str2, j)) {
                return true;
            }
        }
        return false;
    }

    private static void clearStoryRings(String str) throws PackageManager.NameNotFoundException {
        List<WeakReference<Object>> listRemove;
        synchronized (storyRings) {
            listRemove = storyRings.remove(str);
        }
        if (listRemove == null) {
            return;
        }
        Iterator<WeakReference<Object>> it = listRemove.iterator();
        while (it.hasNext()) {
            Object obj = it.next().get();
            if (obj != null) {
                try {
                    obj.getClass().getMethod(STORY_RING_HELPER, obj.getClass()).invoke(null, obj);
                } catch (ReflectiveOperationException | RuntimeException e) {
                    hookFailed("anonymous_stories", "Can't clear a story ring", e);
                }
            }
        }
    }

    public static void seedSeenStories(Set<String> set, Object obj) throws PackageManager.NameNotFoundException {
        if (set == null) {
            return;
        }
        try {
            if (wouldUse("anonymous_stories")) {
                String str = storyAccount(obj) + ":";
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (String str2 : preferences.getStringSet(SEEN_STORIES, Collections.emptySet())) {
                    int iLastIndexOf = str2.lastIndexOf(58);
                    if (str2.startsWith(str) && iLastIndexOf > str.length() && !seenStoryExpired(str2, jCurrentTimeMillis)) {
                        set.add(str2.substring(str.length(), iLastIndexOf));
                    }
                }
            }
        } catch (RuntimeException e) {
            hookFailed("anonymous_stories", "Can't restore stories marked seen", e);
        }
    }

    static boolean seenStoryExpired(String str, long j) {
        int iLastIndexOf = str.lastIndexOf(58);
        if (iLastIndexOf < 0) {
            return true;
        }
        try {
            return j - Long.parseLong(str.substring(iLastIndexOf + 1)) > SEEN_STORY_TTL;
        } catch (NumberFormatException e) {
            return true;
        }
    }

    static boolean drawerIconHidden() {
        SharedPreferences sharedPreferences = preferences;
        return installed.contains("menu_row") && sharedPreferences != null && sharedPreferences.getBoolean("hide_drawer_icon", false);
    }

    static void noteShortcutUsed() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null || sharedPreferences.getBoolean(SHORTCUT_USED, false)) {
            return;
        }
        sharedPreferences.edit().putBoolean(SHORTCUT_USED, true).apply();
    }

    static boolean logoPressProven(Context context) throws PackageManager.NameNotFoundException {
        SharedPreferences sharedPreferences = preferences;
        String strPatchedBuild = patchedBuild(context);
        return (sharedPreferences == null || strPatchedBuild == null || !strPatchedBuild.equals(sharedPreferences.getString(LOGO_USED, null))) ? false : true;
    }

    static String patchedBuild(Context context) throws PackageManager.NameNotFoundException {
        Long lInstalledAt = installedAt(context);
        if (lInstalledAt == null) {
            return null;
        }
        return String.valueOf(lInstalledAt) + "/v0.31.0";
    }

    static Long installedAt(Context context) throws PackageManager.NameNotFoundException {
        Long l = installedAt;
        if (l != null || context == null) {
            return l;
        }
        try {
            Long lValueOf = Long.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime);
            installedAt = lValueOf;
            return lValueOf;
        } catch (PackageManager.NameNotFoundException | RuntimeException e) {
            return null;
        }
    }

    static boolean menuRowCanHide() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            return false;
        }
        if (logoPressOn() && logoPressProven(appContext)) {
            return true;
        }
        return !sharedPreferences.getBoolean(HIDE_ICON_SHORTCUTS, false) && sharedPreferences.getBoolean(SHORTCUT_USED, false) && HostScreens.controlsShortcutPresent(appContext);
    }

    static boolean menuRowHidden() {
        SharedPreferences sharedPreferences = preferences;
        return sharedPreferences != null && sharedPreferences.getBoolean("hide_menu_row", false) && menuRowCanHide();
    }

    static boolean logoOpensSettings() {
        return installed.contains(LOGO_LONG_PRESS);
    }

    static boolean logoPressOn() {
        SharedPreferences sharedPreferences = preferences;
        return logoOpensSettings() && (sharedPreferences == null || !sharedPreferences.getBoolean(HIDE_LOGO_PRESS, false));
    }

    static boolean drawerIconShown(Context context) {
        if (context == null || drawerIconHidden()) {
            return false;
        }
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context, "app.hushmessenger.extension.SettingsLauncher"), 512);
            return !HostScreens.hosted(context);
        } catch (PackageManager.NameNotFoundException | RuntimeException e) {
            return false;
        }
    }

    static boolean iconShortcutsShown(Context context) {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null || !sharedPreferences.getBoolean(HIDE_ICON_SHORTCUTS, false)) {
            return true;
        }
        return (logoPressOn() || installed.contains("menu_row") || drawerIconShown(context)) ? false : true;
    }

    private static boolean anotherWayIn(String str) {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null || sharedPreferences.getBoolean(str, false)) {
            return true;
        }
        Context context = appContext;
        boolean z = installed.contains("menu_row") && !menuRowHidden();
        if (HIDE_ICON_SHORTCUTS.equals(str)) {
            return logoPressOn() || z || drawerIconShown(context);
        }
        return iconShortcutsShown(context) || z || drawerIconShown(context);
    }

    public static void recordUnsent(String str) {
        SharedPreferences sharedPreferences;
        if (str == null || str.isEmpty() || !wouldUse("keep_unsent") || (sharedPreferences = preferences) == null) {
            return;
        }
        synchronized (KEPT_UNSENT_LOCK) {
            Set<String> stringSet = sharedPreferences.getStringSet(KEPT_UNSENT_KEY, Collections.emptySet());
            if (stringSet.size() > KEPT_UNSENT_LIMIT || !stringSet.contains(str)) {
                String[] strArrSplit = sharedPreferences.getString(KEPT_UNSENT_ORDER_KEY, SHARED_STAMP).split("\n");
                HashSet hashSet = new HashSet(Arrays.asList(strArrSplit));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (String str2 : stringSet) {
                    if (!hashSet.contains(str2)) {
                        linkedHashSet.add(str2);
                    }
                }
                for (String str3 : strArrSplit) {
                    if (stringSet.contains(str3)) {
                        linkedHashSet.add(str3);
                    }
                }
                linkedHashSet.remove(str);
                linkedHashSet.add(str);
                Iterator it = linkedHashSet.iterator();
                for (int size = linkedHashSet.size() - KEPT_UNSENT_LIMIT; size > 0; size--) {
                    it.next();
                    it.remove();
                }
                sharedPreferences.edit().putStringSet(KEPT_UNSENT_KEY, new HashSet(linkedHashSet)).putString(KEPT_UNSENT_ORDER_KEY, String.join("\n", linkedHashSet)).apply();
            }
        }
        activeAt.put("keep_unsent", Long.valueOf(System.currentTimeMillis()));
    }

    public static boolean isKeptUnsent(String str) {
        SharedPreferences sharedPreferences;
        if (str == null || (sharedPreferences = preferences) == null) {
            return false;
        }
        return sharedPreferences.getStringSet(KEPT_UNSENT_KEY, Collections.emptySet()).contains(str);
    }

    public static String labelKeptUnsent(String str, String str2) {
        if (str == null) {
            return str;
        }
        return (wouldUse("keep_unsent") && isKeptUnsent(str2)) ? HiddenWords.mask("[unsent] " + str) : HiddenWords.mask(str);
    }

    public static boolean suppressUnsent(boolean z, String str) {
        if (z && wouldUse("keep_unsent") && isKeptUnsent(str)) {
            return false;
        }
        return z;
    }

    public static boolean watchesUnsentRows() {
        boolean zWouldUse = wouldUse("keep_unsent");
        if (zWouldUse) {
            UnsentWords.warmUp();
        }
        return zWouldUse || HiddenWords.wanted();
    }

    private static String keptWords(String str) {
        if (str == null) {
            return null;
        }
        String str2 = ROW_TEXT.get(str);
        return str2 != null ? str2 : UnsentWords.words(str);
    }

    static String rowStamp(long j, long j2) {
        if (j > 0) {
            return "at:" + j + ":" + j2;
        }
        return null;
    }

    static String lineStamp(long j) {
        if (j > 0) {
            return "at:" + j;
        }
        return null;
    }

    static void rememberStamp(String str, String str2, String str3) {
        if (str == null) {
            return;
        }
        synchronized (STAMP_OWNER) {
            String str4 = STAMP_OWNER.get(str);
            if (str4 == null || str4.equals(str2)) {
                STAMP_OWNER.put(str, str2);
                ROW_TEXT.put(str, str3);
            } else if (!str4.equals(SHARED_STAMP)) {
                STAMP_OWNER.put(str, SHARED_STAMP);
                ROW_TEXT.remove(str);
            }
        }
    }

    public static String labelKeptUnsentRow(String str, String str2, String str3, long j, long j2, int i, int i2) {
        return HiddenWords.mask(keptUnsentRowText(str, str2, str3, j, j2, i, i2));
    }

    private static String keptUnsentRowText(String str, String str2, String str3, long j, long j2, int i, int i2) throws PackageManager.NameNotFoundException {
        try {
            if (!wouldUse("keep_unsent")) {
                return str;
            }
            String str4 = (str3 == null || str3.isEmpty()) ? str2 : str3;
            if (str4 != null && !str4.isEmpty()) {
                boolean z = (str == null || str.isEmpty()) ? false : true;
                String strRowStamp = rowStamp(j, j2);
                if (i == UNSENT_PLACEHOLDER_TYPE && i2 == 1) {
                    String strKeptWords = strRowStamp == null ? null : keptWords(strRowStamp);
                    if (strKeptWords == null && strRowStamp != null) {
                        strRowStamp = lineStamp(j);
                        strKeptWords = keptWords(strRowStamp);
                    }
                    if (strKeptWords == null) {
                        return str;
                    }
                    UnsentWords.keep(strRowStamp, strKeptWords);
                    return "[unsent] " + strKeptWords;
                }
                if (!isKeptUnsent(str3) && !isKeptUnsent(str2)) {
                    if (z) {
                        ROW_TEXT.put(str4, str);
                        rememberStamp(strRowStamp, str4, str);
                    }
                    return str;
                }
                String strKeptWords2 = z ? str : keptWords(str4);
                if (strKeptWords2 == null && str2 != null && !str2.equals(str4)) {
                    strKeptWords2 = keptWords(str2);
                } else {
                    str2 = str4;
                }
                if (strKeptWords2 == null) {
                    return str;
                }
                UnsentWords.keep(str2, strKeptWords2);
                return "[unsent] " + strKeptWords2;
            }
            return str;
        } catch (Throwable th) {
            hookFailedPrivately("keep_unsent", "Can't show an unsent message", th);
            return str;
        }
    }

    public static boolean unsentRecall(String str) throws PackageManager.NameNotFoundException {
        try {
            if (wouldUse("message_log")) {
                MessageLog.markUnsent(str);
            }
            if (str != null && !str.isEmpty() && wouldUse("keep_unsent")) {
                if (!ROW_TEXT.containsKey(str)) {
                    try {
                        ChatNotifications.Line line = ChatNotifications.line(appContext, str);
                        if (line != null && line.text != null && !line.text.isEmpty()) {
                            ROW_TEXT.put(str, line.text);
                            String strLineStamp = lineStamp(line.time);
                            rememberStamp(strLineStamp, str, line.text);
                            UnsentWords.keep(str, line.text);
                            UnsentWords.keep(strLineStamp, line.text);
                        }
                    } catch (RuntimeException e) {
                    }
                }
                recordUnsent(str);
                return true;
            }
            return false;
        } catch (Throwable th) {
            hookFailedPrivately("keep_unsent", "Can't keep an unsent message's notification", th);
            return false;
        }
    }

    public static Typeface systemEmojiTypeface() {
        if (systemEmojiMissing || !enabled("use_system_emoji")) {
            return null;
        }
        Typeface typeface = systemEmoji;
        if (typeface != null) {
            return typeface;
        }
        synchronized (Settings.class) {
            if (systemEmojiMissing) {
                return null;
            }
            if (systemEmoji != null) {
                return systemEmoji;
            }
            try {
                String str = systemEmojiFont;
                Typeface typefaceShapedEmojiTypeface = str == null ? shapedEmojiTypeface() : null;
                if (typefaceShapedEmojiTypeface != null) {
                    systemEmoji = typefaceShapedEmojiTypeface;
                } else {
                    if (str == null) {
                        str = NOTO_EMOJI_FONT;
                    }
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(str);
                    systemEmojiSource = str;
                    systemEmoji = typefaceCreateFromFile;
                }
            } catch (Exception e) {
                systemEmojiMissing = true;
                hookFailed("use_system_emoji", "Can't load the system emoji font", e);
            }
            return systemEmoji;
        }
    }

    static Typeface shapedEmojiTypeface() {
        Typeface typefaceBuild;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        try {
            PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) EMOJI_PROBE, 0, EMOJI_PROBE.length(), 0, EMOJI_PROBE.length(), 0.0f, 0.0f, false, new Paint());
            if (positionedGlyphsShapeTextRun.glyphCount() != 0 && positionedGlyphsShapeTextRun.getGlyphId(0) != 0) {
                Font font = positionedGlyphsShapeTextRun.getFont(0);
                systemEmojiShaped = font;
                File file = font.getFile();
                if (file != null && file.canRead()) {
                    typefaceBuild = Typeface.createFromFile(file);
                } else {
                    typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(font).build()).setSystemFallback("sans-serif").build();
                }
                systemEmojiSource = file != null ? file.getPath() : "shaped emoji font";
                return typefaceBuild;
            }
            return null;
        } catch (RuntimeException e) {
            Log.w("MessengerLM", "Can't find the phone's emoji font, using /system/fonts/NotoColorEmoji.ttf", e);
            return null;
        }
    }

    public static void messengerEmojiFont(File file) {
        String str;
        messengerEmojiFile = file;
        if (file == null) {
            str = "null";
        } else {
            str = file.getName() + " " + file.length() + " bytes";
        }
        logEmoji("Messenger emoji font " + str);
        SharedPreferences sharedPreferences = preferences;
        if (file != null && sharedPreferences != null && !file.getPath().equals(sharedPreferences.getString(EMOJI_FONT_PATH, null))) {
            sharedPreferences.edit().putString(EMOJI_FONT_PATH, file.getPath()).apply();
        }
    }

    static File rememberedEmojiFont() {
        SharedPreferences sharedPreferences = preferences;
        String string = sharedPreferences == null ? null : sharedPreferences.getString(EMOJI_FONT_PATH, null);
        File file = string == null ? null : new File(string);
        if (file == null || !file.isFile()) {
            return null;
        }
        return file;
    }

    static void logEmoji(String str) {
        if (str.equals(lastEmojiLog)) {
            return;
        }
        lastEmojiLog = str;
        Log.i("MessengerLM", "use_system_emoji: " + str);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:15:0x001d, B:17:0x0025, B:19:0x0029, B:29:0x0053, B:31:0x0057, B:33:0x0084, B:35:0x008b, B:36:0x008d, B:38:0x0091, B:39:0x0093, B:32:0x006e, B:21:0x002e, B:23:0x0036, B:24:0x0039, B:25:0x0043, B:28:0x004b), top: B:49:0x001d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006e A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:15:0x001d, B:17:0x0025, B:19:0x0029, B:29:0x0053, B:31:0x0057, B:33:0x0084, B:35:0x008b, B:36:0x008d, B:38:0x0091, B:39:0x0093, B:32:0x006e, B:21:0x002e, B:23:0x0036, B:24:0x0039, B:25:0x0043, B:28:0x004b), top: B:49:0x001d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:15:0x001d, B:17:0x0025, B:19:0x0029, B:29:0x0053, B:31:0x0057, B:33:0x0084, B:35:0x008b, B:36:0x008d, B:38:0x0091, B:39:0x0093, B:32:0x006e, B:21:0x002e, B:23:0x0036, B:24:0x0039, B:25:0x0043, B:28:0x004b), top: B:49:0x001d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:15:0x001d, B:17:0x0025, B:19:0x0029, B:29:0x0053, B:31:0x0057, B:33:0x0084, B:35:0x008b, B:36:0x008d, B:38:0x0091, B:39:0x0093, B:32:0x006e, B:21:0x002e, B:23:0x0036, B:24:0x0039, B:25:0x0043, B:28:0x004b), top: B:49:0x001d, inners: #1 }] */
    public static Typeface systemEmojiTypeface(Typeface typeface) {
        String str;
        String str2;
        Typeface typefaceSystemEmojiTypeface = systemEmojiTypeface();
        if (typefaceSystemEmojiTypeface == null) {
            return typeface;
        }
        File fileRememberedEmojiFont = messengerEmojiFile;
        if (fileRememberedEmojiFont == null) {
            fileRememberedEmojiFont = rememberedEmojiFont();
        }
        if (fileRememberedEmojiFont == null || Build.VERSION.SDK_INT < 29) {
            if (fileRememberedEmojiFont == null) {
                str = "no Messenger font file yet";
            } else {
                str = "Android " + Build.VERSION.SDK_INT;
            }
            logEmoji("phone emoji only (" + str + "), source " + systemEmojiSource);
            likeWithoutFont = true;
            return typefaceSystemEmojiTypeface;
        }
        synchronized (Settings.class) {
            if (!fileRememberedEmojiFont.equals(mergedEmojiFile) || (mergedEmoji == null && mergeTries < 3)) {
                if (!fileRememberedEmojiFont.equals(mergedEmojiFile)) {
                    mergeTries = 0;
                }
                mergeTries++;
                mergedEmojiFile = fileRememberedEmojiFont;
                mergedEmoji = null;
                try {
                    mergedEmoji = withMessengerFallback(fileRememberedEmojiFont);
                } catch (Exception e) {
                    hookFailedPrivately("use_system_emoji", "Can't add Messenger's emoji font behind the phone's", e);
                }
                if (mergedEmoji != null) {
                    str2 = "phone emoji with Messenger's font behind it, source " + systemEmojiSource;
                } else {
                    str2 = "phone emoji only (merge failed), source " + systemEmojiSource;
                }
                logEmoji(str2);
                if (mergedEmoji == null) {
                    likeWithoutFont = true;
                }
                if (mergedEmoji != null) {
                    typefaceSystemEmojiTypeface = mergedEmoji;
                }
            } else {
                if (mergedEmoji != null) {
                    str2 = "phone emoji with Messenger's font behind it, source " + systemEmojiSource;
                } else {
                    str2 = "phone emoji only (merge failed), source " + systemEmojiSource;
                }
                logEmoji(str2);
                if (mergedEmoji == null) {
                    likeWithoutFont = true;
                }
                if (mergedEmoji != null) {
                    typefaceSystemEmojiTypeface = mergedEmoji;
                }
            }
            throw th;
        }
        return typefaceSystemEmojiTypeface;
    }

    public static CharSequence chatListSnippet(CharSequence charSequence) throws PackageManager.NameNotFoundException {
        if (charSequence != null) {
            try {
                if (TextUtils.indexOf(charSequence, LIKE) >= 0 && wouldUse("use_system_emoji") && !likeDrawn()) {
                    CharSequence charSequenceWithThumbsUp = withThumbsUp(charSequence);
                    if (charSequenceWithThumbsUp != charSequence) {
                        enabled("use_system_emoji");
                    }
                    return charSequenceWithThumbsUp;
                }
            } catch (RuntimeException e) {
                hookFailedPrivately("use_system_emoji", "Can't show the Like in the chat list", e);
                return charSequence;
            }
        }
        return charSequence;
    }

    static boolean likeDrawn() {
        if (likeWithoutFont) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 || systemEmojiMissing) {
            return (messengerEmojiFile == null && rememberedEmojiFont() == null) ? false : true;
        }
        return false;
    }

    static CharSequence withThumbsUp(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return ((String) charSequence).replace(LIKE, THUMBS_UP);
        }
        Class<?> cls = charSequence.getClass();
        if (cls != SpannableStringBuilder.class && cls != SpannableString.class && cls != SpannedString.class) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (int iIndexOf = TextUtils.indexOf(spannableStringBuilder, LIKE); iIndexOf >= 0; iIndexOf = TextUtils.indexOf(spannableStringBuilder, LIKE, iIndexOf + THUMBS_UP.length())) {
            spannableStringBuilder.replace(iIndexOf, LIKE.length() + iIndexOf, (CharSequence) THUMBS_UP);
        }
        if (cls == SpannableString.class) {
            return new SpannableString(spannableStringBuilder);
        }
        return cls == SpannedString.class ? new SpannedString(spannableStringBuilder) : spannableStringBuilder;
    }

    static Typeface withMessengerFallback(File file) throws IOException {
        Font fontBuild;
        if (systemEmojiShaped instanceof Font) {
            fontBuild = (Font) systemEmojiShaped;
        } else {
            fontBuild = new Font.Builder(new File(systemEmojiSource)).build();
        }
        return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).addCustomFallback(new FontFamily.Builder(new Font.Builder(file).build()).build()).setSystemFallback("sans-serif").build();
    }

    static boolean customFontOn() {
        boolean zBooleanValue;
        Boolean bool = customFont;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!HostScreens.started) {
            HostScreens.initializeLate();
        }
        if (preferences == null && !HostScreens.failed) {
            return false;
        }
        synchronized (CUSTOM_FONT) {
            if (customFont == null) {
                customFont = Boolean.valueOf(wouldUse("custom_font"));
            }
            zBooleanValue = customFont.booleanValue();
        }
        return zBooleanValue;
    }

    private static Typeface fontUsed(Typeface typeface, Typeface typeface2) {
        if (typeface2 != typeface) {
            activeAt.put("custom_font", Long.valueOf(System.currentTimeMillis()));
        }
        return typeface2;
    }

    public static Typeface customFontLayout(Typeface typeface) throws PackageManager.NameNotFoundException {
        try {
            return customFontOn() ? fontUsed(typeface, OwnFont.replacePhoneFont(typeface)) : typeface;
        } catch (LinkageError | RuntimeException e) {
            hookFailed("custom_font", "Can't change a text layout's font", e);
            return typeface;
        }
    }

    public static Typeface customFontRepository(Typeface typeface, Object obj, int i) throws PackageManager.NameNotFoundException {
        try {
            if (customFontOn()) {
                return fontUsed(typeface, OwnFont.replace(typeface, obj instanceof Enum ? ((Enum) obj).name() : null, i));
            }
            return typeface;
        } catch (LinkageError | RuntimeException e) {
            hookFailed("custom_font", "Can't change Messenger's font", e);
            return typeface;
        }
    }

    public static Typeface customFontRoboto(Typeface typeface) throws PackageManager.NameNotFoundException {
        if (typeface == null) {
            return null;
        }
        try {
            return customFontOn() ? fontUsed(typeface, OwnFont.replacePhoneFont(typeface)) : typeface;
        } catch (LinkageError | RuntimeException e) {
            hookFailed("custom_font", "Can't change the Roboto font", e);
            return typeface;
        }
    }

    public static Typeface customFontByName(Typeface typeface, String str) throws PackageManager.NameNotFoundException {
        if (typeface == null) {
            return null;
        }
        try {
            if (customFontOn()) {
                return fontUsed(typeface, OwnFont.isPhoneSans(str) || OwnFont.isPhoneTypeface(typeface) ? OwnFont.pickedInstead(typeface) : typeface);
            }
            return typeface;
        } catch (LinkageError | RuntimeException e) {
            hookFailed("custom_font", "Can't change a font picked by name", e);
            return typeface;
        }
    }

    public static void customFontInput(TextView textView, Typeface typeface, int i) throws PackageManager.NameNotFoundException {
        try {
            if (customFontOn()) {
                typeface = fontUsed(typeface, OwnFont.replacePhoneFont(typeface));
            }
        } catch (LinkageError | RuntimeException e) {
            hookFailed("custom_font", "Can't change a text input's font", e);
        }
        textView.setTypeface(typeface, i);
    }

    public static List<?> filterJoinedCommunityInboxRows(List<?> list, final Object obj, final Object obj2) {
        return filterJoinedCommunityInboxRows(list, new BooleanSupplier() { // from class: app.hushmessenger.extension.Settings$$ExternalSyntheticLambda5
            @Override // java.util.function.BooleanSupplier
            public final boolean getAsBoolean() {
                return Settings.lambda$2(obj2, obj);
            }
        }, (Predicate<Object>) new Predicate() { // from class: app.hushmessenger.extension.Settings$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj3) {
                return HostScreens.isJoinedCommunityRow(obj3);
            }
        });
    }

    static /* synthetic */ boolean lambda$2(Object obj, Object obj2) {
        return isAllChatsFilter(obj) && HostScreens.isMainInboxScope(obj2, obj);
    }

    static boolean isAllChatsFilter(Object obj) {
        return (obj instanceof Enum) && "ALL".equals(((Enum) obj).name());
    }

    static List<?> filterJoinedCommunityInboxRows(List<?> list, BooleanSupplier booleanSupplier, Predicate<Object> predicate) throws PackageManager.NameNotFoundException {
        if (list == null || list.isEmpty() || !enabled("community_inbox")) {
            return list;
        }
        try {
            if (!booleanSupplier.getAsBoolean()) {
                return list;
            }
            ArrayList arrayList = null;
            for (int i = 0; i < list.size(); i++) {
                Object obj = list.get(i);
                boolean z = obj != null && predicate.test(obj);
                if (z && arrayList == null) {
                    arrayList = new ArrayList(list.subList(0, i));
                }
                if (!z && arrayList != null) {
                    arrayList.add(obj);
                }
            }
            if (arrayList == null) {
                return list;
            }
            list = Collections.unmodifiableList(arrayList);
            return list;
        } catch (LinkageError | RuntimeException e) {
            hookFailedPrivately("community_inbox", "Can't filter joined community chats", e);
            return list;
        }
    }

    public static void removeAvatarTabs(Iterable<?> iterable) throws PackageManager.NameNotFoundException {
        if (!(iterable instanceof Collection) || !enabled("avatar_stickers")) {
            return;
        }
        try {
            ((Collection) iterable).removeIf(new Predicate() { // from class: app.hushmessenger.extension.Settings$$ExternalSyntheticLambda2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Settings.opensAvatarTab(obj);
                }
            });
        } catch (LinkageError | RuntimeException e) {
            hookFailed("avatar_stickers", "Can't filter the sticker keyboard tabs", e);
        }
    }

    static boolean opensAvatarTab(Object obj) {
        return holdsAvatarEvent(obj, 2);
    }

    private static boolean holdsAvatarEvent(Object obj, int i) {
        if (obj == null || i == 0) {
            return false;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) && !field.getType().isPrimitive()) {
                    try {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            if (AVATAR_TAB_EVENT.equals(obj2.getClass().getName())) {
                                return true;
                            }
                            if (obj2.getClass().getName().startsWith("X.") && holdsAvatarEvent(obj2, i - 1)) {
                                return true;
                            }
                        }
                    } catch (ReflectiveOperationException e) {
                    } catch (RuntimeException e2) {
                    }
                }
            }
            return false;
        } catch (LinkageError e3) {
            return false;
        }
    }

    public static boolean preferExternalBrowser(boolean z, Uri uri) {
        if (uri == null || !enabled("external_browser")) {
            return z;
        }
        String scheme = uri.getScheme();
        return "http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme) || z;
    }

    public static Object legacyDrawerSection(Context context) {
        return null;
    }

    public static Object autoReplyPictureMessages(Context context, String str, Uri uri) {
        return null;
    }

    public static Object autoReplySendMessage(Object obj) {
        return null;
    }

    public static boolean autoReplyPictures() {
        return false;
    }

    public static synchronized Object cachedLegacyDrawerKey(Object obj) {
        if (obj == null) {
            return null;
        }
        if (legacyDrawerKey == null) {
            legacyDrawerKey = obj;
        }
        return legacyDrawerKey.getClass() == obj.getClass() ? legacyDrawerKey : null;
    }

    public static List addLegacyDrawerEntry(Object obj, List list) throws PackageManager.NameNotFoundException {
        Context context;
        Object objLegacyDrawerSection;
        if (obj == null || list == null) {
            return list;
        }
        try {
            if (menuRowHidden()) {
                return list;
            }
            boolean z = false;
            Method method = obj.getClass().getMethod("getContext", new Class[0]);
            method.setAccessible(true);
            Object objInvoke = method.invoke(obj, new Object[0]);
            if (!(objInvoke instanceof Context) || (objLegacyDrawerSection = legacyDrawerSection((context = (Context) objInvoke))) == null) {
                return list;
            }
            Class<?> cls = objLegacyDrawerSection.getClass();
            Field declaredField = cls.getDeclaredField("A06");
            if (declaredField.getType() != List.class) {
                throw new IllegalArgumentException("Drawer rows changed");
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(objLegacyDrawerSection);
            if (!(obj2 instanceof List) || ((List) obj2).size() != 1) {
                throw new IllegalArgumentException("Drawer factory rows changed");
            }
            Object obj3 = ((List) obj2).get(0);
            if (obj3 == null) {
                throw new IllegalArgumentException("Drawer factory row missing");
            }
            Class<?> cls2 = obj3.getClass();
            Field declaredField2 = cls2.getDeclaredField("A06");
            Field declaredField3 = cls2.getDeclaredField("A00");
            Field declaredField4 = cls2.getDeclaredField("A03");
            Field declaredField5 = cls2.getDeclaredField("A04");
            if (declaredField2.getType() != String.class || declaredField3.getType() != Context.class || !declaredField4.getType().getName().endsWith("DrawerFolderKey") || !declaredField5.getType().getName().endsWith("HeterogeneousMap")) {
                throw new IllegalArgumentException("Drawer row fields changed");
            }
            declaredField2.setAccessible(true);
            declaredField3.setAccessible(true);
            declaredField4.setAccessible(true);
            declaredField5.setAccessible(true);
            Object obj4 = declaredField4.get(obj3);
            Object obj5 = declaredField2.get(obj3);
            if ((!"MessengerLM".equals(obj5) && !"MessengerLM Studio".equals(obj5)) || declaredField3.get(obj3) != context || obj4 == null || !obj4.getClass().getName().endsWith("SettingsFolderKey") || !declaredField4.getType().isInstance(obj4) || declaredField5.get(obj3) == null || !declaredField5.getType().isInstance(declaredField5.get(obj3))) {
                throw new IllegalArgumentException("Drawer factory values changed");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next == null || next.getClass() != cls) {
                    throw new IllegalArgumentException("Drawer section changed");
                }
                Object obj6 = declaredField.get(next);
                if (!(obj6 instanceof List)) {
                    throw new IllegalArgumentException("Drawer rows missing");
                }
                for (Object obj7 : (List) obj6) {
                    if (obj7 == null || obj7.getClass() != cls2) {
                        throw new IllegalArgumentException("Drawer row changed");
                    }
                    Object obj8 = declaredField4.get(obj7);
                    it = it;
                    Object obj9 = declaredField5.get(obj7);
                    Object obj10 = declaredField2.get(obj7);
                    if (obj8 != null) {
                        declaredField2 = declaredField2;
                        if (declaredField4.getType().isInstance(obj8) && obj10 != null && (obj10 instanceof String) && (obj9 == null || declaredField5.getType().isInstance(obj9))) {
                            if ("MessengerLM Studio".equals(obj10) && obj8.getClass() == obj4.getClass()) {
                                z = true;
                            }
                        }
                    }
                    throw new IllegalArgumentException("Drawer row values changed");
                }
            }
            if (z) {
                return list;
            }
            declaredField2.set(obj3, "MessengerLM Studio");
            ArrayList arrayList = new ArrayList(list);
            arrayList.add(objLegacyDrawerSection);
            return arrayList;
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
            hookFailedPrivately("menu_row", "Legacy drawer entry unavailable", e);
            return list;
        }
    }

    public static void addMenuSettingsEntry(ArrayList arrayList) throws PackageManager.NameNotFoundException {
        Object objMenuRowCopy;
        Object objMenuRowCopy2;
        try {
            boolean z = !menuRowHidden();
            Context context = appContext;
            String strLogOutLabel = null;
            String strLabel = (!MessageLogButton.inMenu() || context == null) ? null : MessageLogButton.label(context);
            if (context != null && MenuRows.logOutInMenu()) {
                strLogOutLabel = MenuRows.logOutLabel(context);
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                MenuRows.remember(arrayList);
                MenuRows.hide(arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                if (!z && strLabel == null && strLogOutLabel == null) {
                    return;
                }
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size() && i < 0; i2++) {
                    if (holdsSettingsKey(arrayList.get(i2))) {
                        i = i2;
                    }
                }
                if (i < 0) {
                    return;
                }
                Object obj = arrayList.get(i);
                if (z) {
                    Object objMenuRowCopy3 = menuRowCopy(obj, "MessengerLM Studio");
                    if (objMenuRowCopy3 == null) {
                        return;
                    }
                    i++;
                    arrayList.add(i, objMenuRowCopy3);
                }
                if (strLabel != null && (objMenuRowCopy2 = menuRowCopy(obj, strLabel)) != null) {
                    i++;
                    arrayList.add(i, objMenuRowCopy2);
                }
                if (strLogOutLabel == null || (objMenuRowCopy = menuRowCopy(obj, strLogOutLabel)) == null) {
                    return;
                }
                arrayList.add(i + 1, objMenuRowCopy);
            }
        } catch (Exception | LinkageError e) {
            hookFailed("menu_row", "addMenuSettingsEntry failed", e);
        }
    }

    private static Object menuRowCopy(Object obj, String str) throws PackageManager.NameNotFoundException, ReflectiveOperationException {
        Object obj2;
        Object objShallowClone = shallowClone(obj);
        Object obj3 = null;
        if (objShallowClone == null) {
            return null;
        }
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        int length = declaredFields.length;
        Field field = null;
        int i = 0;
        while (i < length) {
            Field field2 = declaredFields[i];
            if (Modifier.isStatic(field2.getModifiers())) {
                obj2 = obj3;
            } else {
                field2.setAccessible(true);
                if (field2.getType() == String.class) {
                    if (field != null) {
                        return obj3;
                    }
                    obj2 = obj3;
                    field = field2;
                } else if (field2.getType() == Integer.class) {
                    field2.set(objShallowClone, obj3);
                    obj2 = obj3;
                } else if (field2.getType().getName().endsWith("HeterogeneousMap")) {
                    Object obj4 = field2.get(obj);
                    if (obj4 == null) {
                        obj2 = obj3;
                    } else {
                        Object objShallowClone2 = shallowClone(obj4);
                        if (objShallowClone2 == null) {
                            return obj3;
                        }
                        Field[] declaredFields2 = objShallowClone2.getClass().getDeclaredFields();
                        int length2 = declaredFields2.length;
                        int i2 = 0;
                        while (i2 < length2) {
                            Field field3 = declaredFields2[i2];
                            if (!Modifier.isStatic(field3.getModifiers()) && field3.getType() == Map.class) {
                                field3.setAccessible(true);
                                field3.set(objShallowClone2, new HashMap());
                            }
                            i2++;
                            obj3 = null;
                        }
                        field2.set(objShallowClone, objShallowClone2);
                        obj2 = obj3;
                    }
                } else if (!field2.getType().getName().endsWith("DrawerFolderKey")) {
                    obj2 = null;
                } else {
                    Object obj5 = field2.get(obj);
                    Object objShallowClone3 = obj5 == null ? null : shallowClone(obj5);
                    if (objShallowClone3 == null) {
                        return null;
                    }
                    obj2 = null;
                    field2.set(objShallowClone, objShallowClone3);
                }
            }
            i++;
            obj3 = obj2;
        }
        if (field == null) {
            return obj3;
        }
        field.set(objShallowClone, str);
        return objShallowClone;
    }

    private static void logOutFromMenu(Context context) {
        if (LogOut.start(context, HostScreens.logoutRoute())) {
            return;
        }
        Toast.makeText(context, new SettingsText(context).get("log_out_failed", new Object[0]), 1).show();
    }

    private static boolean holdsSettingsKey(Object obj) throws IllegalAccessException {
        if (obj == null) {
            return false;
        }
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (obj2 != null && obj2.getClass().getName().endsWith("SettingsFolderKey")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static Object drawerFolderClicked(Object obj) throws PackageManager.NameNotFoundException {
        Context context;
        if (obj == null) {
            return null;
        }
        boolean z = false;
        try {
            ArrayList arrayList = new ArrayList();
            context = null;
            boolean z2 = false;
            for (Field field : obj.getClass().getDeclaredFields()) {
                try {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 instanceof Context) {
                            context = (Context) obj2;
                        } else if (obj2 instanceof String) {
                            arrayList.add((String) obj2);
                        } else if (obj2 != null && obj2.getClass().getName().endsWith("SettingsFolderKey")) {
                            z2 = true;
                        }
                    }
                } catch (LinkageError e) {
                    e = e;
                    hookFailedPrivately("menu_row", "Opening the drawer entry failed", e);
                    if (z) {
                        try {
                            showOpenFailed(context);
                        } catch (LinkageError | RuntimeException e2) {
                            hookFailedPrivately("menu_row", "Drawer entry feedback unavailable", e2);
                        }
                    }
                    if (z) {
                        return null;
                    }
                    return obj;
                } catch (ReflectiveOperationException e3) {
                    e = e3;
                    hookFailedPrivately("menu_row", "Opening the drawer entry failed", e);
                    if (z) {
                        showOpenFailed(context);
                    }
                    if (z) {
                        return null;
                    }
                    return obj;
                } catch (RuntimeException e4) {
                    e = e4;
                    hookFailedPrivately("menu_row", "Opening the drawer entry failed", e);
                    if (z) {
                        showOpenFailed(context);
                    }
                    if (z) {
                        return null;
                    }
                    return obj;
                }
            }
            if (!z2 || context == null) {
                return obj;
            }
            boolean zContains = arrayList.contains("MessengerLM Studio");
            boolean z3 = !zContains && MenuRows.logOutInMenu() && arrayList.contains(MenuRows.logOutLabel(context));
            if (!zContains && !z3 && !arrayList.contains(MessageLogButton.label(context))) {
                return obj;
            }
            try {
                if (zContains) {
                    HostScreens.open(context, "settings");
                } else if (z3) {
                    logOutFromMenu(context);
                } else {
                    MessageLogButton.open(context);
                }
                return null;
            } catch (LinkageError e5) {
                e = e5;
                z = true;
                hookFailedPrivately("menu_row", "Opening the drawer entry failed", e);
                if (z) {
                    showOpenFailed(context);
                }
                if (z) {
                    return null;
                }
                return obj;
            } catch (ReflectiveOperationException e6) {
                e = e6;
                z = true;
                hookFailedPrivately("menu_row", "Opening the drawer entry failed", e);
                if (z) {
                    showOpenFailed(context);
                }
                if (z) {
                    return null;
                }
                return obj;
            } catch (RuntimeException e7) {
                e = e7;
                z = true;
                hookFailedPrivately("menu_row", "Opening the drawer entry failed", e);
                if (z) {
                    showOpenFailed(context);
                }
                if (z) {
                    return null;
                }
                return obj;
            }
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e8) {
            e = e8;
            context = null;
        }
    }

    public static List addMenuDrawerEntry(List list) throws PackageManager.NameNotFoundException {
        if (list != null) {
            try {
                if (list.size() >= 2 && !menuRowHidden()) {
                    for (Object obj : list) {
                        try {
                            Field declaredField = obj.getClass().getDeclaredField("A05");
                            declaredField.setAccessible(true);
                            if ("MessengerLM Studio".equals(declaredField.get(obj))) {
                                return list;
                            }
                        } catch (NoSuchFieldException e) {
                        }
                    }
                    Object objShallowClone = shallowClone(list.get(0));
                    if (objShallowClone == null) {
                        return list;
                    }
                    Field declaredField2 = objShallowClone.getClass().getDeclaredField("A05");
                    if (declaredField2.getType() != String.class) {
                        return list;
                    }
                    declaredField2.setAccessible(true);
                    declaredField2.set(objShallowClone, "MessengerLM Studio");
                    try {
                        Field declaredField3 = objShallowClone.getClass().getDeclaredField("A03");
                        declaredField3.setAccessible(true);
                        declaredField3.set(objShallowClone, null);
                    } catch (NoSuchFieldException e2) {
                    }
                    ArrayList arrayList = new ArrayList(list);
                    arrayList.add(objShallowClone);
                    return arrayList;
                }
            } catch (Exception | LinkageError e3) {
                hookFailed("menu_row", "addMenuDrawerEntry failed", e3);
                return list;
            }
        }
        return list;
    }

    public static void handleMenuItemBound(Object obj) throws PackageManager.NameNotFoundException {
        Field declaredField;
        if (obj == null) {
            return;
        }
        try {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("A06");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(obj);
                if ((obj2 instanceof TextView) && MenuRowClick.ours((TextView) obj2) != null) {
                    Class<?> superclass = obj.getClass();
                    while (true) {
                        if (superclass == null) {
                            declaredField = null;
                            break;
                        } else {
                            try {
                                declaredField = superclass.getDeclaredField("A0I");
                                break;
                            } catch (NoSuchFieldException e) {
                                superclass = superclass.getSuperclass();
                            }
                        }
                    }
                    if (declaredField == null) {
                        return;
                    }
                    declaredField.setAccessible(true);
                    View view = (View) declaredField.get(obj);
                    if (view == null) {
                        return;
                    }
                    View.OnClickListener onClickListenerClickListenerOf = clickListenerOf(view);
                    if (onClickListenerClickListenerOf instanceof MenuRowClick) {
                        return;
                    }
                    view.setOnClickListener(new MenuRowClick(onClickListenerClickListenerOf, (TextView) obj2));
                }
            } catch (NoSuchFieldException e2) {
            }
        } catch (Exception | LinkageError e3) {
            hookFailed("menu_row", "handleMenuItemBound failed", e3);
        }
    }

    static final class MenuRowClick implements View.OnClickListener {
        private final TextView label;
        final View.OnClickListener stock;

        MenuRowClick(View.OnClickListener onClickListener, TextView textView) {
            this.stock = onClickListener;
            this.label = textView;
        }

        static String ours(TextView textView) {
            CharSequence text = textView.getText();
            String string = text != null ? text.toString() : null;
            if ("MessengerLM Studio".equals(string)) {
                return "settings";
            }
            if (string == null || !string.equals(MessageLogButton.label(textView.getContext()))) {
                return null;
            }
            return "message_log";
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws PackageManager.NameNotFoundException {
            String strOurs = ours(this.label);
            if ("settings".equals(strOurs)) {
                try {
                    HostScreens.open(view.getContext(), "settings");
                    return;
                } catch (RuntimeException e) {
                    Settings.hookFailed("menu_row", "Opening settings failed", e);
                    return;
                }
            }
            if (strOurs != null) {
                MessageLogButton.open(view.getContext());
            } else if (this.stock != null) {
                this.stock.onClick(view);
            }
        }
    }

    public static void logoLongPressed(Context context) throws PackageManager.NameNotFoundException {
        SharedPreferences sharedPreferences = preferences;
        if (context != null) {
            if (sharedPreferences != null && sharedPreferences.getBoolean(HIDE_LOGO_PRESS, false)) {
                return;
            }
            try {
                if (HostScreens.openStudio(context)) {
                    String strPatchedBuild = patchedBuild(context);
                    if (sharedPreferences == null || strPatchedBuild == null || logoPressProven(context)) {
                        return;
                    }
                    sharedPreferences.edit().putString(LOGO_USED, strPatchedBuild).apply();
                }
            } catch (LinkageError | RuntimeException e) {
                hookFailed("menu_row", "Opening settings from a tab title failed", e);
                try {
                    showOpenFailed(context);
                } catch (LinkageError | RuntimeException e2) {
                    hookFailedPrivately("menu_row", "Tab title feedback unavailable", e2);
                }
            }
        }
    }

    private static void showOpenFailed(Context context) {
        SettingsText settingsText = new SettingsText(context);
        Toast.makeText(context, settingsText.get("settings_open_failed", new Object[0]), 0).show();
        if (iconShortcutsShown(context)) {
            Toast.makeText(context, settingsText.get("settings_open_instead", new Object[0]), 1).show();
        }
    }

    private static View.OnClickListener clickListenerOf(View view) throws PackageManager.NameNotFoundException {
        try {
            Field declaredField = View.class.getDeclaredField("mListenerInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(view);
            if (obj == null) {
                return null;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("mOnClickListener");
            declaredField2.setAccessible(true);
            return (View.OnClickListener) declaredField2.get(obj);
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
            if (MENU_LISTENER_LOGGED.compareAndSet(false, true)) {
                hookFailedPrivately("menu_row", "The menu row's own listener couldn't be read", e);
            }
            return null;
        }
    }

    private static Object shallowClone(Object obj) throws PackageManager.NameNotFoundException {
        try {
            if (allocateMethod == null) {
                Class<?> cls = Class.forName("sun.misc.Unsafe");
                Field declaredField = cls.getDeclaredField("theUnsafe");
                declaredField.setAccessible(true);
                unsafeInstance = declaredField.get(null);
                allocateMethod = cls.getMethod("allocateInstance", Class.class);
            }
            Object objInvoke = allocateMethod.invoke(unsafeInstance, obj.getClass());
            for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        field.set(objInvoke, field.get(obj));
                    }
                }
            }
            return objInvoke;
        } catch (Exception | LinkageError e) {
            hookFailed("menu_row", "shallowClone failed", e);
            return null;
        }
    }

    public static boolean recoveryCodeRow() {
        return enabled("recovery_code_row");
    }

    public static boolean longerNotes() {
        return enabled("longer_notes");
    }

    private Settings() {
    }
}
