package app.hushmessenger.extension;

import X.1CW;
import X.21c;
import X.225;
import X.22I;
import X.22b;
import X.22d;
import X.22m;
import X.22n;
import X.2Pc;
import X.2mn;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class HostScreens {
    static final String CONTROLS_SHORTCUT = "hushmessenger_dynamic_controls";
    static final String EXTRA = "app.hushmessenger.screen";
    static final String RESTART = "restart";
    static final String RESTART_SHORTCUT = "hushmessenger_dynamic_restart";
    static final String SCREEN_HOST = "com.facebook.messaging.about.preference.NeueAboutPreferenceActivity";
    static final String SETTINGS = "settings";
    static final String SETTINGS_AUTHORITY_SUFFIX = ".hush.settings";
    static final long SHORTCUT_ANSWER_MS = 30000;
    static final String SHORTCUT_HOST = "com.facebook.zero.upsell.activity.ZeroUpsellBuyConfirmInterstitialActivity";
    static final String STUDIO_NAME = "MessengerLM Studio";
    private static volatile Application application;
    static volatile Boolean controlsShortcut;
    static volatile long controlsShortcutAt;
    static volatile boolean failed;
    static volatile String lateStart;
    private static long launcherRequest;
    static volatile boolean started;
    private static long studioShortcutUntil;
    private static WeakReference<Activity> resumedHost = new WeakReference<>(null);
    private static int openingTask = -1;
    private static WeakReference<SettingsActivity> studioActivity = new WeakReference<>(null);
    private static final Set<Activity> authScreens = Collections.newSetFromMap(new WeakHashMap());
    static Executor shortcutWork = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: app.hushmessenger.extension.HostScreens$$ExternalSyntheticLambda2
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return HostScreens.lambda$0(runnable);
        }
    });
    private static WeakReference<View> launcherHome = new WeakReference<>(null);
    private static final Runnable studioOpenAfterLaunch = new Runnable() { // from class: app.hushmessenger.extension.HostScreens$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() {
            HostScreens.lambda$1();
        }
    };

    static boolean isJoinedCommunityRow(Object obj) {
        ThreadSummary threadSummary;
        if (!(obj instanceof 2Pc) || (threadSummary = ((2Pc) obj).A03) == null) {
            return false;
        }
        return 2mn.A03(threadSummary);
    }

    static boolean isMainInboxScope(Object obj, Object obj2) {
        21c r0;
        22b r1;
        22d r2;
        22n r3;
        22m r4;
        return (!(obj2 instanceof 22I) || obj2 == 22I.A0F || !(obj instanceof 225) || (r0 = ((225) obj).A00) == null || (r1 = r0.A0j) == null || (r2 = r1.A07) == null || (r3 = r2.A01) == null || (r4 = r3.A00) == null || r4.A03() != 1CW.A0K) ? false : true;
    }

    private HostScreens() {
    }

    public static void applicationCreated(Application application2) {
        Set<String> setBundled;
        application = application2;
        try {
            if (Settings.bundled(bundledControls()).contains("chat_animation")) {
                ChatAnimation.register(application2);
            }
        } catch (LinkageError | RuntimeException e) {
            Log.e("MessengerLM", "Can't watch for chats opening", e);
        }
        if (application2 == null) {
            setBundled = null;
        } else {
            try {
                setBundled = Settings.bundled(bundledControls());
            } catch (LinkageError | RuntimeException e2) {
                Log.e("MessengerLM", "Can't watch for calls", e2);
            }
        }
        if (setBundled != null && (setBundled.contains("call_recording") || setBundled.contains("call_captions"))) {
            CallRecording.register(application2);
        }
        if (application2 != null) {
            try {
                if (Settings.bundled(bundledControls()).contains("invisible_buttons")) {
                    InvisibleButtons.register(application2);
                }
            } catch (LinkageError | RuntimeException e3) {
                Log.e("MessengerLM", "Can't watch Messenger's screens for buttons", e3);
            }
        }
        if (application2 != null) {
            try {
                SettingsReopen.watch(application2);
            } catch (LinkageError | RuntimeException e4) {
                Log.e("MessengerLM", "Can't watch for the first screen after a restart", e4);
            }
        }
        if (application2 != null) {
            try {
                application2.registerActivityLifecycleCallbacks(new LeavingMessenger());
            } catch (LinkageError | RuntimeException e5) {
                Log.e("MessengerLM", "Can't watch for Messenger leaving the screen", e5);
            }
        }
    }

    static final class LeavingMessenger implements Application.ActivityLifecycleCallbacks {
        private int shown;

        LeavingMessenger() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.shown++;
            if (HostScreens.isMessengerAuth(activity)) {
                HostScreens.authScreens.add(activity);
                SettingsActivity settingsActivity = (SettingsActivity) HostScreens.studioActivity.get();
                if (settingsActivity == null || settingsActivity.isFinishing() || settingsActivity.getTaskId() != activity.getTaskId()) {
                    return;
                }
                settingsActivity.finish();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.shown = Math.max(0, this.shown - 1);
            HostScreens.authScreens.remove(activity);
            if (this.shown != 0 || !HostScreens.started || HostScreens.failed || activity.isChangingConfigurations()) {
                return;
            }
            HostScreens.refreshShortcuts(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof SettingsActivity) {
                HostScreens.studioActivity = new WeakReference((SettingsActivity) activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if ((activity instanceof SettingsActivity) || (activity instanceof SettingsLauncher) || (activity instanceof ShortcutTrampoline)) {
                HostScreens.openingTask = -1;
                return;
            }
            HostScreens.resumedHost = new WeakReference(activity);
            if (Build.VERSION.SDK_INT >= 33) {
                StudioTabs.activityState(activity, true);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (Build.VERSION.SDK_INT >= 33) {
                StudioTabs.activityState(activity, false);
            }
            if (HostScreens.resumedHost.get() == activity) {
                HostScreens.resumedHost.clear();
            }
            if (HostScreens.openingTask == activity.getTaskId()) {
                HostScreens.openingTask = -1;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            HostScreens.authScreens.remove(activity);
            if (HostScreens.studioActivity.get() == activity) {
                HostScreens.studioActivity.clear();
            }
        }
    }

    static void restartInto(Context context, String str) {
        context.startActivity(intentFor(context, RESTART).putExtra("app.hushmessenger.page", SettingsReopen.page(str)));
    }

    public static Activity activityFor(String str, Intent intent) {
        if (intent == null || !(SCREEN_HOST.equals(str) || SHORTCUT_HOST.equals(str))) {
            return null;
        }
        try {
            intent.setExtrasClassLoader(HostScreens.class.getClassLoader());
            String stringExtra = intent.getStringExtra(EXTRA);
            if (!SETTINGS.equals(stringExtra) && !RESTART.equals(stringExtra)) {
                return null;
            }
            if (SHORTCUT_HOST.equals(str)) {
                return new ShortcutTrampoline();
            }
            return SETTINGS.equals(stringExtra) ? new SettingsActivity() : new RestartActivity();
        } catch (RuntimeException e) {
            Log.e("MessengerLM", "Can't open a MessengerLM screen", e);
            return null;
        }
    }

    static String bundledControls() {
        return "ad_context_banner,ad_events,ai_chat_block,ai_stickers,allow_screenshot,analytics_uploads,anonymous_stories,appear_offline,attribution_uploads,auto_reply,avatar_shape,avatar_stickers,blocked_list_pictures,bubbles,business_suggestions,call_captions,call_confirm,call_recording,car_messages,chat_animation,chat_bar_plus,chat_jump,chat_menu_items,chat_preview,chat_preview_size,chat_promotions,community_inbox,custom_font,disappearing_swipe,dwell_tracking,emoji_drawer,emoji_search,event_prompts,external_browser,external_gallery,facebook,floating_tab_bar,friend_requests,gallery_to_chat,growth,hidden_chats,hidden_words,hide_call_buttons,hide_read_receipts,hide_tab_labels,home_header,inbox_promotions,inbox_search_bar,inbox_typing,instant_gallery,instants_button,invisible_buttons,ios_bars,keep_unsent,landscape,link_player,local_chat_search,logo_long_press,longer_notes,mark_read_action,mark_read_button,material_you,media_caption,menu_blur,menu_row,message_actions,message_log,meta_ai,moments,mqtt_telemetry,nearby_scans,open_chat_sound,original_photo,original_video,passkey_login,paste_photo,people,phone_id_sync,pinned_bar,pinned_chats,profile_menu_items,quiet_calls,quiet_mode,read_chats_locally,recent_media,recovery_code_row,reels_badge,refresh_rate,restricted_notify,save_stories,save_voice,save_voice_menu,search_reels,search_suggested,secure_chat,share_story,special_contacts,stories,story_create_tile,story_hold,subtabs,suggested_replies,system_camera,tab_badges,tab_bar_scroll_away,tab_icons,tab_instants_show,tab_notifications,tab_people,tab_people_show,tab_settings_show,tab_stories,tab_swipe,text_style,thin_story_rings,typing,use_system_emoji,view_once_anywhere,xhe_audio";
    }

    static String originalBuild() {
        return "588.1.0.66.98|347617590|base";
    }

    static boolean nativeBubbleRoutes() {
        return true;
    }

    static String inboxRefreshRoute() {
        return "Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;->A0B(Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;Z)V|Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;->A00:I";
    }

    static String pinnedChatRoute() {
        return "Lcom/facebook/messaging/model/threads/ThreadSummary;->A0e:Lcom/facebook/messaging/model/threadkey/ThreadKey;|Lcom/facebook/messaging/model/threads/ThreadSummary;->A2R:Z|Lcom/facebook/messaging/model/threads/ThreadSummary;->A2S:Z|Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;->A04:Lcom/google/common/collect/ImmutableList;|Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;->A0B(Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;Z)V|Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;->A00:I";
    }

    static String hiddenChatRoute() {
        return "Lcom/facebook/messaging/model/threads/ThreadSummary;->A0e:Lcom/facebook/messaging/model/threadkey/ThreadKey;|Lcom/facebook/messaging/model/threads/ThreadSummary;->A1n:Ljava/lang/String;|Lcom/facebook/messaging/model/threads/ThreadSummary;->A16:Lcom/google/common/collect/ImmutableList;|Lcom/facebook/messaging/model/threads/ThreadParticipant;->A05:Lcom/facebook/messaging/model/messages/ParticipantInfo;|Lcom/facebook/messaging/model/messages/ParticipantInfo;->A0F:Lcom/facebook/user/model/UserKey;|Lcom/facebook/user/model/UserKey;->id:Ljava/lang/String;|Lcom/facebook/messaging/model/messages/ParticipantInfo;->A09:Lcom/facebook/secure/secrettypes/SecretString;|Lcom/facebook/secure/secrettypes/SecretString;->A00:Ljava/lang/String;|LX/KDa;->A09:Lcom/facebook/messaging/model/threads/ThreadSummary;|LX/K65;->A00()LX/K65;|LX/K65;->A00:I|LX/K65;->A08(LX/1i4;)V|LX/K65;->A09(Ljava/lang/CharSequence;)V|LX/K65;->A0A(Ljava/lang/String;)V|LX/K65;->A02(LX/K65;Ljava/lang/String;)LX/JuS;|Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;->A0B(Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;Z)V|Lcom/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation;->A00:I";
    }

    static String logoutRoute() {
        return "LX/RIT;->A00(Landroid/content/Context;)V";
    }

    static String aiUserRoute() {
        return "Lcom/facebook/user/model/User;->A0A()Z";
    }

    static String tabSwipeRoute() {
        return "LX/1jY;->A1m()LX/1qI;|LX/1jY;->A0A:LX/1qt;|LX/1qt;->A00:Ljava/util/List;|LX/1jY;->A1s(LX/1qI;)V";
    }

    static void initializeLate() {
        final Application application2;
        if (started || failed || (application2 = application) == null || application2.getBaseContext() == null || !application2.getPackageName().equals(Application.getProcessName())) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        start(application2);
        if (lateStart == null) {
            lateStart = (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms on " + Thread.currentThread().getName();
        }
        if (started) {
            refreshShortcuts(application2);
            shortcutWork.execute(new Runnable() { // from class: app.hushmessenger.extension.HostScreens$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    MountedBuild.check(application2);
                }
            });
        }
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMShortcuts");
        thread.setDaemon(true);
        return thread;
    }

    static void refreshShortcuts(Context context) {
        refreshShortcuts(context, null);
    }

    static void refreshShortcuts(final Context context, final Runnable runnable) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        shortcutWork.execute(new Runnable() { // from class: app.hushmessenger.extension.HostScreens$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                HostScreens.lambda$3(context, runnable);
            }
        });
    }

    static /* synthetic */ void lambda$3(Context context, Runnable runnable) throws Throwable {
        publishShortcuts(context);
        if (runnable != null) {
            runnable.run();
        }
    }

    static void publishShortcuts(Context context) throws Throwable {
        Throwable th;
        RuntimeException runtimeException;
        boolean z = false;
        try {
            try {
                ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
                if (shortcutManager == null) {
                    return;
                }
                List listAsList = Arrays.asList(CONTROLS_SHORTCUT, RESTART_SHORTCUT);
                Map<String, ShortcutInfo> mapPublished = published(shortcutManager, listAsList);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (ShortcutInfo shortcutInfo : shortcutManager.getPinnedShortcuts()) {
                    Context context2 = context;
                    if (listAsList.contains(shortcutInfo.getId())) {
                        (shortcutInfo.isEnabled() ? arrayList : arrayList2).add(shortcutInfo.getId());
                    }
                    context = context2;
                }
                boolean z2 = true;
                try {
                    if (!Settings.iconShortcutsShown(context)) {
                        if (mapPublished.isEmpty() && arrayList.isEmpty()) {
                            z2 = false;
                        }
                        if (!mapPublished.isEmpty()) {
                            shortcutManager.removeDynamicShortcuts(new ArrayList(mapPublished.keySet()));
                        }
                        if (!arrayList.isEmpty()) {
                            shortcutManager.disableShortcuts(arrayList, new SettingsText(context).get("shortcut_turned_off", new Object[0]));
                        }
                        if (z2) {
                            controlsShortcut = null;
                            return;
                        }
                        return;
                    }
                    if (!arrayList2.isEmpty()) {
                        z = true;
                    }
                    if (!arrayList2.isEmpty()) {
                        shortcutManager.enableShortcuts(arrayList2);
                    }
                    ComponentName componentNameMessengerLauncher = messengerLauncher(context);
                    if (inPlace(mapPublished, listAsList, componentNameMessengerLauncher)) {
                        z2 = z;
                    } else {
                        if (componentNameMessengerLauncher != null && !shortcutManager.isRateLimitingActive()) {
                            makeRoom(shortcutManager, componentNameMessengerLauncher, listAsList);
                        }
                        Context context3 = context;
                        shortcutManager.addDynamicShortcuts(HostScreens$$ExternalSyntheticBackport0.m(new Object[]{shortcut(context3, CONTROLS_SHORTCUT, STUDIO_NAME, SETTINGS, R.drawable.ic_menu_preferences, componentNameMessengerLauncher), shortcut(context3, RESTART_SHORTCUT, "Restart Messenger", RESTART, R.drawable.ic_popup_sync, componentNameMessengerLauncher)}));
                    }
                    if (!z2) {
                        return;
                    }
                    controlsShortcut = null;
                } catch (RuntimeException e) {
                    runtimeException = e;
                    z = true;
                    Log.w("MessengerLM", "Can't add MessengerLM's launcher shortcuts", runtimeException);
                    if (!z) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                    if (!z) {
                        throw th;
                    }
                    controlsShortcut = null;
                    throw th;
                }
            } catch (RuntimeException e2) {
                runtimeException = e2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static Map<String, ShortcutInfo> published(ShortcutManager shortcutManager, List<String> list) {
        HashMap map = new HashMap();
        for (ShortcutInfo shortcutInfo : shortcutManager.getDynamicShortcuts()) {
            if (list.contains(shortcutInfo.getId())) {
                map.put(shortcutInfo.getId(), shortcutInfo);
            }
        }
        return map;
    }

    private static boolean inPlace(Map<String, ShortcutInfo> map, List<String> list, ComponentName componentName) {
        for (int i = 0; i < list.size(); i++) {
            ShortcutInfo shortcutInfo = map.get(list.get(i));
            if (shortcutInfo == null || shortcutInfo.getRank() != i || (componentName != null && !componentName.equals(shortcutInfo.getActivity()))) {
                return false;
            }
        }
        return true;
    }

    public static void messengerPushed(ShortcutManager shortcutManager, ShortcutInfo shortcutInfo) {
        Api30.push(shortcutManager, shortcutInfo);
        keepOnTop();
    }

    static final class Api30 {
        private Api30() {
        }

        static void push(ShortcutManager shortcutManager, ShortcutInfo shortcutInfo) {
            if (Build.VERSION.SDK_INT >= 30) {
                shortcutManager.pushDynamicShortcut(shortcutInfo);
            }
        }
    }

    public static boolean messengerAdded(ShortcutManager shortcutManager, List<ShortcutInfo> list) {
        boolean zAddDynamicShortcuts = shortcutManager.addDynamicShortcuts(list);
        keepOnTop();
        return zAddDynamicShortcuts;
    }

    public static boolean messengerSet(ShortcutManager shortcutManager, List<ShortcutInfo> list) {
        boolean dynamicShortcuts = shortcutManager.setDynamicShortcuts(list);
        keepOnTop();
        return dynamicShortcuts;
    }

    private static void keepOnTop() {
        final Application application2 = application;
        if (application2 == null || Build.VERSION.SDK_INT < 30) {
            return;
        }
        try {
            shortcutWork.execute(new Runnable() { // from class: app.hushmessenger.extension.HostScreens$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    HostScreens.putBackOnTop(application2);
                }
            });
        } catch (RuntimeException e) {
            Log.w("MessengerLM", "Can't put MessengerLM's launcher shortcuts back on top", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void putBackOnTop(Context context) {
        if (!started || failed) {
            return;
        }
        try {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager != null && Settings.iconShortcutsShown(context)) {
                List listAsList = Arrays.asList(CONTROLS_SHORTCUT, RESTART_SHORTCUT);
                ComponentName componentNameMessengerLauncher = messengerLauncher(context);
                if (inPlace(published(shortcutManager, listAsList), listAsList, componentNameMessengerLauncher)) {
                    return;
                }
                Api30.push(shortcutManager, shortcut(context, RESTART_SHORTCUT, "Restart Messenger", RESTART, R.drawable.ic_popup_sync, componentNameMessengerLauncher));
                Api30.push(shortcutManager, shortcut(context, CONTROLS_SHORTCUT, STUDIO_NAME, SETTINGS, R.drawable.ic_menu_preferences, componentNameMessengerLauncher));
                controlsShortcut = null;
            }
        } catch (RuntimeException e) {
            Log.w("MessengerLM", "Can't put MessengerLM's launcher shortcuts back on top", e);
        }
    }

    private static void makeRoom(ShortcutManager shortcutManager, ComponentName componentName, List<String> list) {
        int size = list.size();
        Iterator<ShortcutInfo> it = shortcutManager.getManifestShortcuts().iterator();
        while (it.hasNext()) {
            if (componentName.equals(it.next().getActivity())) {
                size++;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (ShortcutInfo shortcutInfo : shortcutManager.getDynamicShortcuts()) {
            if (componentName.equals(shortcutInfo.getActivity()) && !list.contains(shortcutInfo.getId())) {
                arrayList.add(shortcutInfo);
            }
        }
        int size2 = (size + arrayList.size()) - shortcutManager.getMaxShortcutCountPerActivity();
        if (size2 <= 0) {
            return;
        }
        arrayList.sort(new Comparator() { // from class: app.hushmessenger.extension.HostScreens$$ExternalSyntheticLambda5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((ShortcutInfo) obj2).getRank(), ((ShortcutInfo) obj).getRank());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < size2 && i < arrayList.size(); i++) {
            arrayList2.add(((ShortcutInfo) arrayList.get(i)).getId());
        }
        shortcutManager.removeDynamicShortcuts(arrayList2);
    }

    private static ComponentName messengerLauncher(Context context) {
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(context.getPackageName()), 0)) {
            if (resolveInfo.activityInfo != null && !"app.hushmessenger.extension.SettingsLauncher".equals(resolveInfo.activityInfo.name)) {
                return new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
            }
        }
        return null;
    }

    static boolean controlsShortcutPresent(Context context) {
        Boolean bool = controlsShortcut;
        if (bool != null && SystemClock.elapsedRealtime() - controlsShortcutAt < SHORTCUT_ANSWER_MS) {
            return bool.booleanValue();
        }
        boolean z = false;
        if (context == null) {
            return false;
        }
        try {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager != null) {
                for (ShortcutInfo shortcutInfo : shortcutManager.getDynamicShortcuts()) {
                    if (CONTROLS_SHORTCUT.equals(shortcutInfo.getId()) && shortcutInfo.isEnabled()) {
                        z = true;
                    }
                }
            }
        } catch (RuntimeException e) {
            Log.w("MessengerLM", "Can't read MessengerLM's launcher shortcuts", e);
        }
        controlsShortcutAt = SystemClock.elapsedRealtime();
        controlsShortcut = Boolean.valueOf(z);
        return z;
    }

    static void reportShortcutUsed(Context context, String str) {
        String str2;
        if (SETTINGS.equals(str)) {
            str2 = CONTROLS_SHORTCUT;
        } else {
            str2 = RESTART.equals(str) ? RESTART_SHORTCUT : null;
        }
        if (str2 == null) {
            return;
        }
        try {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager == null) {
                return;
            }
            Iterator<ShortcutInfo> it = shortcutManager.getDynamicShortcuts().iterator();
            while (it.hasNext()) {
                if (str2.equals(it.next().getId())) {
                    shortcutManager.reportShortcutUsed(str2);
                    return;
                }
            }
        } catch (RuntimeException e) {
            Log.w("MessengerLM", "Can't tell the launcher a shortcut was used", e);
        }
    }

    private static ShortcutInfo shortcut(Context context, String str, String str2, String str3, int i, ComponentName componentName) {
        ShortcutInfo.Builder rank = new ShortcutInfo.Builder(context, str).setShortLabel(str2).setLongLabel(str2).setIcon(picture(context, i)).setIntent(new Intent("android.intent.action.VIEW").setClassName(context.getPackageName(), SHORTCUT_HOST).putExtra(EXTRA, str3)).setRank(0);
        if (componentName != null) {
            rank.setActivity(componentName);
        }
        return rank.build();
    }

    static Icon picture(Context context, int i) {
        Drawable drawable = context.getDrawable(i);
        int intrinsicHeight = 96;
        int intrinsicWidth = (drawable == null || drawable.getIntrinsicWidth() <= 0) ? 96 : drawable.getIntrinsicWidth();
        if (drawable != null && drawable.getIntrinsicHeight() > 0) {
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        if (drawable != null) {
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(new Canvas(bitmapCreateBitmap));
        }
        return Icon.createWithBitmap(bitmapCreateBitmap);
    }

    static void start(Context context) {
        synchronized (HostScreens.class) {
            if (started || failed) {
                return;
            }
            try {
                if (Settings.preferences == null) {
                    Settings.initialize(context);
                }
                CrashGuard.onProcessStart(context);
                started = true;
            } catch (RuntimeException e) {
                failed = true;
                Log.e("MessengerLM", "Can't start settings", e);
            }
            if (started && !failed && Settings.installed.contains("material_you")) {
                MaterialYouTheme.bind();
            }
            if (started && !failed && Settings.installed.contains("custom_font") && context.getPackageName().equals(Application.getProcessName())) {
                OwnFont.warmUp();
            }
            if (started && !failed && Settings.installed.contains("home_header") && context.getPackageName().equals(Application.getProcessName())) {
                HomeHeader.warmUp();
            }
            if (started && !failed && Settings.installed.contains("text_style") && context.getPackageName().equals(Application.getProcessName())) {
                TextStyleActivity.watch();
            }
            if (started && !failed && Settings.installed.contains("xhe_audio") && context.getPackageName().equals(Application.getProcessName())) {
                XheAudio.pruneLater(context);
            }
            if (started && !failed && Settings.installed.contains("message_log") && context.getPackageName().equals(Application.getProcessName())) {
                MuteQuery.follow(context);
            }
            if (!failed || !context.getPackageName().equals(Application.getProcessName())) {
                return;
            }
            TextStyleActivity.turnOff(context);
        }
    }

    static boolean settingsProviderFound(Context context) {
        try {
            String packageName = context.getPackageName();
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(packageName + SETTINGS_AUTHORITY_SUFFIX, 0);
            return providerInfoResolveContentProvider != null && packageName.equals(providerInfoResolveContentProvider.packageName) && SettingsProvider.class.getName().equals(providerInfoResolveContentProvider.name);
        } catch (RuntimeException e) {
            return false;
        }
    }

    static boolean hosted(Context context) {
        return context.getPackageManager().resolveActivity(new Intent().setClassName(context.getPackageName(), SettingsActivity.class.getName()), 0) == null;
    }

    static Intent intentFor(Context context, String str) {
        boolean zEquals = SETTINGS.equals(str);
        Intent className = new Intent().setClassName(context.getPackageName(), (zEquals ? SettingsActivity.class : RestartActivity.class).getName());
        if (hosted(context)) {
            className = new Intent().setClassName(context.getPackageName(), SCREEN_HOST).putExtra(EXTRA, str);
        }
        if (zEquals) {
            className.addFlags(536870912);
        }
        if (!(context instanceof Activity)) {
            className.addFlags(268435456);
        }
        return className;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x002e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0030 A[ORIG_RETURN, RETURN] */
    public static boolean isMessengerAuth(Activity activity) {
        switch (activity.getClass().getName()) {
            case "com.facebook.messaging.authapplock.DeviceCredentialAuthActivity":
            case "com.facebook.messaging.authapplock.ChatHeadAuthAppLockActivity":
            case "com.facebook.messaging.authapplock.AuthAppLockActivity":
                return true;
            default:
                return false;
        }
    }

    static boolean studioBlocked(Activity activity) {
        if (isMessengerAuth(activity) || !authScreens.isEmpty()) {
            return true;
        }
        KeyguardManager keyguardManager = (KeyguardManager) activity.getSystemService(KeyguardManager.class);
        return keyguardManager != null && keyguardManager.isKeyguardLocked();
    }

    static boolean isResumed(Activity activity) {
        return activity != null && resumedHost.get() == activity;
    }

    static Activity activityOf(Context context) {
        while (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (contextWrapper.getBaseContext() != context) {
                context = contextWrapper.getBaseContext();
            } else {
                return null;
            }
        }
        return null;
    }

    static void open(Context context, String str) {
        if (!SETTINGS.equals(str)) {
            context.startActivity(intentFor(context, str));
        } else {
            openStudio(context);
        }
    }

    static boolean openStudio(Context context) {
        return openStudio(context, null);
    }

    static boolean openStudio(Context context, Bundle bundle) {
        Activity activityActivityOf = activityOf(context);
        Activity activity = resumedHost.get();
        if (activityActivityOf == null) {
            activityActivityOf = activity;
        }
        if (activityActivityOf == null || activityActivityOf != activity || activityActivityOf.isFinishing() || activityActivityOf.isDestroyed() || (activityActivityOf instanceof SettingsActivity) || !activityActivityOf.hasWindowFocus() || openingTask == activityActivityOf.getTaskId() || studioBlocked(activityActivityOf)) {
            return false;
        }
        final int taskId = activityActivityOf.getTaskId();
        openingTask = taskId;
        try {
            Intent intentIntentFor = intentFor(activityActivityOf, SETTINGS);
            if (bundle != null) {
                intentIntentFor.putExtras(bundle);
            }
            activityActivityOf.startActivity(intentIntentFor);
            return true;
        } finally {
            activityActivityOf.getWindow().getDecorView().postDelayed(new Runnable() { // from class: app.hushmessenger.extension.HostScreens$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    HostScreens.lambda$6(taskId);
                }
            }, 600L);
        }
    }

    static /* synthetic */ void lambda$6(int i) {
        if (openingTask == i) {
            openingTask = -1;
        }
    }

    static void openStudioFromLauncher(Activity activity) {
        ComponentName componentNameMessengerLauncher = messengerLauncher(activity);
        if (componentNameMessengerLauncher == null) {
            return;
        }
        studioShortcutUntil = SystemClock.uptimeMillis() + 10000;
        activity.startActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setComponent(componentNameMessengerLauncher).addFlags(270532608));
    }

    static /* synthetic */ void lambda$1() {
        View view = launcherHome.get();
        Activity activityActivityOf = view == null ? null : activityOf(view.getContext());
        if (launcherRequest == studioShortcutUntil && SystemClock.uptimeMillis() <= launcherRequest && activityActivityOf != null && resumedHost.get() == activityActivityOf && view.isShown() && view.hasWindowFocus() && !studioBlocked(activityActivityOf)) {
            studioShortcutUntil = 0L;
            if (openStudio(activityActivityOf)) {
                Settings.noteShortcutUsed();
            }
        }
    }

    static void studioHomeReady(View view) {
        if (studioShortcutUntil == 0) {
            return;
        }
        if (SystemClock.uptimeMillis() > studioShortcutUntil) {
            studioShortcutUntil = 0L;
            return;
        }
        Activity activityActivityOf = activityOf(view.getContext());
        long j = studioShortcutUntil;
        if (activityActivityOf == null || resumedHost.get() != activityActivityOf || !view.isShown() || !view.hasWindowFocus() || studioBlocked(activityActivityOf)) {
            return;
        }
        view.removeCallbacks(studioOpenAfterLaunch);
        view.postDelayed(studioOpenAfterLaunch, 250L);
        launcherHome = new WeakReference<>(view);
        launcherRequest = j;
    }

    static final class ShortcutTrampoline extends Activity {
        ShortcutTrampoline() {
        }

        @Override // android.app.Activity
        protected void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            try {
                String stringExtra = getIntent().getStringExtra(HostScreens.EXTRA);
                if (HostScreens.SETTINGS.equals(stringExtra)) {
                    HostScreens.start(this);
                }
                HostScreens.reportShortcutUsed(this, stringExtra);
                if (HostScreens.SETTINGS.equals(stringExtra)) {
                    HostScreens.openStudioFromLauncher(this);
                } else {
                    HostScreens.open(this, stringExtra);
                }
            } catch (RuntimeException e) {
                Log.e("MessengerLM", "Can't open a MessengerLM screen", e);
            }
            finish();
            overridePendingTransition(0, 0);
        }
    }
}
