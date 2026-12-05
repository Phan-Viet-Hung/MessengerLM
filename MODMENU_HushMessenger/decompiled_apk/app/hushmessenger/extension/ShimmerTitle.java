package app.hushmessenger.extension;

import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.text.Layout;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ShimmerTitle implements Runnable, View.OnAttachStateChangeListener, View.OnLayoutChangeListener {
    static final long DRIFT_MS = 8000;
    private static final long FRAME_MS = 10;
    private static final long HIDDEN_CHECK_MS = 500;
    static final long PERIOD_MS = 6000;
    static final long SWEEP_MS = 1400;
    private LinearGradient colors;
    private boolean running;
    private LinearGradient sheen;
    private final int[] stops;
    private final TextView title;
    static final int[] DARK = {-16726273, -11756033, -8743169};
    static final int[] LIGHT = {-16756086, -16759883, -13681214};
    private static final int[] SHEEN = {16777215, -1275068417, 16777215};
    private static final Map<TextView, WeakReference<ShimmerTitle>> WORN = new WeakHashMap();
    private final Matrix move = new Matrix();
    private final Matrix across = new Matrix();
    private float shadedWidth = -1.0f;
    private float shadedHeight = -1.0f;
    private long startedAt = -1;

    private ShimmerTitle(TextView textView, int[] iArr) {
        this.title = textView;
        this.stops = iArr;
    }

    static void wear(TextView textView, boolean z) {
        if (WORN.containsKey(textView)) {
            return;
        }
        ShimmerTitle shimmerTitle = new ShimmerTitle(textView, z ? LIGHT : DARK);
        WORN.put(textView, new WeakReference<>(shimmerTitle));
        textView.setTextColor(-1);
        textView.addOnAttachStateChangeListener(shimmerTitle);
        textView.addOnLayoutChangeListener(shimmerTitle);
        if (textView.isAttachedToWindow()) {
            shimmerTitle.onViewAttachedToWindow(textView);
        }
    }

    static boolean wears(TextView textView) {
        return WORN.containsKey(textView);
    }

    static int[] stopsOf(TextView textView) {
        WeakReference<ShimmerTitle> weakReference = WORN.get(textView);
        ShimmerTitle shimmerTitle = weakReference == null ? null : weakReference.get();
        if (shimmerTitle == null) {
            return null;
        }
        return (int[]) shimmerTitle.stops.clone();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.startedAt = -1L;
        if (!this.running) {
            this.running = true;
            this.title.postOnAnimationDelayed(this, FRAME_MS);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        frame(this.startedAt >= 0 ? AnimationUtils.currentAnimationTimeMillis() - this.startedAt : 0L);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.running = false;
        this.title.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.running || !this.title.isAttachedToWindow()) {
            this.running = false;
            return;
        }
        if (!this.title.isShown()) {
            this.startedAt = -1L;
            this.title.postDelayed(this, HIDDEN_CHECK_MS);
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.startedAt < 0) {
            this.startedAt = jCurrentAnimationTimeMillis;
        }
        frame(jCurrentAnimationTimeMillis - this.startedAt);
        this.title.postOnAnimationDelayed(this, FRAME_MS);
    }

    static void frameFor(TextView textView, long j) {
        WeakReference<ShimmerTitle> weakReference = WORN.get(textView);
        ShimmerTitle shimmerTitle = weakReference == null ? null : weakReference.get();
        if (shimmerTitle != null) {
            shimmerTitle.frame(j);
        }
    }

    void frame(long j) {
        this.title.getPaint().setShader(shade(j));
        this.title.invalidate();
    }

    private Shader shade(long j) {
        float f;
        Layout layout = this.title.getLayout();
        if (layout == null || layout.getLineCount() == 0) {
            return null;
        }
        float fMin = Float.MAX_VALUE;
        float fMax = -3.4028235E38f;
        for (int i = 0; i < layout.getLineCount(); i++) {
            fMin = Math.min(fMin, layout.getLineLeft(i));
            fMax = Math.max(fMax, layout.getLineRight(i));
        }
        float fMax2 = Math.max(1.0f, fMax - fMin);
        float fMax3 = Math.max(1.0f, layout.getHeight());
        float f2 = 1.6f * fMax3;
        if (this.colors != null && fMax2 == this.shadedWidth && fMax3 == this.shadedHeight) {
            f = f2;
        } else {
            this.colors = new LinearGradient(0.0f, 0.0f, fMax2, 0.0f, this.stops, (float[]) null, Shader.TileMode.MIRROR);
            f = f2;
            this.sheen = new LinearGradient(0.0f, 0.0f, f, f2 * 0.35f, SHEEN, (float[]) null, Shader.TileMode.CLAMP);
            this.shadedWidth = fMax2;
            this.shadedHeight = fMax3;
        }
        this.move.setTranslate((drift(j) * 2.0f * fMax2) + fMin, 0.0f);
        this.colors.setLocalMatrix(this.move);
        float fSweep = sweep(j);
        if (fSweep < 0.0f) {
            return this.colors;
        }
        this.across.setTranslate((fMin - f) + (fSweep * (fMax2 + f)), 0.0f);
        this.sheen.setLocalMatrix(this.across);
        return new ComposeShader(this.colors, this.sheen, PorterDuff.Mode.SRC_OVER);
    }

    static float sweep(long j) {
        if (j < 0) {
            return -1.0f;
        }
        long j2 = j % PERIOD_MS;
        if (j2 < SWEEP_MS) {
            return j2 / 1400.0f;
        }
        return -1.0f;
    }

    static float drift(long j) {
        if (j <= 0) {
            return 0.0f;
        }
        return (j % DRIFT_MS) / 8000.0f;
    }
}
