package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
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
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;

/**
 * "Cube dissolve" transition between the chat list and a chat.
 *
 * <p>Messenger draws the chat list in {@code com.facebook.messenger.neue.MainActivity} and every
 * chat in {@code com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity}. A real
 * shared-element morph between the two windows is not possible without touching the Litho row
 * internals, so this implementation snapshots the outgoing window, slices it into a grid of cubes
 * and blows the cubes apart while the incoming window is already drawn underneath.</p>
 *
 * <p>The snapshot is taken in {@link Application.ActivityLifecycleCallbacks#onActivityPaused}
 * with {@link PixelCopy} (which can read hardware bitmaps) and replayed in
 * {@code onActivityResumed} of the next activity, so no host activity has to be patched.</p>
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

    public static final int DEFAULT_DURATION = 460;
    public static final int DEFAULT_SIZE = 26;
    public static final int DEFAULT_SPREAD = 55;

    /** Snapshot older than this is not replayed; it means the app was simply backgrounded. */
    private static final long MAX_AGE_MS = 2500L;

    /** With "every screen" on, a cold chat can take several seconds to resume: allow more time. */
    private static final long MAX_AGE_ALL_MS = 15000L;

    private static boolean installed;

    /** Ready-to-replay snapshot, kept strongly until it is consumed or replaced. */
    private static Bitmap lastBitmap;
    private static String lastClass = "";
    private static boolean lastThread;
    private static long lastAt;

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
    private static String copyError = "";
    private static int failures;
    private static int copyOk;
    private static int copyFail;

    /** Ring buffer of transition events; survives a Studio visit so the chat run stays visible. */
    private static final String[] history = new String[64];
    private static int historyNext;
    private static long historyStart = SystemClock.elapsedRealtime();

    /** Toggle values read once at startup: like the other features, changing them needs a restart. */
    private static boolean bootLoaded;
    private static boolean bootEnabled = true;
    private static boolean bootEnter = true;
    private static boolean bootExit = true;
    private static boolean bootDust = true;
    private static boolean bootAll = true;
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
        startCapture(activity, thread);
    }

    private static void startCapture(final Activity activity, final boolean thread) {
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
                                store(destination, className, thread, startedAt);
                            } else {
                                copyFail++;
                                copyError = "PixelCopy " + result;
                                log("copy fail code=" + result);
                                recycle(destination);
                                Bitmap fallback = captureLegacy(activity);
                                if (fallback != null) {
                                    store(fallback, className, thread, startedAt);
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
                store(fallback, className, thread, startedAt);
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
        String previous = lastClass;
        boolean previousThread = lastThread;
        long age = lastAt == 0L ? -1L : SystemClock.uptimeMillis() - lastAt;
        lastBitmap = null;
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
        play(activity, bitmap);
    }

    private static String shortName(String className) {
        if (className == null) {
            return "?";
        }
        int dot = className.lastIndexOf('.');
        return dot < 0 ? className : className.substring(dot + 1);
    }

    private static void store(Bitmap bitmap, String className, boolean thread, long startedAt) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Bitmap old = lastBitmap;
        lastBitmap = bitmap;
        lastClass = className;
        lastThread = thread;
        lastAt = startedAt;
        if (old != null && old != bitmap) {
            recycle(old);
        }
        log("stored " + shortName(className) + " " + bitmap.getWidth() + "x" + bitmap.getHeight());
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

    // ------------------------------------------------------------------ capture / play

    /** Software capture used only for the Studio preview and as a PixelCopy fallback. */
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
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            String info;
            if (dust) {
                DustView effect = new DustView(activity, bitmap, width, height, duration,
                        Math.max(5f, sizeDp * density * 0.3f), spread / 100f);
                root.addView(effect, params);
                effect.start();
                info = "dust " + width + "x" + height + " particles=" + effect.particles()
                        + " duration=" + duration;
            } else {
                CubeView effect = new CubeView(activity, bitmap, width, height, duration,
                        Math.max(8f, sizeDp * density), spread / 100f);
                root.addView(effect, params);
                effect.start();
                info = "cubes " + width + "x" + height + " cells=" + effect.cells()
                        + " duration=" + duration;
            }
            lastPlayInfo = "added " + info;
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
        activity.getWindow().getDecorView().postDelayed(new Runnable() {
            @Override
            public void run() {
                play(activity, bitmap);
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
                || preferences.getBoolean(KEY_ALL, true) != bootAll;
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
        builder.append("enabled=").append(preferences.getBoolean(KEY_ENABLED, true))
                .append(" enter=").append(preferences.getBoolean(KEY_ENTER, true))
                .append(" exit=").append(preferences.getBoolean(KEY_EXIT, true))
                .append(" all=").append(preferences.getBoolean(KEY_ALL, true))
                .append(" dust=").append(preferences.getBoolean(KEY_DUST, true)).append('\n');
        builder.append("duration=").append(preferences.getInt(KEY_DURATION, DEFAULT_DURATION))
                .append(" size=").append(preferences.getInt(KEY_SIZE, DEFAULT_SIZE))
                .append(" spread=").append(preferences.getInt(KEY_SPREAD, DEFAULT_SPREAD)).append('\n');
        builder.append("pause: ").append(lastPauseInfo).append('\n');
        builder.append("resume: ").append(lastResumeInfo).append('\n');
        builder.append("decision: ").append(lastDecision).append('\n');
        builder.append("snapshot: ")
                .append(bitmap == null ? "none" : bitmap.getWidth() + "x" + bitmap.getHeight())
                .append(" age=").append(age < 0 ? "-" : age + "ms")
                .append(" class=").append(lastClass).append('\n');
        builder.append("copy: ").append(copyInFlight ? "in-flight" : "idle")
                .append(" error=").append(copyError.length() == 0 ? "-" : copyError).append('\n');
        builder.append("play: ").append(lastPlayInfo.length() == 0 ? "-" : lastPlayInfo).append('\n');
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
        private final int[] colors;
        private long start;
        private boolean finished;

        DustView(Context context, Bitmap bitmap, int width, int height, long duration,
                 float cellPx, float spread) {
            super(context);
            this.sharp = bitmap;
            this.baseWidth = Math.max(1, width);
            this.baseHeight = Math.max(1, height);
            this.duration = Math.max(120L, duration);
            this.spread = Math.max(0f, Math.min(1f, spread));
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
                delay[found] = r1 * 0.30f;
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

            float sharpAlpha = 1f - smooth(Math.min(1f, progress / 0.30f));
            if (sharpAlpha > 0.01f) {
                imagePaint.setAlpha((int) (255f * sharpAlpha));
                canvas.drawBitmap(sharp, null, full, imagePaint);
            }
            float blurIn = smooth(Math.min(1f, progress / 0.22f));
            float blurOut = 1f - smooth(Math.max(0f, (progress - 0.45f) / 0.55f));
            float blurAlpha = blurIn * blurOut;
            if (blurAlpha > 0.01f) {
                imagePaint.setAlpha((int) (255f * blurAlpha));
                canvas.drawBitmap(soft, null, full, imagePaint);
            }

            for (int i = 0; i < count; i++) {
                float delay = delays[i];
                float local = progress <= delay ? 0f : (progress - delay) / (1f - delay);
                if (local <= 0f) {
                    continue;
                }
                float eased = local * local;
                float alpha = 1f - local;
                alpha *= alpha;
                if (alpha < 0.02f) {
                    continue;
                }
                float size = sizes[i] * (1f - 0.8f * eased);
                if (size < 0.6f) {
                    continue;
                }
                float cx = px[i] + vx[i] * eased;
                float cy = py[i] + vy[i] * eased - baseHeight * 0.03f * eased;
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
        private long start;
        private boolean finished;

        CubeView(Context context, Bitmap bitmap, int width, int height, long duration,
                 float cellPx, float spread) {
            super(context);
            this.bitmap = bitmap;
            this.baseWidth = Math.max(1, width);
            this.baseHeight = Math.max(1, height);
            this.bitmapWidth = bitmap.getWidth();
            this.bitmapHeight = bitmap.getHeight();
            this.duration = Math.max(80L, duration);
            this.spread = Math.max(0f, Math.min(1f, spread));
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

            for (int row = 0; row < rows; row++) {
                int srcTop = row * bitmapHeight / rows;
                int srcBottom = (row + 1) * bitmapHeight / rows;
                if (srcBottom <= srcTop) {
                    continue;
                }
                float centerY = (row + 0.5f) * cellHeight;
                for (int col = 0; col < cols; col++) {
                    int srcLeft = col * bitmapWidth / cols;
                    int srcRight = (col + 1) * bitmapWidth / cols;
                    if (srcRight <= srcLeft) {
                        continue;
                    }
                    int seed = hash(col, row);
                    float r1 = (seed & 0xFFFF) / 65535f;
                    float r2 = ((seed >>> 16) & 0xFFFF) / 65535f;
                    float delay = r1 * 0.30f;
                    float local = progress <= delay ? 0f : (progress - delay) / (1f - delay);
                    if (local > 1f) {
                        local = 1f;
                    }
                    float eased = local * local;
                    int alpha = (int) (255f * (1f - eased));
                    if (alpha <= 2) {
                        continue;
                    }
                    src.set(srcLeft, srcTop, srcRight, srcBottom);

                    float centerX = (col + 0.5f) * cellWidth;
                    float directionX = centerX / baseWidth - 0.5f;
                    float directionY = centerY / baseHeight - 0.5f;
                    float angle = (float) Math.atan2(directionY, directionX) + (r2 - 0.5f) * 1.1f;
                    float distance = spread * eased * (0.14f + 0.16f * r2) * baseWidth;
                    float dx = (float) Math.cos(angle) * distance;
                    float dy = (float) Math.sin(angle) * distance - baseHeight * 0.03f * eased;
                    float scale = (1f - 0.45f * eased) * globalScale;
                    float halfWidth = cellWidth * 0.5f * scale;
                    float halfHeight = cellHeight * 0.5f * scale;
                    dst.set(centerX - halfWidth + dx, centerY - halfHeight + dy,
                            centerX + halfWidth + dx, centerY + halfHeight + dy);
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

        private static int hash(int x, int y) {
            int h = x * 73856093 ^ y * 19349663;
            h ^= h >>> 13;
            h *= 0x5bd1e995;
            h ^= h >>> 15;
            return h;
        }
    }
}
