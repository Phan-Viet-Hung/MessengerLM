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
 * pauses after a tap on the row / back button. Confirmed exit effects are re-hosted on a newly
 * resumed helper Activity if Messenger covers the original MainActivity window.</p>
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
    /** Recovery dissolve: blocks scatter outward then reassemble into the target. */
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
    private static Target activeEffectTarget;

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
        long now = SystemClock.uptimeMillis();
        boolean preserveRowNavigation = !tapFromChat
                && lastListCaptureAt != 0L && now >= lastListCaptureAt
                && now - lastListCaptureAt < 1500L;
        if (SystemClock.uptimeMillis() < chatExitUntil) {
            // The chat exit dissolve is already animating this transition. Storing the chat
            // screenshot here made the next resume replay a stale chat picture on top of the
            // list, which reads as "it jumped back to the chat and left again on its own".
            log("pause " + simple(activity) + " (chat exit playing)");
            if (!preserveRowNavigation) {
                discardTap();
            } else {
                log("pause preserved recent list-row navigation");
            }
            stopObserving(activity);
            return;
        }
        // MainActivity may pause between a row tap and the cached chat fragment's onResume.
        // Preserve that tap and its PixelCopy instead of discardTap() clearing the enter signal.
        if (preserveRowNavigation) {
            log("pause preserved recent list-row navigation");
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
            // Messenger may put a helper Activity above MainActivity immediately after the
            // thread fragment pauses. Re-host the running exit effect on that visible window.
            boolean moved = moveExitEffectToActivity(activity);
            Bitmap pending = lastBitmap;
            lastBitmap = null;
            lastTarget = null;
            lastClass = "";
            lastThread = false;
            lastAt = 0L;
            recycle(pending);
            lastDecision = moved ? "exit overlay moved" : "chat exit playing";
            log("resume " + simple(activity) + (moved
                    ? " -> moved exit overlay" : " -> skipped (chat exit playing)"));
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

    /**
     * Re-hosts a running exit dissolve when a helper Activity covers the MainActivity window.
     * Copy the bitmap before detaching: CubeView releases its bitmap when its view is detached.
     */
    private static boolean moveExitEffectToActivity(Activity activity) {
        if (activity == null || activity.isFinishing() || !"exit".equals(activeEffectKind)) {
            return false;
        }
        View oldEffect = activeEffect.get();
        if (oldEffect == null || oldEffect.getParent() == null
                || oldEffect.getRootView() == activity.getWindow().getDecorView()
                || activeEffectBitmap == null || activeEffectBitmap.isRecycled()) {
            return false;
        }
        try {
            View decor = activity.getWindow().getDecorView();
            if (decor.getWidth() < 32 || decor.getHeight() < 32) {
                // Not laid out yet (or a zero-size helper window): keep the original effect on
                // MainActivity instead of replacing it with an invisible one.
                log("exit overlay keep (helper not laid out)");
                return false;
            }
        } catch (Throwable ignored) {
        }
        Bitmap copy;
        try {
            copy = activeEffectBitmap.copy(Bitmap.Config.ARGB_8888, false);
        } catch (Throwable error) {
            log("exit overlay move copy failed " + describe(error));
            return false;
        }
        if (copy == null) {
            return false;
        }
        Target target = activeEffectTarget;
        ViewGroup oldParent = oldEffect.getParent() instanceof ViewGroup
                ? (ViewGroup) oldEffect.getParent() : null;
        if (oldParent != null) {
            oldParent.removeView(oldEffect);
        }
        activeEffect = new java.lang.ref.WeakReference<View>(null);
        activeEffectBitmap = null;
        activeEffectKind = "";
        activeEffectTarget = null;
        log("exit overlay re-hosted on " + simple(activity));
        play(activity, copy, target, "exit");
        return true;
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
        // Consume the list-row marker only after the new chat has resumed. Keeping it after this
        // point made a genuine quick Back look like another list -> chat transaction.
        if (openingChat) {
            lastListCaptureAt = 0L;
        }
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
        final boolean wasChatOpen = chatOpen;
        chatOpen = false;
        // Do not erase a list-row tap here. Messenger can pause the cached thread fragment
        // as part of the same Fragment transaction that opens the next chat. If this callback
        // clears pendingEnter / lastListCaptureAt, the following onChatResumed() sees no evidence
        // of the row tap and the second visit to the same thread is silently skipped.
        final boolean recentListNavigation = lastListCaptureAt != 0L
                && pausedAt >= lastListCaptureAt
                && pausedAt - lastListCaptureAt < 1500L;
        if (!recentListNavigation) {
            pendingEnter = false;
            lastListCaptureAt = 0L;
        }
        lastTapCaptureAt = 0L;
        if (!wasChatOpen) {
            log("chat exit skipped (chat was not open)");
            return;
        }
        if (recentListNavigation) {
            // A row tap means this pause belongs to list -> chat navigation, not a user exit.
            // This event-based test replaces the old 600 ms timer that suppressed real fast backs.
            log("chat exit skipped (list navigation)");
            return;
        }
        if (!enabled(activity) || !exitEnabled(activity)) {
            log("chat exit skipped (disabled)");
            return;
        }
        if (exitPlayedAt != 0L && pausedAt - exitPlayedAt < 900L) {
            log("chat exit skipped (already played on back tap)");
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
        // A pause this close to any dissolve that just started is the fragment transaction
        // settling, not a back press: never stack an exit on the enter that just began.
        if (SystemClock.uptimeMillis() - lastPlayAt < 160L) {
            log("chat exit abandoned (effect just started)");
            recycle(bitmap);
            return;
        }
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
                            log("chat exit copy abandoned (effect just started)");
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
                    }
                    moved = false;
                    edgeBackGesture = false;
                }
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
            boolean recover = preferences.getBoolean(KEY_RECOVER, false);
            float targetX = target == null ? width * 0.5f : target.x * width;
            float targetY = target == null ? height * 0.5f : target.y * height;
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            long now = SystemClock.uptimeMillis();
            // A confirmed user exit takes priority over an enter animation. The old 600 ms
            // guard dropped legitimate Back actions immediately after opening.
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
                activeEffectTarget = null;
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
            activeEffectTarget = target;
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
        builder.append("build=r5 nav-aware\n");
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
