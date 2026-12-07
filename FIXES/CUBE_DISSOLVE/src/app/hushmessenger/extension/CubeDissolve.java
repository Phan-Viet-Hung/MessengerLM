package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/**
 * "Cube dissolve" transition between the chat list and a chat.
 *
 * <p>Messenger draws the chat list in {@code com.facebook.messenger.neue.MainActivity} and every
 * chat in a separate {@code *ThreadViewActivity}. A real shared-element morph between the two
 * windows is not possible without touching the Litho row internals, so this implementation
 * snapshots the outgoing window, slices it into a grid of cubes and blows the cubes apart while
 * the incoming window is already drawn underneath.</p>
 *
 * <p>The snapshot is taken in {@link Application.ActivityLifecycleCallbacks#onActivityPaused}
 * and replayed in {@code onActivityResumed} of the next activity, which means no host activity
 * has to be patched.</p>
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

    public static final int DEFAULT_DURATION = 380;
    public static final int DEFAULT_SIZE = 26;
    public static final int DEFAULT_SPREAD = 55;

    /** Snapshot older than this is not replayed; it means the app was simply backgrounded. */
    private static final long MAX_AGE_MS = 2500L;

    private static boolean installed;
    private static Bitmap lastBitmap;
    private static String lastClass = "";
    private static boolean lastThread;
    private static long lastAt;
    private static int failures;

    private CubeDissolve() {
    }

    // ------------------------------------------------------------------ setup

    public static void install(Application application) {
        if (application == null || installed) {
            return;
        }
        installed = true;
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            }

            @Override
            public void onActivityStarted(Activity activity) {
            }

            @Override
            public void onActivityResumed(Activity activity) {
                try {
                    replay(activity);
                } catch (Throwable error) {
                    failed(activity, "replay", error);
                }
            }

            @Override
            public void onActivityPaused(Activity activity) {
                try {
                    snapshot(activity);
                } catch (Throwable error) {
                    failed(activity, "snapshot", error);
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
            }
        });
    }

    // ------------------------------------------------------------------ lifecycle

    private static void snapshot(Activity activity) {
        if (activity == null || !enabled(activity)) {
            return;
        }
        boolean thread = isThread(activity);
        if (!thread && !isList(activity)) {
            return;
        }
        Bitmap bitmap = capture(activity);
        Bitmap old = lastBitmap;
        if (old != null && old != bitmap && !old.isRecycled()) {
            old.recycle();
        }
        lastBitmap = bitmap;
        lastClass = activity.getClass().getName();
        lastThread = thread;
        lastAt = SystemClock.uptimeMillis();
    }

    private static void replay(Activity activity) {
        if (activity == null) {
            return;
        }
        Bitmap bitmap = lastBitmap;
        String previous = lastClass;
        boolean previousThread = lastThread;
        long age = SystemClock.uptimeMillis() - lastAt;
        lastBitmap = null;
        lastClass = "";
        lastThread = false;
        lastAt = 0L;

        if (bitmap == null || bitmap.isRecycled() || age > MAX_AGE_MS) {
            recycle(bitmap);
            return;
        }
        if (!enabled(activity)) {
            recycle(bitmap);
            return;
        }
        boolean thread = isThread(activity);
        if (thread == previousThread) {
            recycle(bitmap);
            return;
        }
        SharedPreferences preferences = prefs(activity);
        if (thread) {
            if (!preferences.getBoolean(KEY_ENTER, true) || !isListName(previous)) {
                recycle(bitmap);
                return;
            }
        } else {
            if (!preferences.getBoolean(KEY_EXIT, true) || !isList(activity)) {
                recycle(bitmap);
                return;
            }
        }
        play(activity, bitmap);
    }

    private static boolean isThread(Activity activity) {
        String name = activity.getClass().getName();
        return name.contains("ThreadViewActivity") || name.contains("threadview.Thread");
    }

    private static boolean isList(Activity activity) {
        return isListName(activity.getClass().getName());
    }

    private static boolean isListName(String name) {
        return name != null && (name.endsWith("neue.MainActivity") || name.endsWith("MainActivity"));
    }

    // ------------------------------------------------------------------ capture / play

    public static Bitmap capture(Activity activity) {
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
            Log.e(TAG, "cube capture failed", error);
            return null;
        }
    }

    public static void play(Activity activity, Bitmap bitmap) {
        if (activity == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (activity.isFinishing()) {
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
            CubeView view = new CubeView(activity, bitmap, width, height, duration,
                    Math.max(8f, sizeDp * density), spread / 100f);
            root.addView(view, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            view.start();
        } catch (Throwable error) {
            recycle(bitmap);
            failed(activity, "play", error);
        }
    }

    /** Runs the effect once over the current screen; used by the Studio preview button. */
    public static void preview(final Activity activity) {
        final Bitmap bitmap = capture(activity);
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

    private static void failed(Activity activity, String stage, Throwable error) {
        failures++;
        Log.e(TAG, "cube " + stage + " failed", error);
        if (failures >= 3 && activity != null) {
            prefs(activity).edit().putBoolean(KEY_ENABLED, false).apply();
            Log.e(TAG, "cube dissolve disabled after repeated failures");
        }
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
        return prefs(context).getBoolean(KEY_ENABLED, true);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    // ------------------------------------------------------------------ view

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
