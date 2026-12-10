package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;

import java.util.List;

/**
 * "Cube dissolve" transition between the chat list and a chat.
 *
 * <p>Messenger draws the chat list in {@code com.facebook.messenger.neue.MainActivity} and shows a
 * chat as a {@code MsysThreadViewFragment} inside that same activity. A real shared-element morph
 * between the two screens is not possible without touching the Litho row internals, so this
 * implementation snapshots the outgoing window, slices it into a grid of cubes and blows the cubes
 * apart while the incoming window is already drawn underneath.</p>
 *
 * <p>The snapshot is taken with {@link PixelCopy} (which can read hardware bitmaps) either when the
 * host activity leaves (Settings / Studio / notification deep links) or when the chat fragment
 * pauses after a tap on the row / back button, and it is replayed in {@code onActivityResumed} of
 * the next activity or from the fragment lifecycle hooks.</p>
 */
public final class CubeDissolve {

    private static final String TAG = "MessengerLM";

    static final String PREFS = "hushmessenger";

    public static final String KEY_ENABLED = "cube_enabled";
    public static final String KEY_ENTER = "cube_enter";
    public static final String KEY_EXIT = "cube_exit";
    public static final String KEY_DURATION = "cube_duration";
    public static final String KEY_SIZE = "cube_size";
    public static final String KEY_SPREAD = "cube_spread";
    public static final String KEY_DUST = "cube_dust";
    public static final String KEY_ALL = "cube_all";
    /** Suck the fragments into the place that was tapped (chat row / back button). */
    public static final String KEY_SUCK = "cube_suck";
    /** Suction shape: 0 = spiral (xoáy), 1 = square (vuông / thẳng vào đích). */
    public static final String KEY_SUCK_SHAPE = "cube_suck_shape";
    /** Message recall animation: recall for everyone reassembles, delete for me shatters. */
    public static final String KEY_RECOVER = "cube_recover";
    /**
     * Exit trigger: 0 = animate from {@code onPause} with a synchronous screenshot (default),
     * 1 = animate on the back-arrow tap itself. Applies immediately, no restart.
     */
    public static final String KEY_EXIT_MODE = "cube_exit_mode";

    public static final int DEFAULT_DURATION = 460;
    public static final int DEFAULT_SIZE = 26;
    public static final int DEFAULT_SPREAD = 55;

    /** Snapshot older than this is not replayed; it means the app was simply backgrounded. */
    private static final long MAX_AGE_MS = 2500L;

    /** With "every screen" on, a cold chat can take several seconds to resume: allow more time. */
    private static final long MAX_AGE_ALL_MS = 15000L;

    /** A touch older than this is not used as the suction target (it was not the tap that navigated). */
    private static final long TOUCH_MAX_AGE_MS = 4000L;

    private static boolean installed;

    /** Ready-to-replay snapshot, kept strongly until it is consumed or replaced. */
    private static Bitmap lastBitmap;
    private static String lastClass = "";
    private static boolean lastThread;
    private static long lastAt;
    private static Target lastTarget;

    /** Last ACTION_DOWN recorded through the window callback of the list / chat activity. */
    private static String touchClass = "";
    private static float touchXNorm;
    private static float touchYNorm;
    private static long touchAt;

    /**
     * Screenshot grabbed when a gesture starts. The chat list and a chat are two fragments of
     * MainActivity in this build, so the activity never pauses: the snapshot has to be taken at
     * the tap that opens/closes the chat instead.
     */
    private static Bitmap tapBitmap;
    private static Target tapTarget;
    private static long tapAt;
    private static long tapToken;
    private static boolean tapInFlight;
    /** The pending snapshot came from a tap on the chat list, so it should open a chat. */
    private static boolean pendingEnter;
    /** The chat fragment is showing; taps inside it are exit candidates. */
    private static boolean chatOpen;
    /** Throttles in-chat captures so a scroll does not request a full-window copy per frame. */
    private static long lastTapCaptureAt;
    /**
     * Separate throttle for the chat list: sharing one timestamp with the in-chat captures made
     * the list tap that re-opens the same chat get skipped, so the enter dissolve never fired.
     */
    private static long lastListCaptureAt;
    /** When the exit dissolve was already started from the back tap, so the pause must not replay it. */
    private static long exitPlayedAt;
    /** The PixelCopy fallback for the exit screenshot is still running. */
    private static boolean exitCopyInFlight;
    /** Last onChatPaused timestamp; both hooked thread fragments pause together. */
    private static long lastPauseAt;

    /** When the chat currently on screen became visible. */
    private static long chatVisibleAt;
    /**
     * A chat has to stay visible this long before its pause counts as a real exit. Messenger
     * pauses the thread fragment while the list -> chat transaction is still settling, and that
     * pause used to replay the snapshot as an exit dissolve straight on top of the enter one.
     */
    private static final long MIN_CHAT_VISIBLE_MS = 600L;
    /** No exit dissolve while the enter dissolve is still on screen. */
    private static final long MIN_EXIT_AFTER_ENTER_MS = 600L;
    /** When the enter dissolve last started. */
    private static long enterPlayedAt;
    /** The pending tap snapshot was captured with a chat on screen (so it is an exit snapshot). */
    private static boolean tapFromChat;
    /**
     * Owner of the in-flight tap capture. Before this, any capture whose token had been
     * superseded returned without clearing {@code tapInFlight}, which wedged every following
     * tap for the rest of the activity's life: the dissolve simply stopped firing.
     */
    private static long tapCaptureToken;
    /** Sequence for the exit PixelCopy fallback; it must not invalidate the tap capture token. */
    private static long exitCopySeq;
    /** Effect view currently on screen, so two transitions can never stack on top of each other. */
    private static java.lang.ref.WeakReference<View> activeEffect =
            new java.lang.ref.WeakReference<View>(null);
    private static Bitmap activeEffectBitmap;
    private static String activeEffectKind = "";

    /** A chat fragment resumed while the tap snapshot was still being copied. */
    private static java.lang.ref.WeakReference<Activity> waitingChat =
            new java.lang.ref.WeakReference<Activity>(null);

    /** When a chat fragment last resumed; a pause followed by a resume is a chat switch, not an exit. */
    private static long chatResumedAt;

    /**
     * When the host activity last resumed and which one it was. Messenger also resumes a cached
     * thread fragment when the chat list comes back to the foreground (no chat on screen), and
     * treating that as "a chat is open" left {@code chatOpen} raised on the list: the next row tap
     * was then read as an in-chat tap, so the enter dissolve never fired on the second visit.
     */
    private static long activityResumedAt;
    private static String activityResumedName = "";

    /**
     * The chat exit dissolve owns the screen until this timestamp. Messenger fires a burst of
     * incidental activity resumes right after the thread fragment pops (intent handlers, thread
     * settings); each of them used to play its own dissolve and supersede the exit one, which is
     * why leaving a chat looked like it had no back animation at all.
     */
    private static long chatExitUntil;

    // ---------------------------------------------------------------- message recall
    /**
     * The thread's message list is watched from the outside: the shipped APK obfuscates
     * {@code RecyclerView}'s adapter API, so the mod cannot register an adapter observer. Instead
     * the visible rows are sampled while a chat is open. A row whose text turns into a tombstone
     * ("recall for everyone") is animated twice, a row that disappears right after a tap
     * ("delete for me") shatters like Telegram.
     */
    private static java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> recallList =
            new java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView>(null);
    private static java.lang.ref.WeakReference<Activity> recallActivity =
            new java.lang.ref.WeakReference<Activity>(null);
    private static android.view.ViewTreeObserver.OnPreDrawListener recallPoller;
    /** Row effect currently on screen (shatter / reassemble). */
    private static java.lang.ref.WeakReference<View> activeRowEffect =
            new java.lang.ref.WeakReference<View>(null);
    /** Last seen state of every visible message row, keyed by the row view itself. */
    private static final java.util.HashMap<View, RecallRow> recallRows =
            new java.util.HashMap<View, RecallRow>();
    private static long lastRecallPollAt;
    private static long lastRecallAt;
    /**
     * Tombstone vocabulary (vi + en), written without diacritics and padded with spaces: texts
     * are normalised by {@link #matchForm} and matched as whole words, so "da go" no longer fires
     * on "da gói". A tombstone needs one verb and one noun ("unsent a message", "đã gỡ một tin
     * nhắn"). To support another language add its words to both arrays.
     */
    private static final String[] RECALL_VERBS = {
            " thu hoi ", " da go ", " unsent ", " unsend ", " recalled ", " removed "
    };
    private static final String[] RECALL_NOUNS = {
            " tin nhan ", " message ", " messages "
    };
    /** Receipts and indicators that come and go next to messages but are not messages. */
    private static final String[] STATUS_WORDS = {
            " seen ", " delivered ", " sent ", " typing ", " da xem ", " da gui ", " da nhan ",
            " dang nhap ", " active now ", " dang hoat dong "
    };
    /** How often the visible rows are compared; cheap enough to run while typing. */
    private static final long RECALL_POLL_MS = 120L;
    /**
     * A row that vanished without a tombstone is only a "delete for me" when the user touched
     * the screen this recently (long press -> menu -> confirm takes a few seconds).
     */
    private static final long RECALL_DELETE_GAP_MS = 10000L;
    /** The list must have stood still this long before a change is believed. */
    private static final long RECALL_STILL_MS = 260L;
    /** A finger drag (and the fling after it) this recent means "scrolling", never "deleted". */
    private static final long RECALL_DRAG_MS = 700L;
    /** Rows that move more than this between two polls count as scrolling. */
    private static final int RECALL_SHIFT_PX = 3;
    /** Upper bound for the row pictures kept for the shatter phase. */
    private static final long RECALL_BITMAP_BUDGET = 12L * 1024L * 1024L;
    /** Longest side of a cached row picture. */
    private static final float RECALL_BITMAP_MAX_SIDE = 512f;
    /** A tombstone is a short line; longer rows are ordinary messages that quote the words. */
    private static final int RECALL_TEXT_MAX = 160;
    private static long recallTouchAt;
    private static long recallDragAt;
    private static long recallMotionAt;
    private static Rect recallListBounds;

    /** A PixelCopy request is still running; the next resumed activity waits for it. */
    private static boolean copyInFlight;
    private static long copyToken;
    private static android.content.res.Resources lastResources;

    private static java.lang.ref.WeakReference<Activity> waitingActivity =
            new java.lang.ref.WeakReference<Activity>(null);

    // Diagnostics shown in MessengerLM Studio.
    private static String lastPauseInfo = "";
    private static String lastResumeInfo = "";
    private static String lastDecision = "none";
    private static String lastPlayInfo = "";
    private static String lastPlayKind = "";
    private static long lastPlayAt;
    private static String copyError = "";
    private static int failures;
    private static int copyOk;
    private static int copyFail;

    /** Ring buffer of transition events; survives a Studio visit so the chat run stays visible. */
    private static final String[] history = new String[160];
    private static int historyNext;
    private static long historyStart = SystemClock.elapsedRealtime();

    /** Toggle values read once at startup: like the other features, changing them needs a restart. */
    private static boolean bootLoaded;
    private static boolean bootEnabled = true;
    private static boolean bootEnter = true;
    private static boolean bootExit = true;
    private static boolean bootDust = true;
    private static boolean bootAll = true;
    private static boolean bootSuck = true;
    private static String appProcess = "?";

    private static void log(String event) {
        history[historyNext % history.length] =
                ((SystemClock.elapsedRealtime() - historyStart) / 100) / 10f + "s " + event;
        historyNext++;
    }

    private static String simple(Activity activity) {
        String value = name(activity);
        int dot = value.lastIndexOf('.');
        return dot < 0 ? value : value.substring(dot + 1);
    }

    private CubeDissolve() {
    }

    // ------------------------------------------------------------------ setup

    public static void install(Application application) {
        if (application == null || installed) {
            return;
        }
        SharedPreferences boot = prefs(application);
        bootEnabled = boot.getBoolean(KEY_ENABLED, true);
        bootEnter = boot.getBoolean(KEY_ENTER, true);
        bootExit = boot.getBoolean(KEY_EXIT, true);
        bootDust = boot.getBoolean(KEY_DUST, true);
        bootAll = boot.getBoolean(KEY_ALL, true);
        bootSuck = boot.getBoolean(KEY_SUCK, true);
        try {
            appProcess = application.getProcessName();
        } catch (Throwable ignored) {
        }
        bootLoaded = true;
        installed = true;
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                log("create " + simple(activity));
            }

            @Override
            public void onActivityStarted(Activity activity) {
                log("start " + simple(activity));
            }

            @Override
            public void onActivityResumed(Activity activity) {
                try {
                    activityResumedAt = SystemClock.uptimeMillis();
                    activityResumedName = name(activity);
                    // Watch touches on the two screens we animate so the dissolve can be pulled
                    // into the chat row that was pressed / the back button in the chat header.
                    observeTouches(activity);
                    if (copyInFlight) {
                        waitingActivity = new java.lang.ref.WeakReference<Activity>(activity);
                        log("resume " + simple(activity) + " (copy in flight)");
                        if (isThread(activity) || isList(activity)) {
                            lastResumeInfo = name(activity) + " thread=" + isThread(activity)
                                    + " (waiting for snapshot)";
                        }
                        return;
                    }
                    replay(activity);
                } catch (Throwable error) {
                    failure("resume", error);
                }
            }

            @Override
            public void onActivityPaused(Activity activity) {
                try {
                    snapshot(activity);
                } catch (Throwable error) {
                    failure("pause", error);
                }
            }

            @Override
            public void onActivityStopped(Activity activity) {
                log("stop " + simple(activity));
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
                log("destroy " + simple(activity));
            }
        });
    }

    // ------------------------------------------------------------------ lifecycle

    private static void snapshot(Activity activity) {
        if (activity == null) {
            return;
        }
        if (SystemClock.uptimeMillis() < chatExitUntil) {
            // The chat exit dissolve is already animating this transition. Storing the chat
            // screenshot here made the next resume replay a stale chat picture on top of the
            // list, which reads as "it jumped back to the chat and left again on its own".
            log("pause " + simple(activity) + " (chat exit playing)");
            discardTap();
            stopObserving(activity);
            return;
        }
        // The activity is leaving; a tap snapshot is only for fragment transitions inside it.
        discardTap();
        boolean thread = isThread(activity);
        boolean list = isList(activity);
        lastPauseInfo = name(activity) + " thread=" + thread + " list=" + list;
        log("pause " + simple(activity) + (thread ? " thread" : list ? " list" : ""));
        if (!enabled(activity)) {
            return;
        }
        if (!thread && !list && !allScreens(activity)) {
            return;
        }
        Target target = null;
        if (suckEnabled(activity)) {
            if (thread) {
                target = backTarget(activity);
            } else if (list) {
                target = listTarget(activity);
            }
        }
        stopObserving(activity);
        startCapture(activity, thread, target);
    }

    private static void startCapture(final Activity activity, final boolean thread,
                                     final Target target) {
        final String className = name(activity);
        final long token = ++copyToken;
        final long startedAt = SystemClock.uptimeMillis();
        Bitmap bitmap = null;
        try {
            View decor = activity.getWindow().getDecorView();
            int width = decor.getWidth();
            int height = decor.getHeight();
            if (width < 32 || height < 32) {
                copyError = "decor " + width + "x" + height;
                log("skip decor " + width + "x" + height);
                return;
            }
            float scale = Math.min(1f, 1280f / Math.max(width, height));
            int bitmapWidth = Math.max(1, Math.round(width * scale));
            int bitmapHeight = Math.max(1, Math.round(height * scale));
            bitmap = Bitmap.createBitmap(bitmapWidth, bitmapHeight, Bitmap.Config.ARGB_8888);
            try {
                Drawable background = decor.getBackground();
                bitmap.eraseColor(background instanceof ColorDrawable
                        ? ((ColorDrawable) background).getColor() : Color.BLACK);
            } catch (Throwable ignored) {
                bitmap.eraseColor(Color.BLACK);
            }

            final Bitmap destination = bitmap;
            copyInFlight = true;
            copyError = "";
            PixelCopy.request(activity.getWindow(), destination,
                    new PixelCopy.OnPixelCopyFinishedListener() {
                        @Override
                        public void onPixelCopyFinished(int result) {
                            if (token != copyToken) {
                                recycle(destination);
                                return;
                            }
                            copyInFlight = false;
                            if (result == PixelCopy.SUCCESS) {
                                copyOk++;
                                log("copy ok " + destination.getWidth() + "x"
                                        + destination.getHeight());
                                store(destination, className, thread, startedAt, target);
                            } else {
                                copyFail++;
                                copyError = "PixelCopy " + result;
                                log("copy fail code=" + result);
                                recycle(destination);
                                Bitmap fallback = captureLegacy(activity);
                                if (fallback != null) {
                                    store(fallback, className, thread, startedAt, target);
                                }
                            }
                            flushWaiting();
                        }
                    }, new Handler(Looper.getMainLooper()));
        } catch (Throwable error) {
            copyInFlight = false;
            copyError = describe(error);
            log("copy throw " + copyError);
            recycle(bitmap);
            Bitmap fallback = captureLegacy(activity);
            if (fallback != null) {
                store(fallback, className, thread, startedAt, target);
            }
            flushWaiting();
        }
    }

    private static void flushWaiting() {
        Activity activity = waitingActivity.get();
        waitingActivity = new java.lang.ref.WeakReference<Activity>(null);
        if (activity != null && !activity.isFinishing()) {
            replay(activity);
        }
    }

    private static void replay(Activity activity) {
        if (activity == null) {
            return;
        }
        if (SystemClock.uptimeMillis() < chatExitUntil) {
            // A dissolve from the chat is still running and it is the right animation for this
            // transition. Playing the stored snapshot here removed it from the screen ("no back
            // effect when the thread closes") and replaced it with an unrelated burst.
            Bitmap pending = lastBitmap;
            lastBitmap = null;
            lastTarget = null;
            lastClass = "";
            lastThread = false;
            lastAt = 0L;
            recycle(pending);
            lastDecision = "chat exit playing";
            log("resume " + simple(activity) + " -> skipped (chat exit playing)");
            return;
        }
        boolean thread = isThread(activity);
        boolean list = isList(activity);
        boolean all = allScreens(activity);
        lastResumeInfo = name(activity) + " thread=" + thread + " list=" + list;
        if (!thread && !list && !all) {
            // Unrelated screen and "every screen" is off. Keep the pending snapshot so the last
            // real chat transition stays visible in diagnostics; the age check drops it later.
            lastDecision = "ignored screen";
            log("resume " + simple(activity) + " -> ignored screen");
            return;
        }

        Bitmap bitmap = lastBitmap;
        Target target = lastTarget;
        String previous = lastClass;
        boolean previousThread = lastThread;
        long age = lastAt == 0L ? -1L : SystemClock.uptimeMillis() - lastAt;
        lastBitmap = null;
        lastTarget = null;
        lastClass = "";
        lastThread = false;
        lastAt = 0L;

        String decision;
        long maxAge = all ? MAX_AGE_ALL_MS : MAX_AGE_MS;
        if (bitmap == null || bitmap.isRecycled()) {
            decision = "no snapshot";
        } else if (age > maxAge) {
            decision = "stale " + age + "ms";
        } else if (!enabled(activity)) {
            decision = "disabled";
        } else if (all && list && name(activity).equals(previous)) {
            // Same list screen again (app start, config change): dissolving it into itself is noise.
            decision = "same screen";
        } else if (all) {
            decision = "played";
        } else if (thread == previousThread) {
            decision = "same kind previous=" + shortName(previous);
        } else if (thread && !isListName(previous)) {
            decision = "previous not list: " + shortName(previous);
        } else if (!thread && !exitEnabled(activity)) {
            decision = "exit disabled";
        } else if (thread && !enterEnabled(activity)) {
            decision = "enter disabled";
        } else {
            decision = "played";
        }

        lastDecision = decision;
        log("resume " + simple(activity) + " -> " + decision);
        if (!"played".equals(decision)) {
            recycle(bitmap);
            return;
        }
        play(activity, bitmap, target);
    }

    private static String shortName(String className) {
        if (className == null) {
            return "?";
        }
        int dot = className.lastIndexOf('.');
        return dot < 0 ? className : className.substring(dot + 1);
    }

    private static void store(Bitmap bitmap, String className, boolean thread, long startedAt,
                              Target target) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Bitmap old = lastBitmap;
        lastBitmap = bitmap;
        lastClass = className;
        lastThread = thread;
        lastAt = startedAt;
        lastTarget = target;
        if (old != null && old != bitmap) {
            recycle(old);
        }
        log("stored " + shortName(className) + " " + bitmap.getWidth() + "x" + bitmap.getHeight()
                + (target == null ? "" : " target=" + target));
    }

    private static boolean isThread(Activity activity) {
        return name(activity).contains("ThreadViewActivity");
    }

    private static boolean isList(Activity activity) {
        return isListName(name(activity));
    }

    private static boolean isListName(String name) {
        return name != null && (name.endsWith("neue.MainActivity") || name.endsWith("MainActivity"));
    }

    private static String name(Activity activity) {
        return activity == null ? "null" : activity.getClass().getName();
    }

    // ------------------------------------------------------------------ suction target

    /** A point in the outgoing snapshot (normalised 0..1) that the fragments collapse into. */
    static final class Target {

        final float x;
        final float y;
        final String source;

        Target(float x, float y, String source) {
            this.x = clamp01(x);
            this.y = clamp01(y);
            this.source = source;
        }

        @Override
        public String toString() {
            return Math.round(x * 100f) + "%," + Math.round(y * 100f) + "% " + source;
        }
    }

    /** Last touch on the chat list is the row that was pressed. */
    private static Target listTarget(Activity activity) {
        if (recentTouch(activity)) {
            return new Target(touchXNorm, touchYNorm, "row tap");
        }
        return null;
    }

    /**
     * Leaving a chat: the fragments are pulled into the back button. When the user pressed the
     * in-app back arrow we know its exact position; for a system back gesture the view tree is
     * scanned for the top-left button and, if that fails, a corner estimate is used.
     */
    private static Target backTarget(Activity activity) {
        if (recentTouch(activity) && touchXNorm < 0.20f
                && touchYNorm < statusBarNorm(activity) + 0.12f) {
            return new Target(touchXNorm, touchYNorm, "back tap");
        }
        Target scanned = findBackView(activity);
        if (scanned != null) {
            return scanned;
        }
        float density = activity.getResources().getDisplayMetrics().density;
        View decor = activity.getWindow().getDecorView();
        float width = Math.max(1, decor.getWidth());
        float height = Math.max(1, decor.getHeight());
        return new Target(30f * density / width,
                (statusBarPx(activity) + 28f * density) / height, "corner");
    }

    private static boolean recentTouch(Activity activity) {
        return touchAt != 0L
                && SystemClock.uptimeMillis() - touchAt <= TOUCH_MAX_AGE_MS
                && name(activity).equals(touchClass);
    }

    /** The top-left strip that holds the chat back arrow (also used by the tap-driven exit). */
    private static boolean inBackZone(Activity activity, float x, float y) {
        try {
            View decor = activity.getWindow().getDecorView();
            int width = decor.getWidth();
            int height = decor.getHeight();
            if (width <= 0 || height <= 0) {
                return false;
            }
            float top = Math.max(0.10f, statusBarNorm(activity) + 0.12f);
            return x / width < 0.22f && y / height < top;
        } catch (Throwable ignored) {
            return false;
        }
    }

    /** Small clickable / labelled view in the top-left corner: the chat back button. */
    private static Target findBackView(Activity activity) {
        try {
            View decor = activity.getWindow().getDecorView();
            int width = decor.getWidth();
            int height = decor.getHeight();
            if (width < 32 || height < 32) {
                return null;
            }
            float density = activity.getResources().getDisplayMetrics().density;
            Scan scan = new Scan(decor, width, height,
                    statusBarPx(activity) + 0.14f * height,
                    Math.max(16f, 18f * density), 100f * density);
            scan.walk(decor, 0);
            return scan.best;
        } catch (Throwable error) {
            log("back scan fail " + describe(error));
            return null;
        }
    }

    private static final class Scan {

        private final int width;
        private final int height;
        private final float maxY;
        private final float minSize;
        private final float maxSize;
        private final int[] location = new int[2];
        private final int[] rootLocation = new int[2];
        private int visited;
        Target best;
        private float bestScore = Float.MAX_VALUE;

        Scan(View root, int width, int height, float maxY, float minSize, float maxSize) {
            this.width = width;
            this.height = height;
            this.maxY = maxY;
            this.minSize = minSize;
            this.maxSize = maxSize;
            root.getLocationOnScreen(rootLocation);
        }

        void walk(View view, int depth) {
            if (view == null || visited >= 4000 || depth > 48) {
                return;
            }
            visited++;
            if (view.getVisibility() != View.VISIBLE) {
                return;
            }
            int viewWidth = view.getWidth();
            int viewHeight = view.getHeight();
            if (viewWidth <= 0 || viewHeight <= 0) {
                return;
            }
            view.getLocationOnScreen(location);
            float centerX = location[0] - rootLocation[0] + viewWidth / 2f;
            float centerY = location[1] - rootLocation[1] + viewHeight / 2f;
            if (centerY <= maxY && centerX < width * 0.22f) {
                boolean sized = viewWidth >= minSize && viewWidth <= maxSize
                        && viewHeight >= minSize && viewHeight <= maxSize;
                boolean named = isBackDescription(view.getContentDescription());
                if (named || (sized && view.isClickable())) {
                    // Prefer views in the header itself over small clickable items further down.
                    float score = named ? -1000f : centerY + centerX * 0.25f;
                    if (score < bestScore) {
                        bestScore = score;
                        best = new Target(centerX / width, centerY / height,
                                named ? "back view" : "back button");
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup group = (ViewGroup) view;
                int children = group.getChildCount();
                for (int i = 0; i < children; i++) {
                    walk(group.getChildAt(i), depth + 1);
                }
            }
        }

        private static boolean isBackDescription(CharSequence description) {
            if (description == null) {
                return false;
            }
            String value = description.toString().toLowerCase(java.util.Locale.US);
            return value.contains("back") || value.contains("up")
                    || value.contains("quay lại") || value.contains("trở lại")
                    || value.contains("đóng") || value.contains("close");
        }
    }

    private static float statusBarNorm(Activity activity) {
        View decor = activity.getWindow().getDecorView();
        return statusBarPx(activity) / (float) Math.max(1, decor.getHeight());
    }

    private static int statusBarPx(Context context) {
        try {
            Resources resources = context.getResources();
            int id = resources.getIdentifier("status_bar_height", "dimen", "android");
            if (id > 0) {
                return resources.getDimensionPixelSize(id);
            }
        } catch (Throwable ignored) {
        }
        return Math.round(24f * context.getResources().getDisplayMetrics().density);
    }

    private static float clamp01(float value) {
        return Math.max(0f, Math.min(1f, value));
    }

    /** Installs a pass-through window callback that records the last touch-down position. */
    private static void observeTouches(Activity activity) {
        if (!enabled(activity) || !suckEnabled(activity)) {
            return;
        }
        if (!isList(activity) && !isThread(activity)) {
            return;
        }
        try {
            Window window = activity.getWindow();
            Window.Callback current = window.getCallback();
            if (current == null || current instanceof TouchRecorder) {
                return;
            }
            window.setCallback(new TouchRecorder(activity, window, current));
        } catch (Throwable error) {
            log("touch hook fail " + describe(error));
        }
    }

    /** Restores the original window callback while the activity is paused. */
    private static void stopObserving(Activity activity) {
        try {
            Window window = activity.getWindow();
            Window.Callback current = window.getCallback();
            if (current instanceof TouchRecorder) {
                window.setCallback(((TouchRecorder) current).delegate);
            }
        } catch (Throwable ignored) {
        }
    }

    private static void noteTouch(Activity activity, float x, float y) {
        try {
            View decor = activity.getWindow().getDecorView();
            int width = decor.getWidth();
            int height = decor.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            touchXNorm = clamp01(x / width);
            touchYNorm = clamp01(y / height);
            touchClass = name(activity);
            touchAt = SystemClock.uptimeMillis();
        } catch (Throwable ignored) {
        }
    }

    /** A scroll is not a navigation tap; drop the touch so the back button is not guessed from it. */
    private static void forgetTouch() {
        touchAt = 0L;
    }

    // ------------------------------------------------------------------ chat fragment

    /**
     * Called from the chat fragment's {@code onResume}. A chat is a fragment over MainActivity in
     * this build, so no activity pause ever happens: the outgoing screenshot is the one taken by
     * the tap that opened the chat.
     */
    public static void onChatResumed(final Activity activity) {
        if (activity == null) {
            return;
        }
        final long resumedAt = SystemClock.uptimeMillis();
        // Expire navigation evidence rather than letting an old row tap open a later chat.
        if (lastListCaptureAt != 0L && resumedAt - lastListCaptureAt > 1500L) {
            lastListCaptureAt = 0L;
            pendingEnter = false;
        }
        // Read the previous state before chatOpen is raised: it tells a list -> chat navigation
        // apart from a chat switch inside the thread screen.
        final boolean wasChatOpen = chatOpen;
        final long tapAge = tapAt == 0L ? -1L : resumedAt - tapAt;
        // Where the pending snapshot came from. A capture taken inside the thread must never be
        // replayed as a list -> chat dissolve; that is what put a dissolve on screen every time
        // Messenger re-resumed the cached thread fragment after a tap in the conversation.
        final boolean tapOrigin = tapFromChat;
        // Did the host activity resume in the same breath? Messenger resumes a cached thread
        // fragment when the list comes back to the foreground, and that resume is not a
        // navigation the user made.
        final boolean hostJustResumed = activityResumedAt != 0L
                && resumedAt - activityResumedAt < 350L
                && name(activity).equals(activityResumedName);
        chatResumedAt = resumedAt;
        // The message list may not be attached yet: bind its adapter observer once it is laid out.
        if (recallEnabled(activity)) {
            detachRowEffect();
            clearRecallRows();
            startRecallBinding(activity);
        } else {
            unbindRecall();
        }
        // A fresh enter cancels any exit bookkeeping from the previous screen.
        exitPlayedAt = 0L;
        lastPauseAt = 0L;
        // Replay the tap snapshot only for a list -> chat navigation. The timestamp of the last
        // list capture is used as a second signal because pendingEnter can be cleared by a pause
        // that Messenger dispatches while the fragment transaction is still running.
        final boolean recentListTap = lastListCaptureAt != 0L
                && resumedAt - lastListCaptureAt < 1500L;
        // No chat was on screen before this resume, so a tap captured on the list in the last
        // second and a half is the row that opened it. This is what the second visit to the same
        // thread was missing: pendingEnter had been cleared and lastListCaptureAt was still reset
        // by the pause, so the dissolve was skipped while another row still worked.
        final boolean recentTapSnapshot = !wasChatOpen && !tapOrigin
                && tapAge >= 0L && tapAge < 1500L;
        final boolean openingChat = pendingEnter || recentListTap || recentTapSnapshot;
        pendingEnter = false;
        if (!enabled(activity) || !enterEnabled(activity)) {
            // A chat is on screen even when the dissolve is disabled: the exit path relies on this
            // flag to know that a tap inside the thread could be the back arrow.
            chatOpen = true;
            chatVisibleAt = resumedAt;
            log("chat enter skipped (disabled)");
            return;
        }
        if (!openingChat) {
            // Only keep the chat "open" when it really was: a cached fragment resuming right after
            // the host activity came back must leave chatOpen down, otherwise the next row tap is
            // read as an in-chat tap (no capture on the list) and the enter dissolve never fires.
            chatOpen = wasChatOpen || !hostJustResumed;
            if (chatOpen) {
                chatVisibleAt = resumedAt;
            }
            log("chat enter skipped (no list tap)");
            return;
        }
        chatOpen = true;
        chatVisibleAt = resumedAt;
        if (SystemClock.uptimeMillis() - lastPlayAt < 120L && "exit".equals(lastPlayKind)) {
            log("chat enter skipped (exit still playing)");
            return;
        }
        if (tapInFlight) {
            waitingChat = new java.lang.ref.WeakReference<Activity>(activity);
            log("chat resume (tap copy in flight)");
            return;
        }
        Target target = tapTarget;
        Bitmap bitmap = takeTap(resumedAt,
                allScreens(activity) ? MAX_AGE_ALL_MS : MAX_AGE_MS, false);
        if (bitmap == null) {
            log("chat resume no snapshot");
            return;
        }
        log("chat enter " + simple(activity) + (target == null ? "" : " target=" + target));
        play(activity, bitmap, target, "enter");
    }

    /**
     * Called from the chat fragment's {@code onPause}. A pause also happens when a dialog opens
     * or the app goes to the background, so the snapshot is played only when the activity still
     * has focus and no other chat resumed in the meantime. The effect is attached synchronously
     * because posting it lets Messenger's navigation transaction cover the outgoing overlay.
     */
    public static void onChatPaused(final Activity activity) {
        if (activity == null) {
            return;
        }
        final long pausedAt = SystemClock.uptimeMillis();
        log("chat pause " + simple(activity) + " open=" + chatOpen
                + " focus=" + activity.hasWindowFocus()
                + (tapAt == 0L ? "" : " tapAge=" + (pausedAt - tapAt) + "ms"));
        if (lastPauseAt != 0L && pausedAt - lastPauseAt < 80L) {
            // Both hooked thread fragments pause for the same transition.
            log("chat pause duplicate");
            return;
        }
        lastPauseAt = pausedAt;
        chatOpen = false;
        // Do not erase a list-row tap here. Messenger can pause the cached thread fragment
        // as part of the same Fragment transaction that opens the next chat. If this callback
        // clears pendingEnter / lastListCaptureAt, the following onChatResumed() sees no evidence
        // of the row tap and the second visit to the same thread is silently skipped.
        final boolean recentListNavigation = lastListCaptureAt != 0L
                && pausedAt >= lastListCaptureAt
                && pausedAt - lastListCaptureAt < 1500L
                // Only preserve a row tap that the still-running enter animation has not
                // already consumed: a tap made before the current chat opened belongs to that
                // visit, keeping it would replay the row dissolve after a quick back-press.
                && (enterPlayedAt == 0L || lastListCaptureAt > enterPlayedAt);
        if (!recentListNavigation) {
            pendingEnter = false;
            lastListCaptureAt = 0L;
        }
        lastTapCaptureAt = 0L;
        if (!enabled(activity) || !exitEnabled(activity)) {
            log("chat exit skipped (disabled)");
            return;
        }
        if (exitPlayedAt != 0L && pausedAt - exitPlayedAt < 900L) {
            log("chat exit skipped (already played on back tap)");
            return;
        }
        // Messenger also pauses the thread fragment while the list -> chat transaction is still
        // settling. Replaying the snapshot there put an exit dissolve straight on top of the
        // enter one, which read as "the app jumped back to the chat list on its own".
        if (chatVisibleAt != 0L && pausedAt - chatVisibleAt < MIN_CHAT_VISIBLE_MS) {
            log("chat exit skipped (chat just opened, " + (pausedAt - chatVisibleAt) + "ms)");
            return;
        }
        if (enterPlayedAt != 0L && pausedAt - enterPlayedAt < MIN_EXIT_AFTER_ENTER_MS) {
            log("chat exit skipped (enter still fresh, "
                    + (pausedAt - enterPlayedAt) + "ms)");
            return;
        }
        if (waitingChat.get() != null) {
            log("chat exit skipped (enter still pending)");
            return;
        }
        final Target target = suckEnabled(activity) ? backTarget(activity) : null;
        // The window still shows the chat at this point, so draw it synchronously. The old
        // PixelCopy path could resolve after the fragment swap and animate the chat list instead,
        // and the extra 200 ms delay made the effect start on the wrong screen.
        Bitmap bitmap = takeTap(pausedAt, 1200L, true);
        String source = "tap";
        if (bitmap == null) {
            bitmap = captureLegacy(activity);
            source = "sync";
        }
        if (bitmap == null) {
            log("chat pause no sync snapshot, waiting for pixel copy");
            captureForExitCopy(activity, target, pausedAt, "pause");
            return;
        }
        // onPause is the last reliable point at which the chat's decor still belongs to the
        // outgoing screen. Posting this work to the next UI-loop turn allowed Messenger's
        // Fragment transaction / transparent helper Activity to win the race and cover the
        // overlay. Start synchronously on the lifecycle callback instead.
        if (bitmap.isRecycled()) {
            log("chat exit abandoned (snapshot recycled)");
            return;
        }
        if (!exitModeOnTap(activity) && !activity.hasWindowFocus()) {
            // Home, another app or the Studio on top: the chat is not being dismissed.
            log("chat exit abandoned (window not focused)");
            recycle(bitmap);
            return;
        }
        if (chatResumedAt > pausedAt) {
            log("chat exit abandoned (another chat)");
            recycle(bitmap);
            return;
        }
        if (enterPlayedAt > pausedAt) {
            log("chat exit abandoned (enter played since)");
            recycle(bitmap);
            return;
        }
        if (SystemClock.uptimeMillis() - lastPlayAt < 160L) {
            log("chat exit abandoned (already playing)");
            recycle(bitmap);
            return;
        }
        detachRowEffect();
        unbindRecall();
        log("chat exit (" + source + ") " + simple(activity)
                + (target == null ? "" : " target=" + target));
        exitPlayedAt = SystemClock.uptimeMillis();
        play(activity, bitmap, target, "exit");
    }

    /** Runs the exit dissolve on the back-arrow tap, before the fragment is popped. */
    private static void playExitOnTap(Activity activity, float x, float y) {
        if (!chatOpen || !enabled(activity) || !exitEnabled(activity)) {
            return;
        }
        long now = SystemClock.uptimeMillis();
        if (exitPlayedAt != 0L && now - exitPlayedAt < 900L) {
            return;
        }
        Target target = null;
        if (suckEnabled(activity)) {
            View decor = activity.getWindow().getDecorView();
            int width = Math.max(1, decor.getWidth());
            int height = Math.max(1, decor.getHeight());
            target = new Target(x / width, y / height, "back tap");
        }
        Bitmap bitmap = takeTap(now, 1500L, true);
        String source = "tap";
        if (bitmap == null) {
            bitmap = captureLegacy(activity);
            source = "sync";
        }
        if (bitmap == null) {
            log("chat exit tap no sync snapshot, waiting for pixel copy");
            captureForExitCopy(activity, target, now, "back tap");
            return;
        }
        exitPlayedAt = now;
        log("chat exit (back tap, " + source + ") "
                + simple(activity) + (target == null ? "" : " target=" + target));
        play(activity, bitmap, target, "exit");
    }

    /**
     * PixelCopy fallback for the exit screenshot. Used only when the synchronous draw fails, which
     * happens when the thread view contains a hardware bitmap (avatars / rounded images).
     */
    private static void captureForExitCopy(final Activity activity, final Target target,
                                           final long pausedAt, final String reason) {
        if (exitCopyInFlight) {
            log("chat exit copy already running");
            return;
        }
        final long token = ++exitCopySeq;
        final Bitmap bitmap;
        try {
            View decor = activity.getWindow().getDecorView();
            int width = decor.getWidth();
            int height = decor.getHeight();
            if (width < 32 || height < 32) {
                log("chat exit no decor " + width + "x" + height);
                return;
            }
            float scale = Math.min(1f, 1280f / Math.max(width, height));
            bitmap = Bitmap.createBitmap(Math.max(1, (int) Math.round(width * scale)),
                    Math.max(1, (int) Math.round(height * scale)), Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(Color.BLACK);
        } catch (Throwable error) {
            log("chat exit alloc fail " + describe(error));
            return;
        }
        exitCopyInFlight = true;
        PixelCopy.request(activity.getWindow(), bitmap,
                new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public void onPixelCopyFinished(int result) {
                        exitCopyInFlight = false;
                        if (result != PixelCopy.SUCCESS) {
                            recycle(bitmap);
                            log("chat exit copy fail code=" + result);
                            return;
                        }
                        if (token != exitCopySeq) {
                            recycle(bitmap);
                            log("chat exit copy abandoned (superseded)");
                            return;
                        }
                        if (chatResumedAt > pausedAt) {
                            recycle(bitmap);
                            log("chat exit copy abandoned (another chat)");
                            return;
                        }
                        if (!exitModeOnTap(activity) && !activity.hasWindowFocus()) {
                            recycle(bitmap);
                            log("chat exit copy abandoned (window not focused)");
                            return;
                        }
                        if (SystemClock.uptimeMillis() - lastPlayAt < 160L) {
                            recycle(bitmap);
                            log("chat exit copy abandoned (already playing)");
                            return;
                        }
                        exitPlayedAt = SystemClock.uptimeMillis();
                        log("chat exit (" + reason + ", copy) " + simple(activity)
                                + (target == null ? "" : " target=" + target));
                        play(activity, bitmap, target, "exit");
                    }
                }, new Handler(Looper.getMainLooper()));
    }

    /** Starts a snapshot for the next chat transition; called on touch-down / after a scroll. */
    private static void startTapCapture(Activity activity, float x, float y) {
        if (activity == null || !enabled(activity)) {
            return;
        }
        if (!isList(activity) && !isThread(activity)) {
            return;
        }
        if (tapInFlight) {
            log("tap capture skipped (in flight)");
            return;
        }
        try {
            View decor = activity.getWindow().getDecorView();
            int width = decor.getWidth();
            int height = decor.getHeight();
            if (width < 32 || height < 32) {
                return;
            }
            final long now = SystemClock.uptimeMillis();
            final boolean fromChat = chatOpen;
            if (fromChat) {
                // Inside a chat any tap is a potential back-button exit; always capture so the exit
                // has a fresh outgoing snapshot without depending on a hard-coded corner region.
                lastTapCaptureAt = now;
                pendingEnter = false;
            } else {
                if (now - lastListCaptureAt < 350L) {
                    log("tap capture skipped (list throttled)");
                    return;
                }
                lastListCaptureAt = now;
                pendingEnter = true;
            }
            float scale = Math.min(1f, 1280f / Math.max(width, height));
            int bitmapWidth = Math.max(1, Math.round(width * scale));
            int bitmapHeight = Math.max(1, Math.round(height * scale));
            final Bitmap bitmap = Bitmap.createBitmap(bitmapWidth, bitmapHeight,
                    Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(Color.BLACK);
            final long token = ++tapToken;
            final long startedAt = SystemClock.uptimeMillis();
            tapInFlight = true;
            tapCaptureToken = token;
            tapFromChat = fromChat;
            tapAt = startedAt;
            tapTarget = new Target(x / width, y / height, "screen tap");
            if (tapBitmap != null && tapBitmap != bitmap) {
                recycle(tapBitmap);
                tapBitmap = null;
            }
            PixelCopy.request(activity.getWindow(), bitmap,
                    new PixelCopy.OnPixelCopyFinishedListener() {
                        @Override
                        public void onPixelCopyFinished(int result) {
                            // The flag belongs to whoever owns the current capture. Releasing it
                            // unconditionally from a superseded copy is what used to leave
                            // tapInFlight stuck on true and kill every following dissolve.
                            if (tapCaptureToken == token) {
                                tapInFlight = false;
                                tapCaptureToken = 0L;
                            }
                            if (token != tapToken) {
                                recycle(bitmap);
                                log("tap copy abandoned (superseded)");
                                return;
                            }
                            if (result != PixelCopy.SUCCESS) {
                                recycle(bitmap);
                                waitingChat = new java.lang.ref.WeakReference<Activity>(null);
                                log("tap copy fail code=" + result);
                                return;
                            }
                            Activity waiting = waitingChat.get();
                            waitingChat = new java.lang.ref.WeakReference<Activity>(null);
                            if (waiting != null && !waiting.isFinishing()) {
                                if (!chatOpen) {
                                    // The chat was already dismissed while the copy was running.
                                    recycle(bitmap);
                                    log("chat enter abandoned (chat already closed)");
                                    return;
                                }
                                Target target = tapTarget;
                                tapTarget = null;
                                tapAt = 0L;
                                tapFromChat = false;
                                log("chat enter (copy done)");
                                play(waiting, bitmap, target, "enter");
                                return;
                            }
                            if (tapBitmap != null && tapBitmap != bitmap) {
                                recycle(tapBitmap);
                            }
                            tapBitmap = bitmap;
                            tapFromChat = fromChat;
                        }
                    }, new Handler(Looper.getMainLooper()));
        } catch (Throwable error) {
            tapInFlight = false;
            tapCaptureToken = 0L;
            tapFromChat = false;
            log("tap capture fail " + describe(error));
        }
    }

    /** Takes the pending tap snapshot when it is recent enough; the caller reads tapTarget first. */
    private static Bitmap takeTap(long now, long maxAge, boolean fromChat) {
        Bitmap bitmap = tapBitmap;
        long at = tapAt;
        boolean origin = tapFromChat;
        tapBitmap = null;
        tapTarget = null;
        tapAt = 0L;
        tapFromChat = false;
        if (bitmap == null) {
            return null;
        }
        // A snapshot of the wrong screen must not be replayed: a list picture shown while the
        // chat is on screen reads as "it went back on its own". A mismatch is tolerated only for
        // a capture taken moments ago, where the flag is stale but the picture is the right one.
        if (origin != fromChat && now - at > 800L) {
            recycle(bitmap);
            log("snapshot dropped (wrong screen)");
            return null;
        }
        if (now - at > maxAge) {
            recycle(bitmap);
            return null;
        }
        return bitmap;
    }

    /** Drops a pending tap snapshot when MainActivity itself is leaving the screen. */
    private static void discardTap() {
        ++tapToken;
        tapInFlight = false;
        tapCaptureToken = 0L;
        tapFromChat = false;
        chatVisibleAt = 0L;
        enterPlayedAt = 0L;
        tapAt = 0L;
        tapTarget = null;
        pendingEnter = false;
        waitingChat = new java.lang.ref.WeakReference<Activity>(null);
        if (tapBitmap != null) {
            recycle(tapBitmap);
            tapBitmap = null;
        }
        // chatOpen is owned by the thread fragment callbacks only: this runs on every activity
        // pause, including the transparent activities Messenger opens over a chat, and clearing it
        // there made the next in-chat tap look like a row tap on the list.
        lastListCaptureAt = 0L;
        lastTapCaptureAt = 0L;
        exitPlayedAt = 0L;
        lastPauseAt = 0L;
        unbindRecall();
    }

    /** Window callback wrapper: records ACTION_DOWN, forwards everything unchanged. */
    private static final class TouchRecorder implements Window.Callback {

        private final Activity activity;
        private final Window window;
        final Window.Callback delegate;
        private final int slop;
        private float downX;
        private float downY;
        private float lastX;
        private float lastY;
        private boolean moved;
        private boolean edgeBackGesture;

        TouchRecorder(Activity activity, Window window, Window.Callback delegate) {
            this.activity = activity;
            this.window = window;
            this.delegate = delegate;
            this.slop = ViewConfiguration.get(activity).getScaledTouchSlop();
        }

        @Override
        public boolean dispatchTouchEvent(MotionEvent event) {
            if (event != null) {
                int action = event.getActionMasked();
                final boolean movedBefore = moved;
                if (action == MotionEvent.ACTION_DOWN) {
                    moved = false;
                    edgeBackGesture = false;
                    downX = event.getX();
                    downY = event.getY();
                    lastX = downX;
                    lastY = downY;
                    noteTouch(activity, downX, downY);
                    // Capture at gesture start. Do not replace this with an ACTION_UP capture:
                    // by then the Fragment may already have started showing the list.
                    startTapCapture(activity, downX, downY);
                } else if (action == MotionEvent.ACTION_MOVE) {
                    lastX = event.getX();
                    lastY = event.getY();
                    float dx = lastX - downX;
                    float dy = lastY - downY;
                    if (!moved && (Math.abs(dx) > slop || Math.abs(dy) > slop)) {
                        moved = true;
                        forgetTouch();
                    }
                    // Android's edge-back gesture is a horizontal swipe beginning within a
                    // narrow strip at either side. Some Android versions deliver it to the
                    // app before the system claims it; when delivered, start the dissolve before
                    // forwarding ACTION_UP to Messenger.
                    float edge = Math.max(24f * activity.getResources().getDisplayMetrics().density,
                            slop * 2f);
                    if (chatOpen && Math.abs(dx) > slop * 2f
                            && Math.abs(dx) > Math.abs(dy) * 1.35f
                            && (downX <= edge || downX >= activity.getResources()
                                    .getDisplayMetrics().widthPixels - edge)
                            && ((downX <= edge && dx > 0f)
                                    || (downX >= activity.getResources()
                                            .getDisplayMetrics().widthPixels - edge && dx < 0f))) {
                        edgeBackGesture = true;
                    }
                } else if (action == MotionEvent.ACTION_UP
                        || action == MotionEvent.ACTION_CANCEL) {
                    if (action == MotionEvent.ACTION_UP && chatOpen
                            && (edgeBackGesture || (exitModeOnTap(activity)
                                    && inBackZone(activity, downX, downY)))) {
                        playExitOnTap(activity, downX, downY);
                    } else if (action == MotionEvent.ACTION_UP && moved && !edgeBackGesture) {
                        // A plain scroll: refresh the snapshot so a later back animates the
                        // scrolled position, not the picture from the start of the gesture.
                        startTapCapture(activity, event.getX(), event.getY());
                    }
                    moved = false;
                    edgeBackGesture = false;
                }
                // Feeds the recall detector: any touch = "the user did something", a drag
                // (including the lift-off that starts a fling) = "the list is scrolling".
                noteRecallTouch(action, movedBefore || moved);
            }
            return delegate.dispatchTouchEvent(event);
        }

        @Override
        public boolean dispatchKeyEvent(KeyEvent event) {
            return delegate.dispatchKeyEvent(event);
        }

        @Override
        public boolean dispatchKeyShortcutEvent(KeyEvent event) {
            return delegate.dispatchKeyShortcutEvent(event);
        }

        @Override
        public boolean dispatchTrackballEvent(MotionEvent event) {
            return delegate.dispatchTrackballEvent(event);
        }

        @Override
        public boolean dispatchGenericMotionEvent(MotionEvent event) {
            return delegate.dispatchGenericMotionEvent(event);
        }

        @Override
        public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
            return delegate.dispatchPopulateAccessibilityEvent(event);
        }

        @Override
        public View onCreatePanelView(int featureId) {
            return delegate.onCreatePanelView(featureId);
        }

        @Override
        public boolean onCreatePanelMenu(int featureId, Menu menu) {
            return delegate.onCreatePanelMenu(featureId, menu);
        }

        @Override
        public boolean onPreparePanel(int featureId, View view, Menu menu) {
            return delegate.onPreparePanel(featureId, view, menu);
        }

        @Override
        public boolean onMenuOpened(int featureId, Menu menu) {
            return delegate.onMenuOpened(featureId, menu);
        }

        @Override
        public boolean onMenuItemSelected(int featureId, MenuItem item) {
            return delegate.onMenuItemSelected(featureId, item);
        }

        @Override
        public void onWindowAttributesChanged(WindowManager.LayoutParams attrs) {
            delegate.onWindowAttributesChanged(attrs);
        }

        @Override
        public void onContentChanged() {
            delegate.onContentChanged();
        }

        @Override
        public void onWindowFocusChanged(boolean hasFocus) {
            delegate.onWindowFocusChanged(hasFocus);
        }

        @Override
        public void onAttachedToWindow() {
            delegate.onAttachedToWindow();
        }

        @Override
        public void onDetachedFromWindow() {
            delegate.onDetachedFromWindow();
        }

        @Override
        public void onPanelClosed(int featureId, Menu menu) {
            delegate.onPanelClosed(featureId, menu);
        }

        @Override
        public boolean onSearchRequested() {
            return delegate.onSearchRequested();
        }

        @Override
        public boolean onSearchRequested(SearchEvent searchEvent) {
            return delegate.onSearchRequested(searchEvent);
        }

        @Override
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return delegate.onWindowStartingActionMode(callback);
        }

        @Override
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int type) {
            return delegate.onWindowStartingActionMode(callback, type);
        }

        @Override
        public void onActionModeStarted(ActionMode mode) {
            delegate.onActionModeStarted(mode);
        }

        @Override
        public void onActionModeFinished(ActionMode mode) {
            delegate.onActionModeFinished(mode);
        }

        @Override
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> data, Menu menu,
                                               int deviceId) {
            delegate.onProvideKeyboardShortcuts(data, menu, deviceId);
        }

        @Override
        public void onPointerCaptureChanged(boolean hasCapture) {
            delegate.onPointerCaptureChanged(hasCapture);
        }
    }

    // ------------------------------------------------------------------ message recall

    /** The recall animation is part of the Cube dissolve feature and on by default. */
    static boolean recallEnabled(Context context) {
        if (context == null) {
            return false;
        }
        return enabled(context) && prefs(context).getBoolean(KEY_RECOVER, true);
    }

    /** What the last poll saw for one visible message row. */
    private static final class RecallRow {
        String text;
        Rect rect;
        Bitmap bitmap;
        long seenAt;
        boolean tombstone;
        /** The whole row was inside the list the last time it was seen (not clipped by an edge). */
        boolean visible;

        RecallRow(String text, Rect rect, Bitmap bitmap, long seenAt, boolean tombstone,
                  boolean visible) {
            this.text = text;
            this.rect = rect;
            this.bitmap = bitmap;
            this.seenAt = seenAt;
            this.tombstone = tombstone;
            this.visible = visible;
        }
    }

    /** Called for every touch of the activity window (see {@link TouchRecorder}). */
    static void noteRecallTouch(int action, boolean dragging) {
        long now = SystemClock.uptimeMillis();
        recallTouchAt = now;
        if (dragging) {
            recallDragAt = now;
        }
    }

    private static long bytesOf(Bitmap bitmap) {
        return bitmap == null ? 0L : (long) bitmap.getWidth() * bitmap.getHeight() * 4L;
    }

    private static long recallBitmapBytes() {
        long total = 0L;
        for (RecallRow row : recallRows.values()) {
            total += bytesOf(row.bitmap);
        }
        return total;
    }

    /**
     * Starts sampling the chat's visible rows. The list itself may not be attached yet, so the
     * poll looks for it on every frame until it appears.
     */
    private static void startRecallBinding(final Activity activity) {
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        recallActivity = new java.lang.ref.WeakReference<Activity>(activity);
        removeRecallPoller();
        final View decor;
        try {
            decor = activity.getWindow().getDecorView();
        } catch (Throwable error) {
            return;
        }
        recallPoller = new android.view.ViewTreeObserver.OnPreDrawListener() {
            @Override
            public boolean onPreDraw() {
                try {
                    pollRecall(activity);
                } catch (Throwable error) {
                    log("recall poll fail " + describe(error));
                }
                return true;
            }
        };
        try {
            decor.getViewTreeObserver().addOnPreDrawListener(recallPoller);
        } catch (Throwable error) {
            recallPoller = null;
            log("recall observe fail " + describe(error));
        }
    }

    private static void removeRecallPoller() {
        android.view.ViewTreeObserver.OnPreDrawListener listener = recallPoller;
        recallPoller = null;
        if (listener == null) {
            return;
        }
        try {
            Activity activity = recallActivity.get();
            if (activity != null) {
                View decor = activity.getWindow().getDecorView();
                android.view.ViewTreeObserver observer = decor.getViewTreeObserver();
                if (observer.isAlive()) {
                    observer.removeOnPreDrawListener(listener);
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static void clearRecallRows() {
        for (RecallRow row : recallRows.values()) {
            recycle(row.bitmap);
        }
        recallRows.clear();
    }

    private static void unbindRecall() {
        removeRecallPoller();
        clearRecallRows();
        recallList = new java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView>(null);
        detachRowEffect();
        lastRecallPollAt = 0L;
        recallMotionAt = 0L;
        recallListBounds = null;
    }

    /**
     * Compares the visible rows with the previous pass. The shipped APK obfuscates the adapter
     * API, so every event is inferred from the row views themselves:
     *
     * <ul>
     *   <li>the same row now reads as a tombstone, in the same place -> recall for everyone
     *       (two phases);</li>
     *   <li>a row vanishes and a tombstone appears where it was -> the same recall, the host
     *       rebuilt the row instead of changing it (two phases, no touch needed, so a recall
     *       made by the other person is animated too);</li>
     *   <li>a row vanishes in place right after the user touched the screen -> delete for me
     *       (one phase).</li>
     * </ul>
     *
     * Scrolling is told apart from all of this without RecyclerView's own scroll state (its
     * methods may be obfuscated): a finger drag, rows that shift between polls, or a list that
     * changed size (keyboard) all mean "the list is not still", and nothing is animated until it
     * has been still for {@link #RECALL_STILL_MS}.
     */
    private static void pollRecall(Activity activity) {
        if (activity == null || activity.isFinishing() || !chatOpen || !recallEnabled(activity)) {
            return;
        }
        long now = SystemClock.uptimeMillis();
        if (now - lastRecallPollAt < RECALL_POLL_MS) {
            return;
        }
        lastRecallPollAt = now;

        androidx.recyclerview.widget.RecyclerView list = recallList.get();
        if (list == null || !list.isAttachedToWindow() || list.getChildCount() == 0) {
            androidx.recyclerview.widget.RecyclerView found = findMessageList(activity);
            if (found == null) {
                return;
            }
            if (found != list) {
                clearRecallRows();
                recallList = new java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView>(
                        found);
                recallMotionAt = now;
                recallListBounds = null;
            }
            list = found;
        }

        int count = list.getChildCount();
        if (count <= 0) {
            return;
        }
        Rect listRect = rectInDecor(activity, list);
        if (listRect == null) {
            return;
        }
        Rect previousBounds = recallListBounds;
        recallListBounds = listRect;
        if (previousBounds != null && !previousBounds.equals(listRect)) {
            // Keyboard or composer resized the list: rows move without any scrolling.
            recallMotionAt = now;
        }
        // Decisions use what was known before this poll: a deletion shifts its neighbours in the
        // very poll that reports it, and that must not cancel the animation.
        boolean still = now - recallMotionAt > RECALL_STILL_MS
                && now - recallDragAt > RECALL_DRAG_MS;
        float density = activity.getResources().getDisplayMetrics().density;

        java.util.HashSet<View> present = new java.util.HashSet<View>();
        java.util.ArrayList<View> freshTombstones = new java.util.ArrayList<View>();
        int captured = 0;
        boolean shifted = false;
        long bytes = recallBitmapBytes();
        for (int index = 0; index < count && index < 64; index++) {
            View child = list.getChildAt(index);
            if (child == null) {
                continue;
            }
            present.add(child);
            Rect rect = rectInDecor(activity, child);
            if (rect == null) {
                continue;
            }
            String text = rowText(child);
            RecallRow row = recallRows.get(child);
            boolean sameText = row != null && text.equals(row.text);
            boolean tombstone = sameText ? row.tombstone : isTombstoneText(text);
            boolean visible = rect.top >= listRect.top && rect.bottom <= listRect.bottom;
            if (row == null) {
                // Fill the cache over a few polls so opening a chat never draws every row at
                // once. Tombstones are tiny and are the "to" picture of a rebuilt row, so they
                // are always taken. Rows without a picture still animate their tombstone phase.
                Bitmap bitmap = null;
                if ((tombstone || captured < 3) && bytes < RECALL_BITMAP_BUDGET) {
                    if (!tombstone) {
                        captured++;
                    }
                    bitmap = captureRowQuiet(child);
                    bytes += bytesOf(bitmap);
                }
                recallRows.put(child, new RecallRow(text, rect, bitmap, now, tombstone, visible));
                if (tombstone) {
                    freshTombstones.add(child);
                }
                continue;
            }
            Rect oldRect = row.rect;
            if (sameText && Math.abs(rect.top - oldRect.top) > RECALL_SHIFT_PX) {
                shifted = true;
            }
            row.seenAt = now;
            row.visible = visible;
            if (!sameText) {
                // Only pay for a picture when it can be used: while scrolling, rows are rebound
                // all the time and no animation is allowed anyway.
                Bitmap fresh = null;
                if (still && bytes < RECALL_BITMAP_BUDGET) {
                    fresh = captureRowQuiet(child);
                }
                Bitmap old = row.bitmap;
                boolean wasTombstone = row.tombstone;
                bytes += bytesOf(fresh) - bytesOf(old);
                row.text = text;
                row.rect = rect;
                row.tombstone = tombstone;
                row.bitmap = fresh;
                if (tombstone && !wasTombstone && still && sameSlot(oldRect, rect)) {
                    // The old bubble becomes the tombstone in place: scatter it, then let the
                    // tombstone reassemble. Without an old picture only the reassembly runs.
                    // A recycled view that was rebound to another, already recalled, message
                    // would sit somewhere else, which sameSlot() rejects.
                    row.bitmap = null;
                    playRecall(activity, old, oldRect, fresh, rect, "recall change");
                    log("recall change detected");
                } else {
                    recycle(old);
                }
            } else {
                row.rect = rect;
                // Fill rows that were skipped by the per-poll capture budget.
                if (row.bitmap == null && !tombstone && captured < 3 && still
                        && bytes < RECALL_BITMAP_BUDGET) {
                    captured++;
                    row.bitmap = captureRowQuiet(child);
                    bytes += bytesOf(row.bitmap);
                }
            }
        }

        // Rows that left the list. Rows that scrolled away were clipped by an edge when last
        // seen (visible == false) or left while the list was moving (still == false).
        boolean touched = recallTouchAt != 0L && now - recallTouchAt < RECALL_DELETE_GAP_MS;
        boolean animated = false;
        java.util.Iterator<java.util.Map.Entry<View, RecallRow>> iterator =
                recallRows.entrySet().iterator();
        while (iterator.hasNext()) {
            java.util.Map.Entry<View, RecallRow> entry = iterator.next();
            View view = entry.getKey();
            if (present.contains(view)) {
                continue;
            }
            RecallRow row = entry.getValue();
            iterator.remove();
            boolean eligible = still && row.visible && !row.tombstone && row.bitmap != null
                    && now - row.seenAt < 1800L && looksLikeMessageRow(row, density);
            // Messenger sometimes rebuilds the row instead of changing it in place: the old
            // view disappears and a tombstone view appears in the same place. Reuse that
            // tombstone as the second phase so both kinds of recall look the same.
            View target = eligible ? takeTombstoneAt(freshTombstones, row.rect) : null;
            if (!eligible || (target == null && !touched)) {
                recycle(row.bitmap);
                continue;
            }
            Rect toRect = null;
            Bitmap to = null;
            if (target != null) {
                RecallRow targetRow = recallRows.get(target);
                if (targetRow != null) {
                    to = targetRow.bitmap;
                    toRect = targetRow.rect;
                    targetRow.bitmap = null;
                }
            }
            Bitmap bitmap = row.bitmap;
            row.bitmap = null;
            animated = true;
            if (to != null) {
                playRecall(activity, bitmap, row.rect, to, toRect, "recall replace");
                log("recall replace detected");
            } else {
                playRecall(activity, bitmap, row.rect, null, null, "recall delete");
                log("recall delete detected");
            }
        }
        if (shifted && !animated) {
            recallMotionAt = now;
        }
    }

    /** Two row rectangles describe the same place in the list (they overlap by half or more). */
    private static boolean sameSlot(Rect first, Rect second) {
        if (first == null || second == null) {
            return false;
        }
        int overlap = Math.min(first.bottom, second.bottom) - Math.max(first.top, second.top);
        int smaller = Math.min(first.height(), second.height());
        return smaller > 0 && overlap * 2 >= smaller;
    }

    /**
     * Typing bubbles, "Seen" lines and similar indicators appear and disappear all the time and
     * must not shatter. Rows with text are messages unless they read like a receipt; rows
     * without text are messages only when they are media-sized (photo, sticker, GIF).
     */
    private static boolean looksLikeMessageRow(RecallRow row, float density) {
        String text = row.text == null ? "" : row.text.trim();
        if (text.length() == 0) {
            return row.rect != null && row.rect.width() >= 110f * density
                    && row.rect.height() >= 90f * density;
        }
        if (text.length() <= 32) {
            String form = matchForm(text);
            if (containsAny(form, STATUS_WORDS)) {
                return false;
            }
        }
        return true;
    }

    /** Finds a freshly appeared tombstone row close to the row that just vanished. */
    private static View takeTombstoneAt(java.util.List<View> candidates, Rect gone) {
        if (gone == null) {
            return null;
        }
        int bestIndex = -1;
        int bestDistance = Integer.MAX_VALUE;
        for (int index = 0; index < candidates.size(); index++) {
            View candidate = candidates.get(index);
            RecallRow row = recallRows.get(candidate);
            if (row == null || row.rect == null) {
                continue;
            }
            int dx = row.rect.centerX() - gone.centerX();
            int dy = row.rect.centerY() - gone.centerY();
            int distance = dx * dx + dy * dy;
            if (distance < bestDistance && distance < 240 * 240) {
                bestDistance = distance;
                bestIndex = index;
            }
        }
        return bestIndex < 0 ? null : candidates.remove(bestIndex);
    }

    private static androidx.recyclerview.widget.RecyclerView findMessageList(Activity activity) {
        try {
            View decor = activity.getWindow().getDecorView();
            final androidx.recyclerview.widget.RecyclerView[] best =
                    new androidx.recyclerview.widget.RecyclerView[1];
            final int[] bestArea = new int[]{0};
            collectMessageLists(decor, best, bestArea, 0);
            return best[0];
        } catch (Throwable error) {
            return null;
        }
    }

    /** The message list is the largest attached RecyclerView on screen. */
    private static void collectMessageLists(View view,
            androidx.recyclerview.widget.RecyclerView[] best, int[] bestArea, int depth) {
        if (view == null || depth > 48) {
            return;
        }
        try {
            if (view instanceof androidx.recyclerview.widget.RecyclerView) {
                androidx.recyclerview.widget.RecyclerView candidate =
                        (androidx.recyclerview.widget.RecyclerView) view;
                int width = candidate.getWidth();
                int height = candidate.getHeight();
                if (candidate.isAttachedToWindow() && candidate.getChildCount() > 0
                        && width > 0 && height > 0
                        && width * (long) height > bestArea[0]) {
                    bestArea[0] = width * height;
                    best[0] = candidate;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup group = (ViewGroup) view;
                for (int index = 0; index < group.getChildCount(); index++) {
                    collectMessageLists(group.getChildAt(index), best, bestArea, depth + 1);
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static boolean isTombstoneText(String text) {
        if (text == null || text.length() == 0 || text.length() > RECALL_TEXT_MAX) {
            return false;
        }
        String form = matchForm(text);
        if (!containsAny(form, RECALL_VERBS)) {
            return false;
        }
        // "You unsent a message" names the noun; a bare "Đã thu hồi" is accepted when short.
        return containsAny(form, RECALL_NOUNS) || form.length() <= 26;
    }

    /**
     * Lower-case, diacritics stripped (đ -> d), every run of non-alphanumerics collapsed into one
     * space, with a space at both ends, so keywords can be matched as whole words.
     */
    private static String matchForm(String text) {
        String decomposed = java.text.Normalizer.normalize(text, java.text.Normalizer.Form.NFD);
        StringBuilder builder = new StringBuilder(decomposed.length() + 2);
        builder.append(' ');
        boolean space = true;
        for (int index = 0; index < decomposed.length(); index++) {
            char c = decomposed.charAt(index);
            if (c >= 0x0300 && c <= 0x036F) {
                continue;
            }
            if (c == '\u0111' || c == '\u0110') {
                c = 'd';
            }
            if (Character.isLetterOrDigit(c)) {
                builder.append(Character.toLowerCase(c));
                space = false;
            } else if (!space) {
                builder.append(' ');
                space = true;
            }
        }
        if (!space) {
            builder.append(' ');
        }
        return builder.toString();
    }

    private static boolean containsAny(String form, String[] words) {
        for (int index = 0; index < words.length; index++) {
            if (form.contains(words[index])) {
                return true;
            }
        }
        return false;
    }

    private static String rowText(View row) {
        StringBuilder builder = new StringBuilder(96);
        collectText(row, builder, 0);
        return builder.toString();
    }

    private static void collectText(View view, StringBuilder builder, int depth) {
        if (view == null || depth > 24 || builder.length() > 400) {
            return;
        }
        try {
            if (view instanceof android.widget.TextView) {
                CharSequence text = ((android.widget.TextView) view).getText();
                if (text != null) {
                    builder.append(text).append('\n');
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup group = (ViewGroup) view;
                for (int index = 0; index < group.getChildCount(); index++) {
                    collectText(group.getChildAt(index), builder, depth + 1);
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static Rect rectInDecor(Activity activity, View view) {
        try {
            int[] point = new int[2];
            int[] origin = new int[2];
            view.getLocationOnScreen(point);
            activity.getWindow().getDecorView().getLocationOnScreen(origin);
            int width = view.getWidth();
            int height = view.getHeight();
            if (width < 2 || height < 2) {
                return null;
            }
            int left = point[0] - origin[0];
            int top = point[1] - origin[1];
            return new Rect(left, top, left + width, top + height);
        } catch (Throwable error) {
            return null;
        }
    }

    /**
     * Copies one row without the window fallback: this runs on every poll, so a row that cannot
     * be drawn (a hardware bitmap) simply loses its shatter phase instead of costing a full
     * screenshot.
     */
    private static Bitmap captureRowQuiet(View row) {
        if (row == null) {
            return null;
        }
        int width;
        int height;
        try {
            width = row.getWidth();
            height = row.getHeight();
        } catch (Throwable error) {
            return null;
        }
        if (width < 2 || height < 2) {
            return null;
        }
        try {
            // Downscale so a screen full of tall photo rows stays cheap: the shatter only needs
            // enough pixels to look like the bubble, and the bytes live for the whole chat.
            float scale = Math.min(1f, RECALL_BITMAP_MAX_SIDE / Math.max(width, height));
            int bitmapWidth = Math.max(1, Math.round(width * scale));
            int bitmapHeight = Math.max(1, Math.round(height * scale));
            Bitmap bitmap = Bitmap.createBitmap(bitmapWidth, bitmapHeight, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(Color.TRANSPARENT);
            Canvas canvas = new Canvas(bitmap);
            canvas.scale(bitmapWidth / (float) width, bitmapHeight / (float) height);
            row.draw(canvas);
            return bitmap;
        } catch (Throwable error) {
            return null;
        }
    }

    /**
     * Posts the effect instead of attaching it from inside the pre-draw callback: adding a view
     * while the tree is being prepared for drawing forces an extra layout in the same frame.
     */
    private static void playRecall(final Activity activity, final Bitmap from, final Rect fromRect,
                                   final Bitmap to, final Rect toRect, final String kind) {
        try {
            activity.getWindow().getDecorView().post(new Runnable() {
                @Override
                public void run() {
                    if (activity.isFinishing() || !chatOpen) {
                        recycle(from);
                        recycle(to);
                        return;
                    }
                    playRecallNow(activity, from, fromRect, to, toRect, kind);
                }
            });
        } catch (Throwable error) {
            recycle(from);
            recycle(to);
            log("recall post fail " + describe(error));
        }
    }

    private static void playRecallNow(final Activity activity, final Bitmap from,
                                      final Rect fromRect, final Bitmap to, final Rect toRect,
                                      final String kind) {
        try {
            Rect union = union(fromRect, toRect);
            if (union == null || union.width() < 8 || union.height() < 8) {
                recycle(from);
                recycle(to);
                return;
            }
            ViewGroup root = (ViewGroup) activity.getWindow().getDecorView();
            detachRowEffect();
            SharedPreferences preferences = prefs(activity);
            int duration = clamp(preferences.getInt(KEY_DURATION, DEFAULT_DURATION), 200, 900);
            int sizeDp = clamp(preferences.getInt(KEY_SIZE, DEFAULT_SIZE), 10, 56);
            int spread = clamp(preferences.getInt(KEY_SPREAD, DEFAULT_SPREAD), 0, 100);
            float density = activity.getResources().getDisplayMetrics().density;
            float cell = Math.max(8f * density, sizeDp * density * 0.45f);
            Rect localFrom = local(fromRect, union);
            Rect localTo = local(toRect, union);
            FrameLayout.LayoutParams params =
                    new FrameLayout.LayoutParams(union.width(), union.height());
            params.leftMargin = union.left;
            params.topMargin = union.top;
            RecallView view = new RecallView(activity, from, localFrom, to, localTo,
                    union.width(), union.height(), duration, cell, spread / 100f);
            root.addView(view, params);
            activeRowEffect = new java.lang.ref.WeakReference<View>(view);
            lastRecallAt = SystemClock.uptimeMillis();
            log("recall " + kind + " " + union.width() + "x" + union.height()
                    + (from == null ? " from=-" : " from=" + from.getWidth() + "x" + from.getHeight())
                    + (to == null ? " to=-" : " to=" + to.getWidth() + "x" + to.getHeight()));
            view.start();
        } catch (Throwable error) {
            recycle(from);
            recycle(to);
            log("recall play fail " + describe(error));
        }
    }

    private static Rect union(Rect first, Rect second) {
        if (first == null && second == null) {
            return null;
        }
        if (first == null) {
            return new Rect(second);
        }
        if (second == null) {
            return new Rect(first);
        }
        return new Rect(Math.min(first.left, second.left), Math.min(first.top, second.top),
                Math.max(first.right, second.right), Math.max(first.bottom, second.bottom));
    }

    private static Rect local(Rect rect, Rect union) {
        if (rect == null) {
            return null;
        }
        return new Rect(rect.left - union.left, rect.top - union.top,
                rect.right - union.left, rect.bottom - union.top);
    }

    private static void detachRowEffect() {
        View view = activeRowEffect.get();
        activeRowEffect = new java.lang.ref.WeakReference<View>(null);
        if (view == null) {
            return;
        }
        try {
            ViewGroup parent = view.getParent() instanceof ViewGroup
                    ? (ViewGroup) view.getParent() : null;
            if (parent != null) {
                parent.removeView(view);
            }
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ capture / play

    /**
     * Software capture used for the Studio preview and for the synchronous exit screenshot. Drawing
     * the decor on the main thread gives exactly the screen that is on display right now, so the
     * exit animation cannot race with the fragment swap the way PixelCopy did.
     */
    private static Bitmap captureLegacy(Activity activity) {
        try {
            View decor = activity.getWindow().getDecorView();
            int width = decor.getWidth();
            int height = decor.getHeight();
            if (width < 32 || height < 32) {
                return null;
            }
            float scale = Math.min(1f, 1280f / Math.max(width, height));
            int bitmapWidth = Math.max(1, Math.round(width * scale));
            int bitmapHeight = Math.max(1, Math.round(height * scale));
            Bitmap bitmap = Bitmap.createBitmap(bitmapWidth, bitmapHeight, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(Color.BLACK);
            Canvas canvas = new Canvas(bitmap);
            canvas.scale(scale, scale);
            decor.draw(canvas);
            return bitmap;
        } catch (Throwable error) {
            copyError = "draw " + describe(error);
            log("draw fail " + describe(error));
            failure("draw", error);
            return null;
        }
    }

    public static void play(Activity activity, Bitmap bitmap) {
        play(activity, bitmap, null, "");
    }

    public static void play(Activity activity, Bitmap bitmap, Target target) {
        play(activity, bitmap, target, "");
    }

    private static void play(Activity activity, Bitmap bitmap, Target target, String kind) {
        if (activity == null || bitmap == null || bitmap.isRecycled()) {
            recycle(bitmap);
            return;
        }
        if (activity.isFinishing()) {
            lastPlayInfo = "skipped finishing";
            recycle(bitmap);
            return;
        }
        try {
            ViewGroup root = (ViewGroup) activity.getWindow().getDecorView();
            int width = root.getWidth();
            int height = root.getHeight();
            if (width <= 0 || height <= 0) {
                width = activity.getResources().getDisplayMetrics().widthPixels;
                height = activity.getResources().getDisplayMetrics().heightPixels;
            }
            SharedPreferences preferences = prefs(activity);
            int duration = clamp(preferences.getInt(KEY_DURATION, DEFAULT_DURATION), 120, 900);
            int sizeDp = clamp(preferences.getInt(KEY_SIZE, DEFAULT_SIZE), 10, 56);
            int spread = clamp(preferences.getInt(KEY_SPREAD, DEFAULT_SPREAD), 0, 100);
            float density = activity.getResources().getDisplayMetrics().density;
            boolean dust = dustEnabled(activity);
            // Suction only makes sense when we know where the transition started. With it off,
            // "every screen" on but an unknown entry point, or an old touch, keep the old burst.
            boolean suction = target != null && suckEnabled(activity);
            // 0 = spiral suction, 1 = square suction (straight into the target).
            int suckShape = preferences.getInt(KEY_SUCK_SHAPE, 0);
            boolean squareSuck = suckShape != 0;
            // Recovery dissolve: blocks scatter outward then reassemble into the target.
            boolean recover = false;
            float targetX = target == null ? width * 0.5f : target.x * width;
            float targetY = target == null ? height * 0.5f : target.y * height;
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            long now = SystemClock.uptimeMillis();
            // Never let an exit dissolve ride on top of the enter dissolve that is still playing:
            // that is exactly the "it goes into the chat and immediately slides back" report.
            // The stray pause observed in the r15 log landed at 606 ms, i.e. exactly when the
            // enter animation ended, so keep a small margin above the duration.
            if ("exit".equals(kind) && "enter".equals(lastPlayKind)
                    && now - lastPlayAt < Math.max(MIN_EXIT_AFTER_ENTER_MS, duration + 120L)) {
                lastPlayInfo = "dropped exit on top of enter";
                recycle(bitmap);
                log("play dropped (exit during enter)");
                return;
            }
            // Only one dissolve on screen at a time; a stacked pair looked like two animations.
            View previous = activeEffect.get();
            if (previous != null) {
                ViewGroup previousParent = previous.getParent() instanceof ViewGroup
                        ? (ViewGroup) previous.getParent() : null;
                if (previousParent != null) {
                    if (activeEffectBitmap == bitmap) {
                        // Same picture replayed twice: keep the running one.
                        lastPlayInfo = "dropped duplicate " + kind;
                        log("play dropped (same bitmap)");
                        return;
                    }
                    previousParent.removeView(previous);
                    log("effect superseded (" + activeEffectKind + " -> " + kind + ")");
                }
                activeEffect = new java.lang.ref.WeakReference<View>(null);
                activeEffectBitmap = null;
                activeEffectKind = "";
            }
            View effect;
            String info;
            if (dust) {
                DustView dustView = new DustView(activity, bitmap, width, height, duration,
                        Math.max(5f, sizeDp * density * 0.3f), spread / 100f,
                        suction, squareSuck, recover, targetX, targetY);
                effect = dustView;
                root.addView(effect, params);
                dustView.start();
                info = "dust " + width + "x" + height + " particles=" + dustView.particles()
                        + " duration=" + duration
                        + " shape=" + (suction ? (squareSuck ? "square" : "spiral") : "none")
                        + (suction ? " recover=" + recover : "") + (suction ? " suck=" + target : "");
            } else {
                CubeView cubeView = new CubeView(activity, bitmap, width, height, duration,
                        Math.max(8f, sizeDp * density), spread / 100f,
                        suction, squareSuck, recover, targetX, targetY);
                effect = cubeView;
                root.addView(effect, params);
                cubeView.start();
                info = "cubes " + width + "x" + height + " cells=" + cubeView.cells()
                        + " duration=" + duration
                        + " shape=" + (suction ? (squareSuck ? "square" : "spiral") : "none")
                        + (suction ? " recover=" + recover : "") + (suction ? " suck=" + target : "");
            }
            activeEffect = new java.lang.ref.WeakReference<View>(effect);
            activeEffectBitmap = bitmap;
            activeEffectKind = kind;
            lastPlayInfo = "added " + info;
            lastPlayKind = kind;
            lastPlayAt = now;
            if ("enter".equals(kind)) {
                enterPlayedAt = now;
                // A chat is opening again: the window that protects the exit dissolve is over.
                chatExitUntil = 0L;
            } else if ("exit".equals(kind)) {
                // Keep this dissolve on screen until it finishes. Messenger resumes a handful of
                // incidental activities right after the thread pops and each of them used to
                // supersede it, so the back animation was never seen.
                chatExitUntil = now + duration + 40L;
            }
            log("play " + info);
        } catch (Throwable error) {
            lastPlayInfo = "failed " + describe(error);
            log("play fail " + describe(error));
            recycle(bitmap);
            failure("play", error);
        }
    }

    /** Runs the effect once over the current screen; used by the Studio preview button. */
    public static void preview(final Activity activity) {
        final Bitmap bitmap = captureLegacy(activity);
        if (bitmap == null) {
            return;
        }
        // The Studio page has its own top-left back button, so the preview can show the suction.
        final Target target = suckEnabled(activity) ? backTarget(activity) : null;
        activity.getWindow().getDecorView().postDelayed(new Runnable() {
            @Override
            public void run() {
                play(activity, bitmap, target);
            }
        }, 90L);
    }

    private static void failure(String stage, Throwable error) {
        failures++;
        copyError = stage + " " + describe(error);
        Log.e(TAG, "cube " + stage + " failed", error);
    }

    private static String describe(Throwable error) {
        if (error == null) {
            return "?";
        }
        String message = error.getMessage();
        String text = error.getClass().getSimpleName()
                + (message == null || message.length() == 0 ? "" : ": " + message);
        return text.length() > 180 ? text.substring(0, 180) : text;
    }

    private static void recycle(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    // ------------------------------------------------------------------ settings

    static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    static boolean enabled(Context context) {
        return bootLoaded ? bootEnabled : prefs(context).getBoolean(KEY_ENABLED, true);
    }

    static boolean enterEnabled(Context context) {
        return bootLoaded ? bootEnter : prefs(context).getBoolean(KEY_ENTER, true);
    }

    static boolean exitEnabled(Context context) {
        return bootLoaded ? bootExit : prefs(context).getBoolean(KEY_EXIT, true);
    }

    static boolean dustEnabled(Context context) {
        return bootLoaded ? bootDust : prefs(context).getBoolean(KEY_DUST, true);
    }

    static boolean allScreens(Context context) {
        return bootLoaded ? bootAll : prefs(context).getBoolean(KEY_ALL, true);
    }

    static boolean suckEnabled(Context context) {
        return bootLoaded ? bootSuck : prefs(context).getBoolean(KEY_SUCK, true);
    }

    /** True when the exit dissolve runs on the back tap instead of on the fragment pause. */
    static boolean exitModeOnTap(Context context) {
        return prefs(context).getInt(KEY_EXIT_MODE, 0) != 0;
    }

    /** True when a toggle was changed after startup, so Messenger has to restart to apply it. */
    public static boolean restartPending(Context context) {
        if (!bootLoaded) {
            return false;
        }
        SharedPreferences preferences = prefs(context);
        return preferences.getBoolean(KEY_ENABLED, true) != bootEnabled
                || preferences.getBoolean(KEY_ENTER, true) != bootEnter
                || preferences.getBoolean(KEY_EXIT, true) != bootExit
                || preferences.getBoolean(KEY_DUST, true) != bootDust
                || preferences.getBoolean(KEY_ALL, true) != bootAll
                || preferences.getBoolean(KEY_SUCK, true) != bootSuck;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    // ------------------------------------------------------------------ diagnostics

    /** Human-readable state, shown on the Cube dissolve Studio page. */
    public static String diagnostics(Context context) {
        SharedPreferences preferences = prefs(context);
        Bitmap bitmap = lastBitmap;
        long age = lastAt == 0L ? -1L : SystemClock.uptimeMillis() - lastAt;
        StringBuilder builder = new StringBuilder(512);
        builder.append("installed=").append(installed).append('\n');
        builder.append("process=").append(appProcess).append('\n');
        builder.append("build=r21 recall\n");
        builder.append("enabled=").append(preferences.getBoolean(KEY_ENABLED, true))
                .append(" enter=").append(preferences.getBoolean(KEY_ENTER, true))
                .append(" exit=").append(preferences.getBoolean(KEY_EXIT, true))
                .append(" all=").append(preferences.getBoolean(KEY_ALL, true))
                .append(" dust=").append(preferences.getBoolean(KEY_DUST, true))
                .append(" suck=").append(preferences.getBoolean(KEY_SUCK, true)).append('\n');
        builder.append("duration=").append(preferences.getInt(KEY_DURATION, DEFAULT_DURATION))
                .append(" size=").append(preferences.getInt(KEY_SIZE, DEFAULT_SIZE))
                .append(" spread=").append(preferences.getInt(KEY_SPREAD, DEFAULT_SPREAD))
                .append(" exit-mode=").append(preferences.getInt(KEY_EXIT_MODE, 0) == 0
                        ? "sync" : "tap").append('\n');
        builder.append("pause: ").append(lastPauseInfo).append('\n');
        builder.append("resume: ").append(lastResumeInfo).append('\n');
        builder.append("decision: ").append(lastDecision).append('\n');
        builder.append("snapshot: ")
                .append(bitmap == null ? "none" : bitmap.getWidth() + "x" + bitmap.getHeight())
                .append(" age=").append(age < 0 ? "-" : age + "ms")
                .append(" target=").append(lastTarget == null ? "-" : lastTarget)
                .append(" class=").append(lastClass).append('\n');
        long sinceChat = chatVisibleAt == 0L ? -1L : SystemClock.uptimeMillis() - chatVisibleAt;
        builder.append("chat: open=").append(chatOpen).append(" visible=")
                .append(sinceChat < 0 ? "-" : sinceChat + "ms")
                .append(" enter=").append(enterPlayedAt == 0L ? "-"
                        : (SystemClock.uptimeMillis() - enterPlayedAt) + "ms")
                .append(" effect=").append(activeEffectKind.length() == 0 ? "-" : activeEffectKind)
                .append(" exitWin=")
                .append(chatExitUntil <= SystemClock.uptimeMillis() ? "-"
                        : (chatExitUntil - SystemClock.uptimeMillis()) + "ms")
                .append("\n");
        builder.append("recall: on=").append(recallEnabled(context))
                .append(" list=").append(recallList.get() != null)
                .append(" rows=").append(recallRows.size())
                .append(" pics=").append(recallBitmapBytes() / 1024L).append("KB")
                .append(" still=").append(SystemClock.uptimeMillis() - recallMotionAt > RECALL_STILL_MS
                        && SystemClock.uptimeMillis() - recallDragAt > RECALL_DRAG_MS)
                .append(" last=").append(lastRecallAt == 0L ? "-"
                        : (SystemClock.uptimeMillis() - lastRecallAt) + "ms").append('\n');
        builder.append("copy: ").append(copyInFlight ? "in-flight" : "idle")
                .append(" error=").append(copyError.length() == 0 ? "-" : copyError).append('\n');
        builder.append("play: ").append(lastPlayInfo.length() == 0 ? "-" : lastPlayInfo)
                .append(" last=").append(lastPlayKind.length() == 0 ? "-" : lastPlayKind).append('\n');
        builder.append("failures=").append(failures).append('\n');
        builder.append("-- history --");
        int count = Math.min(historyNext, history.length);
        for (int i = 0; i < count; i++) {
            String line = history[(historyNext - count + i) % history.length];
            builder.append('\n').append(line == null ? "?" : line);
        }
        return builder.toString();
    }

    // ------------------------------------------------------------------ view

    /**
     * Row-level recall animation. "Recall for everyone" runs two phases: the old row scatters and
     * fades, then the tombstone row flies back together. "Delete for me" passes only the old row
     * and runs one phase, so the message shatters and drifts away like Telegram.
     */
    static final class RecallView extends View {

        private final Bitmap from;
        private final Bitmap to;
        private final boolean replace;
        private final boolean assembleOnly;
        private final int width;
        private final int height;
        private final long duration;
        private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.ANTI_ALIAS_FLAG);
        private final Rect src = new Rect();
        private final RectF dst = new RectF();
        private final int count;
        private final float[] px;
        private final float[] py;
        private final float[] vx;
        private final float[] vy;
        private final float[] sizes;
        private final Rect[] fromCells;
        private final Rect[] toCells;
        private long start;
        private boolean finished;

        RecallView(Context context, Bitmap from, Rect fromRect, Bitmap to, Rect toRect,
                   int width, int height, long duration, float cellPx, float spread) {
            super(context);
            this.from = from;
            this.to = to;
            this.replace = from != null && to != null;
            this.assembleOnly = from == null && to != null;
            this.width = Math.max(1, width);
            this.height = Math.max(1, height);
            this.duration = Math.max(120L, duration);
            spread = Math.max(0f, Math.min(1f, spread));

            float cell = Math.max(6f, cellPx);
            int cols = Math.max(2, Math.min(90, Math.round(this.width / cell)));
            int rows = Math.max(2, Math.min(160, Math.round(this.height / cell)));
            int total = cols * rows;
            int step = Math.max(1, total / 760);
            int capacity = total / step + 4;
            float[] cx = new float[capacity];
            float[] cy = new float[capacity];
            float[] ox = new float[capacity];
            float[] oy = new float[capacity];
            float[] size = new float[capacity];
            Rect[] cellFrom = new Rect[capacity];
            Rect[] cellTo = new Rect[capacity];
            int found = 0;
            float cellWidth = (float) this.width / cols;
            float cellHeight = (float) this.height / rows;
            float minDim = Math.min(this.width, this.height);
            float centerOfFromX = fromRect == null ? this.width * 0.5f : fromRect.exactCenterX();
            float centerOfFromY = fromRect == null ? this.height * 0.5f : fromRect.exactCenterY();

            for (int index = 0; index < total && found < capacity; index += step) {
                int col = index % cols;
                int row = index / cols;
                float centerX = (col + 0.5f) * cellWidth;
                float centerY = (row + 0.5f) * cellHeight;
                Rect fromCell = sample(from, fromRect, centerX, centerY, cellWidth, cellHeight);
                Rect toCell = sample(to, toRect, centerX, centerY, cellWidth, cellHeight);
                if (fromCell == null && toCell == null) {
                    continue;
                }
                int seed = hash(col, row);
                float r1 = (seed & 0xFFFF) / 65535f;
                float r2 = ((seed >>> 16) & 0xFFFF) / 65535f;
                float angle = (float) Math.atan2(centerY - centerOfFromY, centerX - centerOfFromX)
                        + (r1 - 0.5f) * 1.6f;
                float distance = spread * minDim * (0.25f + 0.55f * r2);
                cx[found] = centerX;
                cy[found] = centerY;
                ox[found] = (float) Math.cos(angle) * distance;
                oy[found] = (float) Math.sin(angle) * distance - minDim * 0.06f * r2;
                size[found] = 0.55f + 0.45f * r1;
                cellFrom[found] = fromCell;
                cellTo[found] = toCell;
                found++;
            }
            this.count = found;
            this.px = cx;
            this.py = cy;
            this.vx = ox;
            this.vy = oy;
            this.sizes = size;
            this.fromCells = cellFrom;
            this.toCells = cellTo;
            setWillNotDraw(false);
            setClickable(false);
            setFocusable(false);
            setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
            paint.setDither(true);
        }

        void start() {
            start = SystemClock.uptimeMillis();
            postInvalidateOnAnimation();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (start == 0L) {
                start = SystemClock.uptimeMillis();
            }
            float progress = Math.min(1f, (SystemClock.uptimeMillis() - start)
                    / (float) duration);
            float scatterPhase;
            float assemblePhase;
            if (replace) {
                scatterPhase = clamp01(progress / 0.45f);
                assemblePhase = clamp01((progress - 0.45f) / 0.55f);
            } else if (assembleOnly) {
                scatterPhase = 0f;
                assemblePhase = progress;
            } else {
                scatterPhase = progress;
                assemblePhase = 0f;
            }
            float scatter = smooth(scatterPhase);
            float assemble = smooth(assemblePhase);

            for (int index = 0; index < count; index++) {
                if (scatter > 0f && scatter < 1f && fromCells[index] != null) {
                    int alpha = (int) (255f * (1f - scatter));
                    if (alpha > 2) {
                        float scale = 1f - 0.32f * scatter;
                        drawCell(canvas, from, fromCells[index], px[index] + vx[index] * scatter,
                                py[index] + vy[index] * scatter, scale, alpha, index);
                    }
                }
                if (assemble > 0.01f && toCells[index] != null) {
                    int alpha = (int) (255f * assemble);
                    if (alpha > 2) {
                        float scale = 0.55f + 0.45f * assemble;
                        drawCell(canvas, to, toCells[index],
                                px[index] + vx[index] * (1f - assemble),
                                py[index] + vy[index] * (1f - assemble), scale, alpha, index);
                    }
                }
            }

            if (progress < 1f) {
                postInvalidateOnAnimation();
            } else if (!finished) {
                finished = true;
                post(new Runnable() {
                    @Override
                    public void run() {
                        detach();
                    }
                });
            }
        }

        private void drawCell(Canvas canvas, Bitmap bitmap, Rect source, float centerX,
                              float centerY, float scale, int alpha, int index) {
            if (bitmap == null || bitmap.isRecycled() || source == null) {
                return;
            }
            float halfWidth = Math.max(1f, width / 48f) * sizes[index] * scale;
            float halfHeight = Math.max(1f, height / 24f) * sizes[index] * scale;
            src.set(source);
            dst.set(centerX - halfWidth, centerY - halfHeight,
                    centerX + halfWidth, centerY + halfHeight);
            paint.setAlpha(alpha);
            canvas.drawBitmap(bitmap, src, dst, paint);
        }

        private void detach() {
            ViewGroup parent = getParent() instanceof ViewGroup ? (ViewGroup) getParent() : null;
            if (parent != null) {
                parent.removeView(this);
            }
            if (from != null && !from.isRecycled()) {
                from.recycle();
            }
            if (to != null && !to.isRecycled()) {
                to.recycle();
            }
            log("effect done (recall)");
        }

        @Override
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            if (from != null && !from.isRecycled()) {
                from.recycle();
            }
            if (to != null && !to.isRecycled()) {
                to.recycle();
            }
        }

        private static Rect sample(Bitmap bitmap, Rect rect, float centerX, float centerY,
                                   float cellWidth, float cellHeight) {
            if (bitmap == null || rect == null || rect.width() < 2 || rect.height() < 2) {
                return null;
            }
            float left = centerX - cellWidth * 0.5f;
            float top = centerY - cellHeight * 0.5f;
            float right = left + cellWidth;
            float bottom = top + cellHeight;
            float clipLeft = Math.max(left, rect.left);
            float clipTop = Math.max(top, rect.top);
            float clipRight = Math.min(right, rect.right);
            float clipBottom = Math.min(bottom, rect.bottom);
            if (clipRight - clipLeft < 1f || clipBottom - clipTop < 1f) {
                return null;
            }
            int bitmapWidth = bitmap.getWidth();
            int bitmapHeight = bitmap.getHeight();
            int x0 = (int) ((clipLeft - rect.left) * bitmapWidth / rect.width());
            int y0 = (int) ((clipTop - rect.top) * bitmapHeight / rect.height());
            int x1 = (int) ((clipRight - rect.left) * bitmapWidth / rect.width());
            int y1 = (int) ((clipBottom - rect.top) * bitmapHeight / rect.height());
            x0 = Math.max(0, Math.min(bitmapWidth - 1, x0));
            y0 = Math.max(0, Math.min(bitmapHeight - 1, y0));
            x1 = Math.max(x0 + 1, Math.min(bitmapWidth, x1));
            y1 = Math.max(y0 + 1, Math.min(bitmapHeight, y1));
            return new Rect(x0, y0, x1, y1);
        }

        private static float clamp01(float value) {
            return value < 0f ? 0f : (value > 1f ? 1f : value);
        }

        private static float smooth(float value) {
            return value * value * (3f - 2f * value);
        }

        private static int hash(int x, int y) {
            int h = x * 73856093 ^ y * 19349663;
            h ^= h >>> 13;
            h *= 0x5bd1e995;
            h ^= h >>> 15;
            return h;
        }
    }

    /**
     * Telegram-style "dust" dissolve: the snapshot blurs and fades while it breaks into small
     * squares that drift outwards and disappear, like the delete-message animation.
     */
    static final class DustView extends View {

        private final Bitmap sharp;
        private final Bitmap soft;
        private final int baseWidth;
        private final int baseHeight;
        private final long duration;
        private final float spread;
        private final Paint imagePaint = new Paint(Paint.FILTER_BITMAP_FLAG);
        private final Paint dustPaint = new Paint();
        private final Rect full = new Rect();
        private final int count;
        private final float[] px;
        private final float[] py;
        private final float[] vx;
        private final float[] vy;
        private final float[] sizes;
        private final float[] delays;
        private final float[] spins;
        private final int[] colors;
        private final boolean suction;
        private final boolean squareSuck;
        private final boolean recover;
        private final float targetX;
        private final float targetY;
        private long start;
        private boolean finished;

        DustView(Context context, Bitmap bitmap, int width, int height, long duration,
                 float cellPx, float spread, boolean suction, boolean squareSuck, boolean recover,
                 float targetX, float targetY) {
            super(context);
            this.sharp = bitmap;
            this.baseWidth = Math.max(1, width);
            this.baseHeight = Math.max(1, height);
            this.duration = Math.max(120L, duration);
            this.spread = Math.max(0f, Math.min(1f, spread));
            this.suction = suction;
            this.squareSuck = suction && squareSuck;
            this.recover = suction && recover;
            this.targetX = targetX;
            this.targetY = targetY;
            this.full.set(0, 0, baseWidth, baseHeight);
            this.soft = Bitmap.createScaledBitmap(bitmap,
                    Math.max(2, bitmap.getWidth() / 10), Math.max(2, bitmap.getHeight() / 10), true);

            int cell = Math.max(5, Math.round(cellPx));
            int cols = Math.max(1, baseWidth / cell);
            int rows = Math.max(1, baseHeight / cell);
            int total = cols * rows;
            int step = Math.max(1, total / 1400);
            int capacity = total / step + 2;
            float[] x = new float[capacity];
            float[] y = new float[capacity];
            float[] dx = new float[capacity];
            float[] dy = new float[capacity];
            float[] size = new float[capacity];
            float[] delay = new float[capacity];
            float[] spin = new float[capacity];
            int[] color = new int[capacity];
            int found = 0;
            float minDim = Math.min(baseWidth, baseHeight);
            int bitmapWidth = bitmap.getWidth();
            int bitmapHeight = bitmap.getHeight();

            for (int index = 0; index < total && found < capacity; index += step) {
                int col = index % cols;
                int row = index / cols;
                float cx = (col + 0.5f) * baseWidth / cols;
                float cy = (row + 0.5f) * baseHeight / rows;
                int bx = Math.min(bitmapWidth - 1, Math.max(0,
                        (int) (cx * bitmapWidth / baseWidth)));
                int by = Math.min(bitmapHeight - 1, Math.max(0,
                        (int) (cy * bitmapHeight / baseHeight)));
                int argb = bitmap.getPixel(bx, by);
                if (Color.alpha(argb) < 40) {
                    continue;
                }
                int seed = hash(col, row);
                float r1 = (seed & 0xFFFF) / 65535f;
                float r2 = ((seed >>> 16) & 0xFFFF) / 65535f;
                float r3 = ((seed >>> 8) & 0xFF) / 255f;
                float angle = (float) Math.atan2(cy / baseHeight - 0.5f,
                        cx / baseWidth - 0.5f) + (r1 - 0.5f) * 2.4f;
                float distance = spread * (0.16f + 0.32f * r2) * minDim;
                x[found] = cx;
                y[found] = cy;
                dx[found] = (float) Math.cos(angle) * distance;
                dy[found] = (float) Math.sin(angle) * distance;
                size[found] = cell * (0.55f + 0.55f * r3);
                delay[found] = r1 * (suction ? 0.22f : 0.30f);
                // Each grain curls around the target in its own direction, like a small vortex.
                spin[found] = (r2 < 0.5f ? -1f : 1f) * (0.45f + 1.15f * r3);
                color[found] = argb;
                found++;
            }
            this.count = found;
            this.px = x;
            this.py = y;
            this.vx = dx;
            this.vy = dy;
            this.sizes = size;
            this.delays = delay;
            this.spins = spin;
            this.colors = color;
            setWillNotDraw(false);
            setClickable(false);
            setFocusable(false);
            setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
            imagePaint.setDither(true);
            dustPaint.setAntiAlias(false);
        }

        int particles() {
            return count;
        }

        void start() {
            start = SystemClock.uptimeMillis();
            postInvalidateOnAnimation();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (sharp.isRecycled()) {
                detach();
                return;
            }
            long now = SystemClock.uptimeMillis();
            if (start == 0L) {
                start = now;
            }
            float progress = Math.min(1f, (now - start) / (float) duration);

            float sharpAlpha = 1f - smooth(Math.min(1f,
                    progress / (suction ? 0.20f : 0.30f)));
            if (sharpAlpha > 0.01f) {
                imagePaint.setAlpha((int) (255f * sharpAlpha));
                canvas.drawBitmap(sharp, null, full, imagePaint);
            }
            if (!suction) {
                float blurIn = smooth(Math.min(1f, progress / 0.22f));
                float blurOut = 1f - smooth(Math.max(0f, (progress - 0.45f) / 0.55f));
                float blurAlpha = blurIn * blurOut;
                if (blurAlpha > 0.01f) {
                    imagePaint.setAlpha((int) (255f * blurAlpha));
                    canvas.drawBitmap(soft, null, full, imagePaint);
                }
            }

            float minDim = Math.min(baseWidth, baseHeight);
            for (int i = 0; i < count; i++) {
                float delay = delays[i];
                float local = progress <= delay ? 0f : (progress - delay) / (1f - delay);
                if (local <= 0f) {
                    continue;
                }
                float cx;
                float cy;
                float size;
                float alpha;
                if (suction) {
                    // Accelerating inward spiral: the screenshot breaks up and is swallowed by
                    // the pressed chat row (or the back button). "Recovery" instead scatters the
                    // blocks outward and then reassembles them into the target.
                    float q = local * local;
                    alpha = 1f - smooth(Math.max(0f, (q - 0.55f) / 0.45f));
                    if (alpha < 0.02f) {
                        continue;
                    }
                    size = sizes[i] * (1f - 0.90f * q);
                    if (size < 0.6f) {
                        continue;
                    }
                    float dx = px[i] - targetX;
                    float dy = py[i] - targetY;
                    float distance = (float) Math.hypot(dx, dy);
                    float angle = (float) Math.atan2(dy, dx) + (squareSuck ? 0f : spins[i] * q);
                    float scatter = smooth(clamp01(local / 0.5f));
                    float converge = smooth(clamp01((local - 0.5f) / 0.5f));
                    float radius = distance * (1f - 0.92f * converge) + distance * 0.55f * scatter * (1f - converge);
                    float pop = (float) Math.sin(Math.PI * Math.min(1f, local / 0.30f))
                            * spread * 0.045f * minDim * (1f - q);
                    radius = radius + pop;
                    cx = targetX + (float) Math.cos(angle) * radius;
                    cy = targetY + (float) Math.sin(angle) * radius;
                } else {
                    float eased = local * local;
                    alpha = 1f - local;
                    alpha *= alpha;
                    if (alpha < 0.02f) {
                        continue;
                    }
                    size = sizes[i] * (1f - 0.8f * eased);
                    if (size < 0.6f) {
                        continue;
                    }
                    cx = px[i] + vx[i] * eased;
                    cy = py[i] + vy[i] * eased - baseHeight * 0.03f * eased;
                }
                int color = colors[i];
                dustPaint.setColor(color);
                dustPaint.setAlpha((int) (Color.alpha(color) * alpha));
                canvas.drawRect(cx - size * 0.5f, cy - size * 0.5f,
                        cx + size * 0.5f, cy + size * 0.5f, dustPaint);
            }

            if (progress < 1f) {
                postInvalidateOnAnimation();
            } else if (!finished) {
                finished = true;
                post(new Runnable() {
                    @Override
                    public void run() {
                        detach();
                    }
                });
            }
        }

        private void detach() {
            ViewGroup parent = getParent() instanceof ViewGroup ? (ViewGroup) getParent() : null;
            if (parent != null) {
                parent.removeView(this);
            }
            log("effect done (dust)");
            release();
        }

        @Override
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            release();
        }

        private void release() {
            if (!sharp.isRecycled()) {
                sharp.recycle();
            }
            if (!soft.isRecycled()) {
                soft.recycle();
            }
        }

        private static float smooth(float value) {
            return value * value * (3f - 2f * value);
        }

        private static int hash(int x, int y) {
            int h = x * 73856093 ^ y * 19349663;
            h ^= h >>> 13;
            h *= 0x5bd1e995;
            h ^= h >>> 15;
            return h;
        }
    }

    static final class CubeView extends View {

        private final Bitmap bitmap;
        private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.ANTI_ALIAS_FLAG);
        private final Rect src = new Rect();
        private final RectF dst = new RectF();
        private final int baseWidth;
        private final int baseHeight;
        private final int bitmapWidth;
        private final int bitmapHeight;
        private final int cols;
        private final int rows;
        private final long duration;
        private final float spread;
        private final boolean suction;
        private final boolean squareSuck;
        private final boolean recover;
        private final float targetX;
        private final float targetY;
        private long start;
        private boolean finished;

        CubeView(Context context, Bitmap bitmap, int width, int height, long duration,
                 float cellPx, float spread, boolean suction, boolean squareSuck, boolean recover,
                 float targetX, float targetY) {
            super(context);
            this.bitmap = bitmap;
            this.baseWidth = Math.max(1, width);
            this.baseHeight = Math.max(1, height);
            this.bitmapWidth = bitmap.getWidth();
            this.bitmapHeight = bitmap.getHeight();
            this.duration = Math.max(80L, duration);
            this.spread = Math.max(0f, Math.min(1f, spread));
            this.suction = suction;
            this.squareSuck = suction && squareSuck;
            this.recover = suction && recover;
            this.targetX = targetX;
            this.targetY = targetY;
            // Keep the cube count around 500 regardless of screen size and slider value.
            float minCell = (float) Math.sqrt((double) this.baseWidth * this.baseHeight / 520.0);
            float cell = Math.max(cellPx, minCell);
            this.cols = Math.max(1, Math.min(72, Math.round(this.baseWidth / cell)));
            this.rows = Math.max(1, Math.min(160, Math.round(this.baseHeight / cell)));
            setWillNotDraw(false);
            setClickable(false);
            setFocusable(false);
            setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
            paint.setDither(true);
        }

        int cells() {
            return cols * rows;
        }

        void start() {
            start = SystemClock.uptimeMillis();
            postInvalidateOnAnimation();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (bitmap.isRecycled()) {
                detach();
                return;
            }
            long now = SystemClock.uptimeMillis();
            if (start == 0L) {
                start = now;
            }
            float progress = Math.min(1f, (now - start) / (float) duration);
            float globalScale = 1f + 0.03f * progress;
            float cellWidth = (float) baseWidth / cols;
            float cellHeight = (float) baseHeight / rows;
            float minDim = Math.min(baseWidth, baseHeight);

            for (int row = 0; row < rows; row++) {
                int srcTop = row * bitmapHeight / rows;
                int srcBottom = (row + 1) * bitmapHeight / rows;
                if (srcBottom <= srcTop) {
                    continue;
                }
                float centerY0 = (row + 0.5f) * cellHeight;
                for (int col = 0; col < cols; col++) {
                    int srcLeft = col * bitmapWidth / cols;
                    int srcRight = (col + 1) * bitmapWidth / cols;
                    if (srcRight <= srcLeft) {
                        continue;
                    }
                    int seed = hash(col, row);
                    float r1 = (seed & 0xFFFF) / 65535f;
                    float r2 = ((seed >>> 16) & 0xFFFF) / 65535f;
                    float delay = r1 * (suction ? 0.20f : 0.30f);
                    float local = progress <= delay ? 0f : (progress - delay) / (1f - delay);
                    if (local > 1f) {
                        local = 1f;
                    }
                    float eased = local * local;
                    int alpha;
                    float centerX;
                    float centerY;
                    float scale;
                    if (suction) {
                        // Blocks let go, curl around each other and accelerate into the target.
                        alpha = (int) (255f * (1f - smooth(
                                Math.max(0f, (eased - 0.55f) / 0.45f))));
                        if (alpha <= 2) {
                            continue;
                        }
                        scale = 1f - 0.92f * eased;
                        centerX = (col + 0.5f) * cellWidth;
                        centerY = centerY0;
                        float dx = centerX - targetX;
                        float dy = centerY - targetY;
                        float distance = (float) Math.hypot(dx, dy);
                        // "Square" suction pulls straight into the target instead of circling.
                        float twist = squareSuck ? 0f : (r2 < 0.5f ? -1f : 1f) * (0.35f + 1.1f * r1);
                        float angle = (float) Math.atan2(dy, dx) + twist * eased;
                        // Recovery: scatter outward then reassemble into the target.
                        float scatter = smooth(clamp01(eased / 0.5f));
                        float converge = smooth(clamp01((eased - 0.5f) / 0.5f));
                        float radius = distance * (1f - 0.92f * converge) + distance * 0.55f * scatter * (1f - converge);
                        float pop = (float) Math.sin(Math.PI * Math.min(1f, local / 0.30f))
                                * spread * 0.035f * minDim * (1f - eased);
                        radius = radius + pop;
                        centerX = targetX + (float) Math.cos(angle) * radius;
                        centerY = targetY + (float) Math.sin(angle) * radius;
                    } else {
                        alpha = (int) (255f * (1f - eased));
                        if (alpha <= 2) {
                            continue;
                        }
                        centerX = (col + 0.5f) * cellWidth;
                        centerY = centerY0;
                        float directionX = centerX / baseWidth - 0.5f;
                        float directionY = centerY / baseHeight - 0.5f;
                        float angle = (float) Math.atan2(directionY, directionX)
                                + (r2 - 0.5f) * 1.1f;
                        float distance = spread * eased * (0.14f + 0.16f * r2) * baseWidth;
                        centerX += (float) Math.cos(angle) * distance;
                        centerY += (float) Math.sin(angle) * distance
                                - baseHeight * 0.03f * eased;
                        scale = (1f - 0.45f * eased) * globalScale;
                    }
                    src.set(srcLeft, srcTop, srcRight, srcBottom);
                    float halfWidth = cellWidth * 0.5f * scale;
                    float halfHeight = cellHeight * 0.5f * scale;
                    dst.set(centerX - halfWidth, centerY - halfHeight,
                            centerX + halfWidth, centerY + halfHeight);
                    paint.setAlpha(alpha);
                    canvas.drawBitmap(bitmap, src, dst, paint);
                }
            }

            if (progress < 1f) {
                postInvalidateOnAnimation();
            } else if (!finished) {
                finished = true;
                post(new Runnable() {
                    @Override
                    public void run() {
                        detach();
                    }
                });
            }
        }

        private void detach() {
            ViewGroup parent = getParent() instanceof ViewGroup ? (ViewGroup) getParent() : null;
            if (parent != null) {
                parent.removeView(this);
            }
            log("effect done (cubes)");
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }

        @Override
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }

        private static float smooth(float value) {
            return value * value * (3f - 2f * value);
        }

        private static int hash(int x, int y) {
            int h = x * 73856093 ^ y * 19349663;
            h ^= h >>> 13;
            h *= 0x5bd1e995;
            h ^= h >>> 15;
            return h;
        }
    }
}
