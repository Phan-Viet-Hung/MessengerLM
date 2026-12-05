package app.hushmessenger.extension;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
public final class LiquidGlassTabsView extends View {
    private static final float PRESSED_CONTENT_SCALE = 1.2f;
    private static final float PRESSED_SCALE = 1.3928572f;
    private int activePointer;
    private boolean animating;
    private boolean backdropDirty;
    private final LiquidGlassCore.BackdropBuffer baseDockLayer;
    private boolean cancelled;
    private final Path clipPath;
    private float collapse;
    private final LiquidGlassCore.Spring collapseSpring;
    private boolean collapsed;
    private float contentLeft;
    private boolean delegatedHold;
    private final RectF dock;
    private final LiquidGlassCore.BackdropBuffer dockBackdrop;
    private int dockHeightDp;
    private int dockInsetDp;
    private final DockLens dockRefraction;
    private int dockWidthPercent;
    private float downX;
    private float downY;
    private boolean drawnContent;
    private final RectF droplet;
    private final Path dropletPath;
    private final RectF edge;
    private float fittedFontSize;
    private Label[] fittedLabels;
    private String[] fittedTitles;
    private float fittedWidth;
    private final Choreographer.FrameCallback frameCallback;
    private final DockLens glass;
    private final Matrix gradientMatrix;
    private boolean hapticsEnabled;
    private final LiquidGlassCore.Spring heightSpring;
    private final Runnable hold;
    private boolean horizontalDrag;
    private BackdropHost host;
    private final Paint iconPaint;
    private TabIconRenderer iconRenderer;
    private final DockLens innerDockRefraction;
    private final LinearGradient innerGradient;
    private final RectF innerShadowRect;
    private final TextPaint labelPaint;
    private boolean labels;
    private boolean lastHardware;
    private float lastTouchX;
    private boolean lightTheme;
    private int maxDockWidthDp;
    private boolean motionAllowed;
    private IntPredicate onTabHeld;
    private IntConsumer onTabSelected;
    private final RectF opticalDock;
    private float opticsStrength;
    private final Paint p;
    private float press;
    private final LiquidGlassCore.Spring pressSpring;
    private float pressTarget;
    private final LiquidGlassCore.BackdropBuffer pressedDockLayer;
    private long prevFrameNanos;
    private int recordedHeight;
    private int recordedWidth;
    private boolean reducedMotion;
    private Runnable renderFailureHandler;
    private boolean renderingFailed;
    private final LinearGradient rimGradient;
    private float scaleX;
    private float scaleY;
    private boolean sceneDirty;
    private int selectedTab;
    private final LiquidGlassCore.Spring stretchSpring;
    private String[] tabTitles;
    private float targetPos;
    private int tintOpacity;
    private final LiquidGlassCore.Spring valueSpring;
    private int visibleBottom;
    private float visualPos;
    private final LiquidGlassCore.Spring widthSpring;

    public interface BackdropHost {
        void drawLiveSource(View view, Canvas canvas);

        int selectedGlowColor();
    }

    public interface TabIconRenderer {
        void drawIcon(Canvas canvas, int i, float f, float f2, float f3, int i2, Paint paint);
    }

    void setRenderFailureHandler(Runnable runnable) {
        this.renderFailureHandler = runnable;
    }

    boolean hasRenderingFailed() {
        return this.renderingFailed;
    }

    boolean hasDrawnContent() {
        return this.drawnContent;
    }

    void setDockWidthPercent(int i) {
        int iMax = Math.max(75, Math.min(100, i));
        if (this.dockWidthPercent == iMax) {
            return;
        }
        this.dockWidthPercent = iMax;
        invalidateBackdrop();
    }

    public void invalidateContent() {
        invalidate();
    }

    void setVisibleBottom(int i) {
        if (this.visibleBottom == i) {
            return;
        }
        this.visibleBottom = i;
        invalidateBackdrop();
    }

    public void invalidateBackdrop() {
        this.backdropDirty = true;
        this.sceneDirty = true;
        invalidate();
    }

    public boolean isInteracting() {
        return this.animating || this.activePointer != -1;
    }

    void cancelInput() {
        if (this.activePointer != -1 || this.animating) {
            cancelGesture();
        }
    }

    public void setTintOpacity(int i) {
        if (i != this.tintOpacity) {
            this.tintOpacity = i;
            invalidateBackdrop();
        }
    }

    public void setHapticsEnabled(boolean z) {
        this.hapticsEnabled = z;
    }

    public void setOpticsStrength(float f) {
        float fMax = Math.max(0.3f, Math.min(1.8f, f));
        if (this.opticsStrength != fMax) {
            this.opticsStrength = fMax;
            invalidateBackdrop();
        }
    }

    public void setDockMetrics(int i, int i2, int i3) {
        if (this.dockHeightDp == i && this.dockInsetDp == i2 && this.maxDockWidthDp == i3) {
            return;
        }
        this.dockHeightDp = Math.max(44, Math.min(72, i));
        this.dockInsetDp = Math.max(0, i2);
        this.maxDockWidthDp = Math.max(0, i3);
        requestLayout();
        invalidateContent();
        invalidateBackdrop();
    }

    public void setLightTheme(boolean z) {
        if (this.lightTheme != z) {
            this.lightTheme = z;
            invalidateContent();
            invalidateBackdrop();
        }
    }

    public void setReduceMotion(boolean z) {
        if (this.reducedMotion == z) {
            return;
        }
        this.reducedMotion = z;
        if (z) {
            cancelGesture();
        }
        invalidate();
    }

    public void setMotionAllowed(boolean z) {
        this.motionAllowed = z;
        if (!z) {
            cancelGesture();
        }
        invalidate();
    }

    void setCollapsed(boolean z) {
        if (this.collapsed == z) {
            return;
        }
        this.collapsed = z;
        this.collapseSpring.animateTo(z ? 1.0f : 0.0f);
        startAnim();
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-LiquidGlassTabsView, reason: not valid java name */
    /* synthetic */ void m24lambda$0$apphushmessengerextensionLiquidGlassTabsView() {
        if (this.activePointer != -1 && !this.horizontalDrag && !this.cancelled) {
            this.delegatedHold = this.onTabHeld != null && this.onTabHeld.test(nearest(this.downX));
        }
    }

    private void mapGradient(Shader shader, RectF rectF) {
        this.gradientMatrix.setScale(rectF.width(), rectF.height());
        this.gradientMatrix.postTranslate(rectF.left, rectF.top);
        shader.setLocalMatrix(this.gradientMatrix);
    }

    public LiquidGlassTabsView(Context context) {
        super(context);
        this.backdropDirty = true;
        this.sceneDirty = true;
        this.visibleBottom = Integer.MAX_VALUE;
        this.dockWidthPercent = 100;
        this.motionAllowed = true;
        this.hapticsEnabled = true;
        this.dockHeightDp = 64;
        this.dockInsetDp = 17;
        this.maxDockWidthDp = 350;
        this.opticsStrength = 1.0f;
        this.tintOpacity = 24;
        this.tabTitles = new String[0];
        this.selectedTab = 0;
        this.labels = true;
        this.collapseSpring = new LiquidGlassCore.Spring(0.0f);
        this.hold = new Runnable() { // from class: app.hushmessenger.extension.LiquidGlassTabsView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m24lambda$0$apphushmessengerextensionLiquidGlassTabsView();
            }
        };
        this.labelPaint = new TextPaint(129);
        this.fittedLabels = new Label[0];
        this.fittedWidth = -1.0f;
        this.fittedFontSize = -1.0f;
        this.glass = new DockLens();
        this.dockRefraction = new DockLens();
        this.innerDockRefraction = new DockLens();
        this.dockBackdrop = new LiquidGlassCore.BackdropBuffer();
        this.baseDockLayer = new LiquidGlassCore.BackdropBuffer();
        this.pressedDockLayer = new LiquidGlassCore.BackdropBuffer();
        this.iconPaint = new Paint(3);
        this.valueSpring = new LiquidGlassCore.Spring(0.0f);
        this.pressSpring = new LiquidGlassCore.Spring(0.0f);
        this.stretchSpring = new LiquidGlassCore.Spring(0.0f);
        this.widthSpring = new LiquidGlassCore.Spring(1.0f);
        this.heightSpring = new LiquidGlassCore.Spring(1.0f);
        this.visualPos = 0.0f;
        this.targetPos = 0.0f;
        this.press = 0.0f;
        this.pressTarget = 0.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.activePointer = -1;
        this.p = new Paint(1);
        this.gradientMatrix = new Matrix();
        this.rimGradient = new LinearGradient(0.0f, 0.0f, 0.4f, 1.0f, new int[]{-385875969, 822083583, 150994943, 1090519039, -1593835521}, new float[]{0.0f, 0.22f, 0.48f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
        this.innerGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{369098752, 0, 805306368}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.dock = new RectF();
        this.droplet = new RectF();
        this.innerShadowRect = new RectF();
        this.opticalDock = new RectF();
        this.edge = new RectF();
        this.clipPath = new Path();
        this.dropletPath = new Path();
        this.frameCallback = new Choreographer.FrameCallback() { // from class: app.hushmessenger.extension.LiquidGlassTabsView.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                if (!LiquidGlassTabsView.this.isAttachedToWindow()) {
                    LiquidGlassTabsView.this.animating = false;
                    return;
                }
                float fMax = LiquidGlassTabsView.this.prevFrameNanos == 0 ? 0.008f : Math.max(0.0f, Math.min(0.04f, (j - LiquidGlassTabsView.this.prevFrameNanos) / 1.0E9f));
                LiquidGlassTabsView.this.prevFrameNanos = j;
                LiquidGlassTabsView.this.valueSpring.setConfig(1000.0f, 1.0f);
                LiquidGlassTabsView.this.valueSpring.animateTo(LiquidGlassTabsView.this.targetPos);
                boolean zUpdate = LiquidGlassTabsView.this.valueSpring.update(fMax);
                LiquidGlassTabsView.this.visualPos = LiquidGlassTabsView.this.valueSpring.getValue();
                LiquidGlassTabsView.this.collapseSpring.setConfig(320.0f, 0.92f);
                boolean zUpdate2 = zUpdate | LiquidGlassTabsView.this.collapseSpring.update(fMax);
                float f = LiquidGlassTabsView.this.collapse;
                LiquidGlassTabsView.this.collapse = Math.max(0.0f, Math.min(1.0f, LiquidGlassTabsView.this.collapseSpring.getValue()));
                if (Math.abs(f - LiquidGlassTabsView.this.collapse) > 1.0E-4f) {
                    LiquidGlassTabsView.this.backdropDirty = true;
                }
                boolean z = (!LiquidGlassTabsView.this.horizontalDrag || LiquidGlassTabsView.this.activePointer == -1 || LiquidGlassTabsView.this.cancelled) ? false : true;
                LiquidGlassTabsView.this.stretchSpring.setConfig(300.0f, 0.5f);
                LiquidGlassTabsView.this.stretchSpring.animateTo(z ? Math.max(-1.0f, Math.min(1.0f, LiquidGlassTabsView.this.valueSpring.getVelocity() / (Math.max(1, LiquidGlassTabsView.this.tabTitles.length - 1) * 10.0f))) : 0.0f);
                boolean zUpdate3 = zUpdate2 | LiquidGlassTabsView.this.stretchSpring.update(fMax);
                LiquidGlassTabsView.this.pressSpring.setConfig(1000.0f, 1.0f);
                LiquidGlassTabsView.this.pressSpring.animateTo(LiquidGlassTabsView.this.pressTarget);
                boolean zUpdate4 = zUpdate3 | LiquidGlassTabsView.this.pressSpring.update(fMax);
                float f2 = LiquidGlassTabsView.this.press;
                LiquidGlassTabsView.this.press = Math.max(0.0f, Math.min(1.0f, LiquidGlassTabsView.this.pressSpring.getValue()));
                if (Math.abs(f2 - LiquidGlassTabsView.this.press) > 1.0E-4f) {
                    LiquidGlassTabsView.this.backdropDirty = true;
                }
                LiquidGlassTabsView.this.widthSpring.setConfig(250.0f, 0.6f);
                LiquidGlassTabsView.this.heightSpring.setConfig(250.0f, 0.7f);
                LiquidGlassTabsView.this.widthSpring.animateTo(LiquidGlassTabsView.this.pressTarget > 0.0f ? 1.3928572f : 1.0f);
                LiquidGlassTabsView.this.heightSpring.animateTo(LiquidGlassTabsView.this.pressTarget > 0.0f ? 1.3928572f : 1.0f);
                boolean zUpdate5 = zUpdate4 | LiquidGlassTabsView.this.widthSpring.update(fMax) | LiquidGlassTabsView.this.heightSpring.update(fMax);
                LiquidGlassTabsView.this.scaleX = Math.min(1.52f, LiquidGlassTabsView.this.widthSpring.getValue());
                LiquidGlassTabsView.this.scaleY = Math.min(1.52f, LiquidGlassTabsView.this.heightSpring.getValue());
                LiquidGlassTabsView.this.invalidate();
                if (zUpdate5) {
                    Choreographer.getInstance().postFrameCallback(this);
                } else {
                    LiquidGlassTabsView.this.visualPos = LiquidGlassTabsView.this.targetPos;
                    LiquidGlassTabsView.this.animating = false;
                }
            }
        };
        this.lightTheme = (context.getResources().getConfiguration().uiMode & 48) != 32;
        this.glass.setTabProfile();
        this.dockRefraction.setTabProfile();
        this.innerDockRefraction.setTabProfile();
        this.labelPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        this.labelPaint.setTextAlign(Paint.Align.CENTER);
        setImportantForAccessibility(2);
    }

    public void bind(BackdropHost backdropHost, TabIconRenderer tabIconRenderer, IntConsumer intConsumer, IntPredicate intPredicate) {
        this.host = backdropHost;
        this.iconRenderer = tabIconRenderer;
        this.onTabSelected = intConsumer;
        this.onTabHeld = intPredicate;
    }

    public void setTabs(String[] strArr, boolean z, int i, boolean z2) {
        if (this.tabTitles != strArr || this.labels != z) {
            if (this.tabTitles.length != strArr.length) {
                z2 = true;
            }
            invalidateContent();
        }
        this.tabTitles = strArr;
        this.labels = z;
        int iMax = Math.max(0, Math.min(this.tabTitles.length - 1, i));
        if (z2) {
            resetGesture(iMax);
            invalidateContent();
        } else if (iMax != this.selectedTab) {
            this.selectedTab = iMax;
            if (this.activePointer == -1 && !this.cancelled) {
                this.targetPos = iMax;
                startAnim();
            }
        }
    }

    public void cancelGesture() {
        resetGesture(this.selectedTab);
        invalidate();
    }

    private void resetGesture(int i) {
        removeCallbacks(this.hold);
        Choreographer.getInstance().removeFrameCallback(this.frameCallback);
        if (this.horizontalDrag && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.delegatedHold = false;
        this.cancelled = false;
        this.horizontalDrag = false;
        this.animating = false;
        this.activePointer = -1;
        this.selectedTab = i;
        float f = i;
        this.visualPos = f;
        this.targetPos = f;
        this.valueSpring.snapTo(f);
        this.pressSpring.snapTo(0.0f);
        this.widthSpring.snapTo(1.0f);
        this.heightSpring.snapTo(1.0f);
        this.stretchSpring.snapTo(0.0f);
        this.pressTarget = 0.0f;
        this.press = 0.0f;
        this.scaleY = 1.0f;
        this.scaleX = 1.0f;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        resetGesture(this.selectedTab);
        this.drawnContent = false;
        this.sceneDirty = true;
        this.dockBackdrop.clear();
        this.baseDockLayer.clear();
        this.pressedDockLayer.clear();
        this.backdropDirty = true;
        super.onDetachedFromWindow();
    }

    int dp(float f) {
        return Math.round(f * getResources().getDisplayMetrics().density);
    }

    int dockHeight() {
        return Math.round(dp(this.dockHeightDp) + ((dp(46.0f) - dp(this.dockHeightDp)) * this.collapse));
    }

    int dockTop(int i) {
        return Math.round((((i - dp(this.dockHeightDp)) * 0.5f) + dp(this.dockHeightDp)) - dockHeight());
    }

    int dockInset(int i) {
        int iMax = Math.max(dp(this.dockInsetDp), Math.round(((100 - this.dockWidthPercent) * i) / 200.0f));
        return this.maxDockWidthDp == 0 ? iMax : Math.max(iMax, (i - dp(this.maxDockWidthDp)) / 2);
    }

    private float pixels(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    private float sp(float f) {
        return TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    private boolean motionEnabled() {
        return !this.reducedMotion && this.motionAllowed && ValueAnimator.areAnimatorsEnabled();
    }

    private void startAnim() {
        if (!motionEnabled()) {
            this.collapse = this.collapsed ? 1.0f : 0.0f;
            this.collapseSpring.snapTo(this.collapse);
            this.backdropDirty = true;
            this.visualPos = this.activePointer == -1 ? this.selectedTab : this.targetPos;
            this.valueSpring.snapTo(this.visualPos);
            this.pressSpring.snapTo(0.0f);
            this.stretchSpring.snapTo(0.0f);
            this.widthSpring.snapTo(1.0f);
            this.heightSpring.snapTo(1.0f);
            this.press = 0.0f;
            this.scaleY = 1.0f;
            this.scaleX = 1.0f;
            Choreographer.getInstance().removeFrameCallback(this.frameCallback);
            this.animating = false;
            if (this.activePointer == -1) {
                this.pressTarget = 0.0f;
            }
            invalidate();
            return;
        }
        if (!this.animating && isAttachedToWindow()) {
            this.animating = true;
            this.prevFrameNanos = 0L;
            Choreographer.getInstance().postFrameCallback(this.frameCallback);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.renderingFailed) {
            return;
        }
        int iSave = canvas.save();
        try {
            try {
                drawGlass(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        } catch (LinkageError | RuntimeException e) {
            this.renderingFailed = true;
            cancelInput();
            setVisibility(4);
            if (this.renderFailureHandler != null) {
                post(this.renderFailureHandler);
            }
        }
    }

    private void drawGlass(Canvas canvas) throws Throwable {
        int iRound;
        LiquidGlassCore.BackdropBuffer backdropBuffer;
        float f;
        float f2;
        Canvas canvas2;
        float f3;
        float f4;
        boolean z;
        if (getWidth() <= dp(28.0f) || getHeight() <= dp(64.0f) || this.tabTitles.length == 0 || this.iconRenderer == null) {
            return;
        }
        int iMax = Math.max(1, this.tabTitles.length);
        int iDockInset = dockInset(getWidth());
        int iDockTop = dockTop(getHeight());
        float fMin = Math.min(dp(16.0f), Math.max(0.0f, ((getWidth() - (iDockInset * 2)) - (dp(48.0f) * iMax)) * 0.5f)) * this.collapse;
        this.dock.set(iDockInset + fMin, iDockTop, (getWidth() - iDockInset) - fMin, iDockTop + dockHeight());
        if (this.dock.width() <= dp(8.0f)) {
            return;
        }
        this.contentLeft = this.dock.left;
        float fWidth = (this.dock.width() - dp(8.0f)) / iMax;
        boolean z2 = this.lightTheme;
        float fMin2 = Math.min(pixels(16.0f) * this.press, Math.max(0.0f, (getWidth() - this.dock.width()) - pixels(4.0f)));
        float fHeight = (this.dock.height() * fMin2) / Math.max(1.0f, this.dock.width());
        this.dock.inset((-fMin2) * 0.5f, (-fHeight) * 0.5f);
        int i = z2 ? -525827 : -16315630;
        float fMax = Math.max(0.0f, Math.min(1.0f, this.tintOpacity / 100.0f));
        if (z2) {
            iRound = (Math.round((fMax * 140.0f) + 65.0f) << 24) | 16448250;
        } else {
            iRound = (Math.round((fMax * 140.0f) + 65.0f) << 24) | 1184274;
        }
        if (this.labels) {
            fitLabels(fWidth);
        }
        float fMax2 = Math.max(-1.0f, Math.min(1.0f, this.stretchSpring.getValue()));
        float fPixels = pixels(2.0f);
        float fMin3 = Math.min(getHeight(), this.visibleBottom) - fPixels;
        if (fMin3 <= fPixels) {
            return;
        }
        float fMin4 = Math.min(getWidth() - (fPixels * 2.0f), (this.scaleX * fWidth) / (1.0f - Math.max(-0.2f, Math.min(0.2f, fMax2 * 0.75f))));
        float fMin5 = Math.min(fMin3 - fPixels, (this.dock.height() - dp(8.0f)) * this.scaleY * (1.0f - Math.max(-0.2f, Math.min(0.2f, fMax2 * 0.25f))));
        float f5 = fMin4 * 0.5f;
        float fMax3 = Math.max(f5 + fPixels, Math.min((getWidth() - f5) - fPixels, tabX(this.visualPos, fWidth)));
        float f6 = fMin5 * 0.5f;
        float fMax4 = Math.max(fPixels + f6, Math.min(fMin3 - f6, this.dock.centerY()));
        this.droplet.set(fMax3 - f5, fMax4 - f6, fMax3 + f5, fMax4 + f6);
        float fMin6 = Math.min(fMin4, fMin5) * 0.5f;
        this.dropletPath.rewind();
        this.dropletPath.addRoundRect(this.droplet, fMin6, fMin6, Path.Direction.CW);
        boolean z3 = (this.activePointer == -1 || this.cancelled || this.delegatedHold || !motionEnabled()) ? false : true;
        boolean z4 = this.press > 1.0E-4f;
        float f7 = (this.press * 0.20000005f) + 1.0f;
        boolean z5 = (this.recordedWidth == getWidth() && this.recordedHeight == getHeight() && this.lastHardware == canvas.isHardwareAccelerated()) ? false : true;
        this.lastHardware = canvas.isHardwareAccelerated();
        if (this.sceneDirty || z5) {
            Canvas canvasBegin = this.dockBackdrop.begin(canvas, getWidth(), getHeight());
            canvasBegin.drawColor(i);
            if (this.host != null) {
                this.host.drawLiveSource(this, canvasBegin);
            }
            this.dockBackdrop.publish();
            this.sceneDirty = false;
        }
        if (this.backdropDirty || z5) {
            drawDock(this.baseDockLayer.begin(canvas, getWidth(), getHeight()), this.dock, iRound, this.dockRefraction, 24.0f, 24.0f);
            this.baseDockLayer.publish();
            this.backdropDirty = false;
            this.recordedWidth = getWidth();
            this.recordedHeight = getHeight();
        }
        int iSave = canvas.save();
        this.clipPath.rewind();
        float fMin7 = Math.min(this.dock.width(), this.dock.height()) * 0.5f;
        this.clipPath.addRoundRect(this.dock, fMin7, fMin7, Path.Direction.CW);
        canvas.clipPath(this.clipPath);
        canvas.clipOutPath(this.dropletPath);
        this.baseDockLayer.drawRaw(canvas);
        canvas.restoreToCount(iSave);
        LiquidGlassCore.BackdropBuffer backdropBuffer2 = this.baseDockLayer;
        if (z4 || z3) {
            Canvas canvasBegin2 = this.pressedDockLayer.begin(canvas, getWidth(), getHeight());
            this.opticalDock.set(this.dock);
            this.opticalDock.inset(fMin2 * 0.5f, pixels(4.0f) + (fHeight * 0.5f));
            drawDock(canvasBegin2, this.opticalDock, iRound, this.innerDockRefraction, this.press * 24.0f, this.press * 24.0f);
            if (z3) {
                drawTabArt(canvasBegin2, fWidth, f7);
            }
            this.pressedDockLayer.publish();
            backdropBuffer = this.pressedDockLayer;
        } else {
            backdropBuffer = backdropBuffer2;
        }
        if (this.press > 1.0E-4f) {
            z = true;
            this.glass.draw(canvas, backdropBuffer, this.droplet, pixels(this.press * 10.0f), pixels(this.press * 14.0f) * this.opticsStrength, 0.0f, 1.0f);
            this.innerShadowRect.set(this.droplet);
            this.innerShadowRect.inset(pixels(2.0f), pixels(2.0f));
            f2 = f7;
            f = fWidth;
            f4 = fMin6;
            canvas2 = canvas;
            f3 = 1.0f;
            drawDockEdge(canvas, this.innerShadowRect, this.innerGradient, 3.0f, Math.round(this.press * 150.0f));
            drawDockEdge(canvas, this.droplet, this.rimGradient, 0.7f, Math.round(this.press * 200.0f));
        } else {
            f = fWidth;
            f2 = f7;
            canvas2 = canvas;
            f3 = 1.0f;
            f4 = fMin6;
            z = true;
            int iSave2 = canvas.save();
            canvas2.clipPath(this.dropletPath);
            backdropBuffer.drawRaw(canvas2);
            canvas2.restoreToCount(iSave2);
        }
        this.p.setColor((Math.round((f3 - this.press) * 26.0f) << 24) | (z2 ? 0 : 16777215));
        canvas2.drawRoundRect(this.droplet, f4, f4, this.p);
        int iSave3 = canvas.save();
        canvas2.clipOutPath(this.dropletPath);
        drawTabArt(canvas2, f, f3);
        canvas2.restoreToCount(iSave3);
        if (!z3) {
            int iSave4 = canvas.save();
            canvas2.clipPath(this.dropletPath);
            drawTabArt(canvas2, f, f2);
            canvas2.restoreToCount(iSave4);
        }
        this.drawnContent = z;
    }

    private void drawDock(Canvas canvas, RectF rectF, int i, DockLens dockLens, float f, float f2) throws Throwable {
        this.dockBackdrop.drawRaw(canvas);
        if (f > 0.0f && f2 > 0.0f) {
            float fMin = Math.min(1.0f, this.dockHeightDp / 64.0f);
            dockLens.draw(canvas, this.dockBackdrop, rectF, pixels(f * fMin), pixels(f2 * fMin) * this.opticsStrength, 0.0f, 0.0f);
        }
        this.p.setColor(i);
        float fMin2 = Math.min(rectF.width(), rectF.height()) * 0.5f;
        canvas.drawRoundRect(rectF, fMin2, fMin2, this.p);
        drawDockEdge(canvas, rectF, this.rimGradient, 0.65f, 220);
        this.innerShadowRect.set(rectF);
        this.innerShadowRect.inset(pixels(1.45f), pixels(1.45f));
        drawDockEdge(canvas, this.innerShadowRect, this.innerGradient, 0.45f, 133);
    }

    private void drawDockEdge(Canvas canvas, RectF rectF, Shader shader, float f, int i) {
        float f2 = f * getResources().getDisplayMetrics().density;
        this.edge.set(rectF);
        float f3 = f2 * 0.5f;
        this.edge.inset(f3, f3);
        float fMin = Math.min(this.edge.width(), this.edge.height()) * 0.5f;
        if (fMin <= 0.0f) {
            return;
        }
        this.p.setColor(-1);
        this.p.setAlpha(i);
        this.p.setStyle(Paint.Style.STROKE);
        this.p.setStrokeWidth(f2);
        mapGradient(shader, this.edge);
        if (shader == this.rimGradient) {
            this.gradientMatrix.postRotate(Math.max(-1.0f, Math.min(1.0f, (this.lastTouchX - rectF.centerX()) / Math.max(1.0f, rectF.width()))) * 22.0f * this.press, rectF.centerX(), rectF.centerY());
            shader.setLocalMatrix(this.gradientMatrix);
        }
        this.p.setShader(shader);
        canvas.drawRoundRect(this.edge, fMin, fMin, this.p);
        this.p.setShader(null);
        this.p.setAlpha(255);
        this.p.setStyle(Paint.Style.FILL);
    }

    private void drawTabArt(Canvas canvas, float f, float f2) {
        int i;
        float fCenterY = this.dock.centerY();
        int i2 = this.lightTheme ? -15590614 : -722945;
        int i3 = 0;
        while (i3 < this.tabTitles.length) {
            float f3 = i3;
            float fTabX = tabX(f3, f);
            Math.max(0.0f, 1.0f - Math.abs(f3 - this.visualPos));
            if (f2 <= 1.0f && i3 != this.selectedTab) {
                i = i2;
            } else {
                i = -16751392;
            }
            int iSave = canvas.save();
            canvas.scale(f2, f2, fTabX, fCenterY);
            float fDp = this.labels ? fCenterY - (dp(9.0f) * (1.0f - this.collapse)) : fCenterY;
            this.iconPaint.setColor(i);
            int i4 = i2;
            int i5 = i;
            this.iconRenderer.drawIcon(canvas, i3, fTabX, fDp, dp(this.labels ? (this.collapse * 2.0f) + 22.0f : 24.0f), i, this.iconPaint);
            if (this.labels && this.collapse < 0.995f) {
                Label label = this.fittedLabels[i3];
                this.labelPaint.setColor(i5);
                this.labelPaint.setTextSize(label.size);
                this.labelPaint.setAlpha(Math.round((1.0f - this.collapse) * 255.0f));
                canvas.drawText(label.title, 0, label.title.length(), fTabX, dp(12.0f) + fCenterY + (dp(5.0f) * this.collapse) + label.baseline, this.labelPaint);
            }
            canvas.restoreToCount(iSave);
            i3++;
            i2 = i4;
        }
    }

    private static int blend(int i, int i2, float f) {
        return Color.rgb(Math.round(Color.red(i) + ((Color.red(i2) - Color.red(i)) * f)), Math.round(Color.green(i) + ((Color.green(i2) - Color.green(i)) * f)), Math.round(Color.blue(i) + ((Color.blue(i2) - Color.blue(i)) * f)));
    }

    private void fitLabels(float f) {
        float fMax = Math.max(0.0f, f - dp(5.0f));
        float fMin = Math.min(sp(11.5f), dp(16.0f));
        if (this.fittedTitles == this.tabTitles && this.fittedWidth == fMax && this.fittedFontSize == fMin) {
            return;
        }
        this.fittedTitles = this.tabTitles;
        this.fittedWidth = fMax;
        this.fittedFontSize = fMin;
        this.fittedLabels = new Label[this.tabTitles.length];
        for (int i = 0; i < this.tabTitles.length; i++) {
            this.labelPaint.setTextSize(fMin);
            float fMeasureText = this.labelPaint.measureText(this.tabTitles[i]);
            if (fMeasureText > fMax) {
                this.labelPaint.setTextSize(Math.max(dp(9.5f), (fMin * fMax) / fMeasureText));
            }
            this.fittedLabels[i] = new Label(TextUtils.ellipsize(this.tabTitles[i], this.labelPaint, fMax, TextUtils.TruncateAt.END), this.labelPaint.getTextSize(), (-(this.labelPaint.ascent() + this.labelPaint.descent())) * 0.5f);
        }
    }

    private static final class Label {
        final float baseline;
        final float size;
        final CharSequence title;

        Label(CharSequence charSequence, float f, float f2) {
            this.title = charSequence;
            this.size = f;
            this.baseline = f2;
        }
    }

    private float tabX(float f, float f2) {
        float fDp = dp(4.0f) + ((f + 0.5f) * f2);
        return isRtl() ? ((this.contentLeft + dp(8.0f)) + (f2 * this.tabTitles.length)) - fDp : this.contentLeft + fDp;
    }

    private boolean isRtl() {
        return getLayoutDirection() == 1;
    }

    private float indexAt(float f) {
        return clampPosition((((isRtl() ? this.dock.right - f : f - this.dock.left) - dp(4.0f)) / Math.max(1.0f, (this.dock.width() - dp(8.0f)) / Math.max(1, this.tabTitles.length))) - 0.5f);
    }

    private float clampPosition(float f) {
        return Math.max(0.0f, Math.min(Math.max(0, this.tabTitles.length - 1), f));
    }

    private float dragTo(float f) {
        return clampPosition(this.targetPos + (((f - this.lastTouchX) / Math.max(1.0f, (this.dock.width() - dp(8.0f)) / Math.max(1, this.tabTitles.length))) * (isRtl() ? -1.0f : 1.0f)));
    }

    private int nearest(float f) {
        return Math.round(indexAt(f));
    }

    boolean hitDock(float f, float f2) {
        if (this.tabTitles.length == 0 || !this.dock.contains(f, f2)) {
            return false;
        }
        float fMin = Math.min(this.dock.width(), this.dock.height()) * 0.5f;
        float fMax = f - Math.max(this.dock.left + fMin, Math.min(this.dock.right - fMin, f));
        float fCenterY = f2 - this.dock.centerY();
        return (fMax * fMax) + (fCenterY * fCenterY) <= fMin * fMin;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            if (!hitDock(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            this.activePointer = motionEvent.getPointerId(0);
            float x = motionEvent.getX();
            this.lastTouchX = x;
            this.downX = x;
            this.downY = motionEvent.getY();
            this.delegatedHold = false;
            this.cancelled = false;
            this.horizontalDrag = false;
            this.pressTarget = 1.0f;
            this.targetPos = nearest(this.downX);
            postDelayed(this.hold, ViewConfiguration.getLongPressTimeout());
            startAnim();
            return true;
        }
        if (this.activePointer == -1) {
            return false;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.activePointer);
        if (iFindPointerIndex < 0 || actionMasked == 3 || (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.activePointer)) {
            endGesture(false, this.selectedTab);
            return true;
        }
        float x2 = motionEvent.getX(iFindPointerIndex);
        float y = motionEvent.getY(iFindPointerIndex);
        if (actionMasked == 2 && !this.cancelled && !this.delegatedHold) {
            float fAbs = Math.abs(x2 - this.downX);
            float fAbs2 = Math.abs(y - this.downY);
            int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            if (!this.horizontalDrag) {
                float f = scaledTouchSlop;
                if (fAbs > f || fAbs2 > f) {
                    removeCallbacks(this.hold);
                    if (fAbs2 > fAbs) {
                        this.cancelled = true;
                        this.targetPos = this.selectedTab;
                        this.pressTarget = 0.0f;
                    } else {
                        this.horizontalDrag = true;
                        this.lastTouchX = this.downX;
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
            if (this.horizontalDrag) {
                float fDragTo = dragTo(x2);
                if (this.hapticsEnabled && Math.round(fDragTo) != Math.round(this.targetPos)) {
                    performHapticFeedback(4);
                }
                this.targetPos = fDragTo;
            }
            this.lastTouchX = x2;
            startAnim();
        } else if (actionMasked == 1) {
            boolean z2 = y >= this.dock.top - ((float) dp(10.0f)) && y <= this.dock.bottom + ((float) dp(10.0f));
            int iRound = this.horizontalDrag ? Math.round(dragTo(x2)) : nearest(x2);
            if (!this.cancelled && !this.delegatedHold && (this.horizontalDrag || z2)) {
                z = true;
            }
            endGesture(z, iRound);
        }
        return true;
    }

    private void endGesture(boolean z, int i) {
        removeCallbacks(this.hold);
        this.activePointer = -1;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.delegatedHold = false;
        this.horizontalDrag = false;
        this.cancelled = false;
        if (z && this.onTabSelected != null) {
            this.onTabSelected.accept(i);
        }
        this.targetPos = this.selectedTab;
        this.pressTarget = 0.0f;
        startAnim();
    }
}
