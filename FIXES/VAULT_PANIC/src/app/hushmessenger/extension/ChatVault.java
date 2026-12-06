package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.text.InputType;
import android.text.method.ScrollingMovementMethod;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/**
 * Chat vault and panic hide for the MessengerLM mod.
 *
 * Chat vault: chats moved into the vault disappear from the chat list and from
 * search while the vault is locked. A PIN, pattern, password or fingerprint
 * unlocks it for a short while. The vault list is stored encrypted with a key
 * that never leaves AndroidKeyStore. The lock comes back when Messenger goes to
 * the background or the screen turns off.
 *
 * Panic hide: while enabled, turning the phone face down over an open Messenger
 * screen locks the vault, clears Messenger's notifications and covers the screen
 * with a neutral, screenshot-protected window.
 *
 * Everything is reached from the chat long-press menu:
 *   Move to vault / Remove from vault, Chat vault, Panic hide: on/off
 */
public final class ChatVault {
    private static final String PREFS = "hushmessenger";
    private static final String PREF_PANIC = "vault_panic_hide";
    private static final String FILE = "hush_chat_vault.bin";
    private static final String KEY_ALIAS = "hushmessenger_chat_vault";
    private static final int IV_BYTES = 12;
    private static final int TAG_BITS = 128;

    private static final int ROW_VAULT = 1213530116;
    private static final int ROW_MANAGE = 1213530117;
    private static final int ROW_PANIC = 1213530118;

    private static final long UNLOCK_MILLIS = 120000L;
    private static final long PANIC_COOLDOWN_MILLIS = 4000L;
    private static final long PANIC_HOLD_MILLIS = 350L;

    private static final int COLOR_BG = 0xFF15171C;
    private static final int COLOR_CARD = 0xFF20242B;
    private static final int COLOR_TEXT = 0xFFECEDEF;
    private static final int COLOR_MUTED = 0xFF9AA1AC;
    private static final int COLOR_ACCENT = 0xFF3B82F6;
    private static final int COLOR_DANGER = 0xFFEF4444;

    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final Charset UTF8 = Charset.forName("UTF-8");
    private static final SecureRandom RANDOM = new SecureRandom();

    private static Application app;
    private static WeakReference<Activity> current = new WeakReference<>(null);
    private static int resumed;
    private static volatile boolean unlocked;
    private static volatile boolean authenticating;
    private static Dialog ui;
    private static Dialog panicUi;
    private static LinkedHashMap<String, String> cache;
    private static long cacheStamp = Long.MIN_VALUE;
    private static boolean receiverRegistered;

    private static final Runnable LOCK_TASK = new Runnable() {
        @Override
        public void run() {
            doLock();
        }
    };

    private static final Runnable PANIC_DISMISS = new Runnable() {
        @Override
        public void run() {
            dismissPanic();
        }
    };

    private ChatVault() {
    }

    // ------------------------------------------------------------------ setup

    public static void init(Application application) {
        if (application == null || app != null) {
            return;
        }
        app = application;
        ErrorLog.attach(application);
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            }

            @Override
            public void onActivityStarted(Activity activity) {
            }

            @Override
            public void onActivityResumed(Activity activity) {
                current = new WeakReference<>(activity);
                if (resumed < 0) {
                    resumed = 0;
                }
                resumed++;
            }

            @Override
            public void onActivityPaused(Activity activity) {
                Activity held = current.get();
                if (held == activity) {
                    current = new WeakReference<>(null);
                }
                resumed--;
                if (resumed < 0) {
                    resumed = 0;
                }
                if (resumed == 0) {
                    dismissUi();
                    if (!authenticating) {
                        doLock();
                    }
                }
            }

            @Override
            public void onActivityStopped(Activity activity) {
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
                Activity held = current.get();
                if (held == activity) {
                    current = new WeakReference<>(null);
                }
            }
        });
        try {
            IntentFilter filter = new IntentFilter(Intent.ACTION_SCREEN_OFF);
            BroadcastReceiver receiver = new BroadcastReceiver() {
                @Override
                public void onReceive(Context context, Intent intent) {
                    if (Intent.ACTION_SCREEN_OFF.equals(intent == null ? null : intent.getAction())) {
                        dismissUi();
                        dismissPanic();
                        doLock();
                    }
                }
            };
            if (Build.VERSION.SDK_INT >= 33) {
                application.registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED);
            } else {
                application.registerReceiver(receiver, filter);
            }
            receiverRegistered = true;
        } catch (Throwable ignored) {
        }
        startSensor(application);
    }

    private static void startSensor(Context context) {
        try {
            SensorManager manager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
            if (manager == null) {
                return;
            }
            Sensor accelerometer = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            if (accelerometer == null) {
                return;
            }
            SensorEventListener listener = new SensorEventListener() {
                private long faceDownSince;
                private long lastPanic;

                @Override
                public void onSensorChanged(SensorEvent event) {
                    if (event == null || event.values == null || event.values.length < 3) {
                        return;
                    }
                    if (!panicEnabled() || resumed <= 0) {
                        faceDownSince = 0L;
                        return;
                    }
                    long now = SystemClock.elapsedRealtime();
                    float z = event.values[2];
                    if (z < -9.2f) {
                        if (faceDownSince == 0L) {
                            faceDownSince = now;
                        } else if (now - faceDownSince >= PANIC_HOLD_MILLIS
                                && now - lastPanic >= PANIC_COOLDOWN_MILLIS) {
                            lastPanic = now;
                            faceDownSince = 0L;
                            onPanic();
                        }
                    } else {
                        faceDownSince = 0L;
                    }
                }

                @Override
                public void onAccuracyChanged(Sensor sensor, int accuracy) {
                }
            };
            manager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_NORMAL,
                    new Handler(Looper.getMainLooper()));
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ menu

    public static void menuRows(Object menu, ArrayList<Object> rows) {
        try {
            ChatHiding.Route route = ensureRoute();
            if (route == null || rows == null || menu == null || !route.menu.isInstance(menu)) {
                return;
            }
            Object summary = route.menuSummary.get(menu);
            if (summary == null || !route.summary.isInstance(summary)) {
                return;
            }
            String key = route.key(summary);
            boolean vaulted = entries().containsKey(key);

            place(rows, route.row(ROW_VAULT, "hush_vault_chat",
                    vaulted ? "Remove from vault" : "Move to vault", "EYE"));
            place(rows, route.row(ROW_MANAGE, "hush_vault_manage",
                    "Chat vault...", "EYE"));
            place(rows, route.row(ROW_PANIC, "hush_vault_panic",
                    panicEnabled() ? "Panic hide: on" : "Panic hide: off", "EYE"));
        } catch (Throwable ignored) {
        }
    }

    public static boolean menuTapped(Object menu, int id) {
        if (id != ROW_VAULT && id != ROW_MANAGE && id != ROW_PANIC) {
            return false;
        }
        try {
            if (id == ROW_PANIC) {
                setPanic(!panicEnabled());
                return true;
            }
            if (id == ROW_MANAGE) {
                showUi();
                return true;
            }
            ChatHiding.Route route = ensureRoute();
            if (route == null || menu == null || !route.menu.isInstance(menu)) {
                return true;
            }
            Object summary = route.menuSummary.get(menu);
            if (summary == null || !route.summary.isInstance(summary)) {
                return true;
            }
            String key = route.key(summary);
            if (entries().containsKey(key)) {
                remove(key);
            } else {
                add(key, safeName(route, summary));
            }
            refreshInbox();
        } catch (Throwable ignored) {
        }
        return true;
    }

    private static void place(ArrayList<Object> rows, Object row) {
        if (row == null) {
            return;
        }
        int index = rows.indexOf(null);
        if (index >= 0) {
            rows.set(index, row);
        } else {
            rows.add(row);
        }
    }

    private static String safeName(ChatHiding.Route route, Object summary) {
        try {
            String name = route.name(summary, null);
            if (name != null) {
                name = clean(name);
                if (!name.isEmpty()) {
                    return name;
                }
            }
        } catch (Throwable ignored) {
        }
        return "Hidden chat";
    }

    private static ChatHiding.Route ensureRoute() {
        ChatHiding.Route route = ChatHiding.route;
        if (route == null) {
            try {
                ChatHiding.inboxRows(null, null);
            } catch (Throwable ignored) {
            }
            route = ChatHiding.route;
        }
        return route;
    }

    private static void refreshInbox() {
        ChatHiding.Route route = ensureRoute();
        if (route == null) {
            return;
        }
        try {
            Method changed = ChatHiding.class.getDeclaredMethod("changed", ChatHiding.Route.class, String.class);
            changed.setAccessible(true);
            changed.invoke(null, route, null);
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ filters

    /** Called after ChatHiding.inboxRows on the chat list's item supplier. */
    public static Object filterChatList(Object list) {
        try {
            if (unlocked || list == null || !(list instanceof List)) {
                return list;
            }
            Map<String, String> vaulted = entries();
            if (vaulted.isEmpty()) {
                return list;
            }
            ChatHiding.Route route = ensureRoute();
            if (route == null) {
                return list;
            }
            List source = (List) list;
            ArrayList<Object> kept = new ArrayList<>(source.size());
            boolean removed = false;
            for (Object row : source) {
                if (row != null && route.summary.isInstance(row) && vaulted.containsKey(route.key(row))) {
                    removed = true;
                } else {
                    kept.add(row);
                }
            }
            if (!removed) {
                return list;
            }
            Object immutable = immutableList(kept);
            return immutable != null ? immutable : list;
        } catch (Throwable ignored) {
            return list;
        }
    }

    /** Called before SearchSections.items on the search section's row list. */
    public static List filterSearch(List list) {
        try {
            if (unlocked || list == null || list.isEmpty()) {
                return list;
            }
            Map<String, String> vaulted = entries();
            if (vaulted.isEmpty()) {
                return list;
            }
            ArrayList<Object> kept = new ArrayList<>(list.size());
            boolean removed = false;
            for (Object row : list) {
                String key = keyOfRow(row);
                if (key != null && vaulted.containsKey(key)) {
                    removed = true;
                } else {
                    kept.add(row);
                }
            }
            return removed ? (List) kept : list;
        } catch (Throwable ignored) {
            return list;
        }
    }

    /** Called at the start of the new message notification path. */
    public static boolean suppressNotification(Object notification) {
        try {
            if (notification == null) {
                return false;
            }
            Map<String, String> vaulted = entries();
            if (vaulted.isEmpty()) {
                return false;
            }
            Object message = field(notification, "A0K");
            String key = threadKeyOf(message);
            if (key == null) {
                Object summary = null;
                try {
                    summary = field(notification, "A01");
                } catch (Throwable ignored) {
                }
                if (summary != null) {
                    ChatHiding.Route route = ensureRoute();
                    if (route != null && route.summary.isInstance(summary)) {
                        key = route.key(summary);
                    } else {
                        key = threadKeyOf(summary);
                    }
                }
            }
            return key != null && vaulted.containsKey(key);
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static Object immutableList(List<Object> list) {
        try {
            Class<?> type = Class.forName("com.google.common.collect.ImmutableList");
            Method copyOf = type.getMethod("copyOf", java.util.Collection.class);
            return copyOf.invoke(null, list);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static String keyOfRow(Object row) {
        if (row == null) {
            return null;
        }
        String direct = threadKeyOf(row);
        if (direct != null) {
            return direct;
        }
        Object summary = objectOfType(row, "com.facebook.messaging.model.threads.ThreadSummary");
        if (summary != null) {
            ChatHiding.Route route = ensureRoute();
            if (route != null && route.summary.isInstance(summary)) {
                try {
                    return route.key(summary);
                } catch (Throwable ignored) {
                }
            }
            return threadKeyOf(summary);
        }
        return null;
    }

    private static String threadKeyOf(Object owner) {
        if (owner == null) {
            return null;
        }
        if (owner.getClass().getName().equals("com.facebook.messaging.model.threadkey.ThreadKey")) {
            return String.valueOf(owner);
        }
        Object value = objectOfType(owner, "com.facebook.messaging.model.threadkey.ThreadKey");
        return value == null ? null : String.valueOf(value);
    }

    private static Object objectOfType(Object owner, String typeName) {
        if (owner == null) {
            return null;
        }
        Class<?> type = owner.getClass();
        while (type != null && type != Object.class) {
            try {
                for (Field field : type.getDeclaredFields()) {
                    if (Modifier.isStatic(field.getModifiers()) || field.getType().getName().equals(typeName)) {
                        if (!field.getType().getName().equals(typeName)) {
                            continue;
                        }
                        field.setAccessible(true);
                        Object value = field.get(owner);
                        if (value != null) {
                            return value;
                        }
                    }
                }
            } catch (Throwable ignored) {
            }
            type = type.getSuperclass();
        }
        return null;
    }

    private static Object field(Object owner, String name) {
        if (owner == null) {
            return null;
        }
        Class<?> type = owner.getClass();
        while (type != null && type != Object.class) {
            try {
                Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                return field.get(owner);
            } catch (Throwable ignored) {
            }
            type = type.getSuperclass();
        }
        return null;
    }

    // ------------------------------------------------------------------ vault store

    public static boolean isUnlocked() {
        return unlocked;
    }

    public static boolean isVaulted(String key) {
        return key != null && entries().containsKey(key);
    }

    /** Keys of vaulted chats, in insertion order, for the MessengerLM Studio section. */
    public static synchronized List<String> vaultedKeys() {
        return new ArrayList<String>(entries().keySet());
    }

    /** Display name stored for a vaulted chat key, or a safe fallback. */
    public static synchronized String vaultName(String key) {
        String name = key == null ? null : entries().get(key);
        return name == null || name.isEmpty() ? "Hidden chat" : name;
    }

    /** Remove a chat from the vault and restore it to the inbox. */
    public static synchronized void removeFromVault(String key) {
        remove(key);
        refreshInbox();
    }

    /** Lock the vault immediately. */
    public static void lock() {
        doLock();
    }

    /** Open the vault manager. MessengerLM Studio also renders a native vault list. */
    public static void open() {
        showUi();
    }

    /** Toggle panic hide without leaving MessengerLM Studio. */
    public static void setPanic(boolean enabled) {
        setPanicInternal(enabled);
    }

    private static synchronized Map<String, String> entries() {
        long stamp = stamp();
        if (cache == null || stamp != cacheStamp) {
            cache = load();
            cacheStamp = stamp;
        }
        return cache;
    }

    private static long stamp() {
        if (app == null) {
            return Long.MIN_VALUE;
        }
        File file = new File(app.getFilesDir(), FILE);
        return file.isFile() ? (file.lastModified() * 31L + file.length()) : -1L;
    }

    private static synchronized void add(String key, String name) {
        if (key == null) {
            return;
        }
        entries().put(key, clean(name));
        save();
    }

    private static synchronized void remove(String key) {
        if (key != null && entries().remove(key) != null) {
            save();
        }
    }

    private static LinkedHashMap<String, String> load() {
        LinkedHashMap<String, String> out = new LinkedHashMap<>();
        if (app == null) {
            return out;
        }
        File file = new File(app.getFilesDir(), FILE);
        if (!file.isFile() || file.length() <= IV_BYTES) {
            return out;
        }
        try {
            byte[] sealed = read(file);
            byte[] plain = open(sealed);
            String text = new String(plain, UTF8);
            for (String line : text.split("\n")) {
                if (line.isEmpty()) {
                    continue;
                }
                int tab = line.indexOf('\t');
                if (tab < 0) {
                    out.put(line, "Hidden chat");
                } else {
                    out.put(line.substring(0, tab), clean(line.substring(tab + 1)));
                }
            }
        } catch (Throwable ignored) {
            out.clear();
        }
        return out;
    }

    private static void save() {
        if (app == null || cache == null) {
            return;
        }
        try {
            StringBuilder text = new StringBuilder();
            for (Map.Entry<String, String> entry : cache.entrySet()) {
                text.append(entry.getKey()).append('\t').append(clean(entry.getValue())).append('\n');
            }
            byte[] sealed = seal(text.toString().getBytes(UTF8));
            File file = new File(app.getFilesDir(), FILE);
            File temp = new File(app.getFilesDir(), FILE + ".tmp");
            FileOutputStream out = new FileOutputStream(temp);
            try {
                out.write(sealed);
                out.flush();
                out.getFD().sync();
            } finally {
                try {
                    out.close();
                } catch (Throwable ignored) {
                }
            }
            if (!temp.renameTo(file)) {
                file.delete();
                temp.renameTo(file);
            }
            cacheStamp = stamp();
        } catch (Throwable ignored) {
        }
    }

    private static byte[] read(File file) throws Exception {
        FileInputStream in = new FileInputStream(file);
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream((int) file.length());
            byte[] buffer = new byte[8192];
            int n;
            while ((n = in.read(buffer)) > 0) {
                out.write(buffer, 0, n);
            }
            return out.toByteArray();
        } finally {
            try {
                in.close();
            } catch (Throwable ignored) {
            }
        }
    }

    private static SecretKey key() throws Exception {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry(KEY_ALIAS, null);
        if (entry instanceof KeyStore.SecretKeyEntry) {
            return ((KeyStore.SecretKeyEntry) entry).getSecretKey();
        }
        KeyGenerator generator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        generator.init(new KeyGenParameterSpec.Builder(KEY_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build());
        return generator.generateKey();
    }

    private static byte[] seal(byte[] plain) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key());
        byte[] iv = cipher.getIV();
        if (iv == null || iv.length == 0) {
            iv = new byte[IV_BYTES];
            RANDOM.nextBytes(iv);
            cipher.init(Cipher.ENCRYPT_MODE, key(), new GCMParameterSpec(TAG_BITS, iv));
        }
        byte[] body = cipher.doFinal(plain);
        byte[] out = new byte[iv.length + body.length];
        System.arraycopy(iv, 0, out, 0, iv.length);
        System.arraycopy(body, 0, out, iv.length, body.length);
        return out;
    }

    private static byte[] open(byte[] sealed) throws Exception {
        byte[] iv = new byte[IV_BYTES];
        System.arraycopy(sealed, 0, iv, 0, IV_BYTES);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key(), new GCMParameterSpec(TAG_BITS, iv));
        return cipher.doFinal(sealed, IV_BYTES, sealed.length - IV_BYTES);
    }

    private static String clean(String text) {
        if (text == null) {
            return "";
        }
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ').trim();
    }

    // ------------------------------------------------------------------ panic

    private static SharedPreferences prefs() {
        return app == null ? null : app.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static boolean panicEnabled() {
        SharedPreferences preferences = prefs();
        return preferences != null && preferences.getBoolean(PREF_PANIC, false);
    }

    private static void setPanicInternal(boolean enabled) {
        SharedPreferences preferences = prefs();
        if (preferences != null) {
            preferences.edit().putBoolean(PREF_PANIC, enabled).apply();
        }
        Context context = app;
        if (context != null) {
            Toast.makeText(context, enabled ? "Panic hide is on: flip the phone face down"
                    : "Panic hide is off", Toast.LENGTH_SHORT).show();
        }
    }

    private static void onPanic() {
        doLock();
        dismissPanic();
        try {
            if (app != null) {
                Object service = app.getSystemService(Context.NOTIFICATION_SERVICE);
                if (service instanceof android.app.NotificationManager) {
                    ((android.app.NotificationManager) service).cancelAll();
                }
            }
        } catch (Throwable ignored) {
        }
        Activity activity = current.get();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        showPanic(activity);
    }

    private static void showPanic(final Activity activity) {
        try {
            final Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            LinearLayout root = new LinearLayout(activity);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setGravity(Gravity.CENTER);
            root.setBackgroundColor(Color.BLACK);
            root.setPadding(dp(activity, 24), dp(activity, 24), dp(activity, 24), dp(activity, 24));

            TextView mark = text(activity, "\u2022", 40, COLOR_MUTED, false);
            root.addView(mark);

            TextView note = text(activity, "Nothing here", 16, COLOR_MUTED, false);
            LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            noteParams.topMargin = dp(activity, 12);
            root.addView(note, noteParams);

            root.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismissPanic();
                }
            });
            dialog.setContentView(root);
            dialog.setCanceledOnTouchOutside(true);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(Color.BLACK));
                window.addFlags(WindowManager.LayoutParams.FLAG_SECURE);
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            }
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override
                public void onDismiss(DialogInterface d) {
                    if (panicUi == dialog) {
                        panicUi = null;
                    }
                }
            });
            panicUi = dialog;
            dialog.show();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            }
            MAIN.removeCallbacks(PANIC_DISMISS);
            MAIN.postDelayed(PANIC_DISMISS, 30000L);
        } catch (Throwable ignored) {
        }
    }

    private static void dismissPanic() {
        MAIN.removeCallbacks(PANIC_DISMISS);
        Dialog dialog = panicUi;
        panicUi = null;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Throwable ignored) {
            }
        }
    }

    // ------------------------------------------------------------------ lock

    private static void doLock() {
        boolean was = unlocked;
        unlocked = false;
        authenticating = false;
        MAIN.removeCallbacks(LOCK_TASK);
        dismissUi();
        if (was && resumed > 0) {
            refreshInbox();
        }
    }

    private static void scheduleLock() {
        MAIN.removeCallbacks(LOCK_TASK);
        MAIN.postDelayed(LOCK_TASK, UNLOCK_MILLIS);
    }

    // ------------------------------------------------------------------ auth

    private static void unlock(final Activity activity, final Runnable onSuccess) {
        if (unlocked) {
            if (onSuccess != null) {
                onSuccess.run();
            }
            return;
        }
        android.app.KeyguardManager keyguard =
                (android.app.KeyguardManager) activity.getSystemService(Context.KEYGUARD_SERVICE);
        if (keyguard != null && !keyguard.isDeviceSecure()) {
            toast(activity, "Set a screen lock or fingerprint on this phone first");
            return;
        }
        authenticating = true;
        if (resumed <= 0) {
            current = new WeakReference<>(activity);
            resumed = 1;
        }
        try {
            BiometricPrompt.Builder builder = new BiometricPrompt.Builder(activity)
                    .setTitle("Chat vault")
                    .setSubtitle("Unlock your hidden chats");
            if (Build.VERSION.SDK_INT >= 30) {
                builder.setAllowedAuthenticators(0x00FF | 0x8000);
            } else if (Build.VERSION.SDK_INT == 29) {
                builder.setDeviceCredentialAllowed(true);
            } else {
                builder.setNegativeButton("Cancel", activity.getMainExecutor(),
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                authenticating = false;
                            }
                        });
            }
            BiometricPrompt prompt = builder.build();
            prompt.authenticate(new CancellationSignal(), activity.getMainExecutor(),
                    new BiometricPrompt.AuthenticationCallback() {
                        @Override
                        public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                            authenticating = false;
                            unlocked = true;
                            scheduleLock();
                            toast(activity, "Chat vault unlocked for two minutes");
                            if (onSuccess != null) {
                                onSuccess.run();
                            }
                        }

                        @Override
                        public void onAuthenticationError(int errorCode, CharSequence errString) {
                            authenticating = false;
                            if (errorCode != 10 && errString != null) {
                                toast(activity, String.valueOf(errString));
                            }
                        }

                        @Override
                        public void onAuthenticationFailed() {
                        }
                    });
        } catch (Throwable error) {
            authenticating = false;
            toast(activity, "Can't open the lock: " + error.getMessage());
        }
    }

    // ------------------------------------------------------------------ ui

    private static void showUi() {
        Activity activity = current.get();
        if (activity == null || activity.isFinishing()) {
            toast(app, "Open Messenger first, then long-press a chat");
            return;
        }
        dismissUi();
        buildUi(activity);
    }

    private static void buildUi(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

            ScrollView scroller = new ScrollView(activity);
            scroller.setFillViewport(true);
            scroller.setBackgroundColor(COLOR_BG);

            LinearLayout root = new LinearLayout(activity);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setPadding(dp(activity, 22), dp(activity, 22), dp(activity, 22), dp(activity, 18));
            scroller.addView(root, new ScrollView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            root.addView(text(activity, "Chat vault", 24, COLOR_TEXT, true));

            TextView status = text(activity, unlocked
                            ? "Unlocked for a short while. Vault chats show in your list again."
                            : "Locked. Vault chats stay out of your list, search and notifications.",
                    14, COLOR_MUTED, false);
            LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            statusParams.topMargin = dp(activity, 6);
            root.addView(status, statusParams);

            if (unlocked) {
                Map<String, String> entries = entries();
                if (entries.isEmpty()) {
                    LinearLayout.LayoutParams emptyParams = new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    emptyParams.topMargin = dp(activity, 16);
                    root.addView(text(activity, "No chats in the vault yet. Long-press a chat and pick Move to vault.",
                            15, COLOR_TEXT, false), emptyParams);
                } else {
                    for (Map.Entry<String, String> entry : entries.entrySet()) {
                        addEntryRow(activity, root, entry.getKey(), entry.getValue());
                    }
                }
            }

            LinearLayout buttons = new LinearLayout(activity);
            buttons.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams buttonsParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            buttonsParams.topMargin = dp(activity, 18);
            root.addView(buttons, buttonsParams);

            if (unlocked) {
                addButton(activity, buttons, "Lock now", COLOR_ACCENT, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        doLock();
                        dismissUi();
                        refreshInbox();
                    }
                });
            } else {
                addButton(activity, buttons, "Unlock with PIN or fingerprint", COLOR_ACCENT,
                        new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                unlock(activity, new Runnable() {
                                    @Override
                                    public void run() {
                                        refreshInbox();
                                        dismissUi();
                                        buildUi(activity);
                                    }
                                });
                            }
                        });
            }

            addButton(activity, buttons, panicEnabled() ? "Panic hide: on" : "Panic hide: off",
                    panicEnabled() ? COLOR_DANGER : COLOR_CARD, new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            setPanic(!panicEnabled());
                            dismissUi();
                            buildUi(activity);
                        }
                    });

            addButton(activity, buttons, "Close", COLOR_CARD, new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismissUi();
                }
            });

            dialog.setContentView(scroller);
            dialog.setCanceledOnTouchOutside(true);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(COLOR_BG));
                window.addFlags(WindowManager.LayoutParams.FLAG_SECURE);
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setGravity(Gravity.CENTER);
            }
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override
                public void onDismiss(DialogInterface d) {
                    if (ui == dialog) {
                        ui = null;
                    }
                }
            });
            ui = dialog;
            dialog.show();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            }
        } catch (Throwable error) {
            toast(activity, "Can't open the vault: " + error.getMessage());
        }
    }

    private static void addEntryRow(final Activity activity, LinearLayout root,
                                    final String key, String name) {
        LinearLayout row = new LinearLayout(activity);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setBackgroundColor(COLOR_CARD);
        row.setPadding(dp(activity, 12), dp(activity, 10), dp(activity, 8), dp(activity, 10));
        LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rowParams.topMargin = dp(activity, 10);

        TextView label = text(activity, name + "\n" + key, 14, COLOR_TEXT, false);
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        row.addView(label, labelParams);

        Button remove = new Button(activity);
        remove.setText("Remove");
        remove.setAllCaps(false);
        remove.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        remove.setTextColor(COLOR_DANGER);
        remove.setBackgroundColor(Color.TRANSPARENT);
        remove.setPadding(dp(activity, 8), dp(activity, 4), dp(activity, 8), dp(activity, 4));
        remove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                remove(key);
                refreshInbox();
                dismissUi();
                buildUi(activity);
            }
        });
        row.addView(remove);

        root.addView(row, rowParams);
    }

    private static void addButton(Activity activity, LinearLayout parent, String label, int color,
                                  View.OnClickListener listener) {
        Button button = new Button(activity);
        button.setText(label);
        button.setAllCaps(false);
        button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        button.setTextColor(COLOR_TEXT);
        button.setBackgroundColor(color);
        button.setPadding(dp(activity, 14), dp(activity, 10), dp(activity, 14), dp(activity, 10));
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(activity, 8);
        parent.addView(button, params);
    }

    private static TextView text(Context context, String value, int sizeSp, int color, boolean bold) {
        TextView view = new TextView(context);
        view.setText(value);
        view.setTextSize(TypedValue.COMPLEX_UNIT_SP, sizeSp);
        view.setTextColor(color);
        if (bold) {
            view.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        }
        return view;
    }

    private static int dp(Context context, int value) {
        return (int) (value * context.getResources().getDisplayMetrics().density + 0.5f);
    }

    private static void dismissUi() {
        Dialog dialog = ui;
        ui = null;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Throwable ignored) {
            }
        }
    }

    private static void toast(Context context, String message) {
        if (context == null) {
            return;
        }
        try {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        } catch (Throwable ignored) {
        }
    }
}
