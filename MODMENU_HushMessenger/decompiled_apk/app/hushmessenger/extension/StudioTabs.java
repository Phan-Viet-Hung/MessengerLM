package app.hushmessenger.extension;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
public final class StudioTabs implements View.OnAttachStateChangeListener {
    private final AccessibilityManager accessibility;
    private final Activity activity;
    private View bar;
    private RenderNode blurred;
    private final View content;
    private final FrameLayout frame;
    private final LiquidGlassTabsView glass;
    private final Object home;
    private Object lastSelected;
    private MainSurfaces mainSurfaces;
    private boolean nativeHidden;
    private View nativeSurface;
    private float nativeTransitionAlpha;
    private ViewTreeObserver observer;
    private boolean placed;
    private final SharedPreferences prefs;
    private boolean refreshQueued;
    private boolean resumed;
    private int retryStep;
    private final TabSwipe.Route route;
    private boolean sampling;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final List<WeakReference<StudioTabs>> WATCHERS = new ArrayList();
    private static volatile WeakReference<List<?>> published = new WeakReference<>(null);
    private static final int[] RESUME_RETRIES = {80, 150, 250, 400};
    private final AccessibilityManager.TouchExplorationStateChangeListener touchExploration = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda1
        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public final void onTouchExplorationStateChanged(boolean z) {
            this.f$0.m83lambda$0$apphushmessengerextensionStudioTabs(z);
        }
    };
    private final Paint iconInk = new Paint(1);
    private final RectF iconBounds = new RectF();
    private final DockUnderlay underlay = new DockUnderlay();
    private final Paint badge = new Paint(1);
    private final Paint badgeText = new Paint(1);
    private final int[] frameAt = new int[2];
    private final Matrix lensGlobal = new Matrix();
    private final Matrix sourceGlobal = new Matrix();
    private final Matrix globalToLens = new Matrix();
    private final Matrix sourceToLens = new Matrix();
    private final Runnable refresh = new Runnable() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.runRefresh();
        }
    };
    private final Runnable retry = new Runnable() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda4
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.retryAfterResume();
        }
    };
    private final ViewTreeObserver.OnGlobalLayoutListener changed = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda5
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.f$0.m85lambda$3$apphushmessengerextensionStudioTabs();
        }
    };
    private final ViewTreeObserver.OnScrollChangedListener scrolled = new ViewTreeObserver.OnScrollChangedListener() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda6
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            this.f$0.m86lambda$4$apphushmessengerextensionStudioTabs();
        }
    };
    private final SharedPreferences.OnSharedPreferenceChangeListener preferencesChanged = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda7
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            this.f$0.m87lambda$5$apphushmessengerextensionStudioTabs(sharedPreferences, str);
        }
    };
    private List<?> models = Collections.emptyList();
    private Object[] nativeTabs = new Object[0];
    private Bitmap[] glyphs = new Bitmap[0];
    private int[] badges = new int[0];
    private String[] labels = new String[0];
    private int blurDp = -1;
    private final int[] decorAt = new int[2];
    private final Rect sampleBounds = new Rect();
    private final Rect childBounds = new Rect();
    private final Runnable sample = new Runnable() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda8
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.sampleBackdrop();
        }
    };

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-StudioTabs, reason: not valid java name */
    /* synthetic */ void m83lambda$0$apphushmessengerextensionStudioTabs(boolean z) {
        refreshAfter(0L);
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-StudioTabs, reason: not valid java name */
    /* synthetic */ void m85lambda$3$apphushmessengerextensionStudioTabs() {
        refreshAfter(24L);
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-StudioTabs, reason: not valid java name */
    /* synthetic */ void m86lambda$4$apphushmessengerextensionStudioTabs() {
        sampleSoon();
        refreshAfter(24L);
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-StudioTabs, reason: not valid java name */
    /* synthetic */ void m87lambda$5$apphushmessengerextensionStudioTabs(SharedPreferences sharedPreferences, String str) {
        sampleSoon();
        refreshAfter(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sampleBackdrop() {
        this.sampling = false;
        if (!this.resumed || !this.placed || this.frame.getWindowVisibility() != 0) {
            return;
        }
        this.glass.invalidateBackdrop();
        if (this.mainSurfaces != null) {
            this.mainSurfaces.invalidate();
        }
    }

    public static void recordModels(List<?> list) {
        if (list == null || list.size() < 2 || list.size() > 8 || list.get(0) == null || !"X.20G".equals(list.get(0).getClass().getName())) {
            return;
        }
        published = new WeakReference<>(list);
        hostThemeChanged();
    }

    static void hostThemeChanged() {
        MAIN.post(new Runnable() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                StudioTabs.lambda$7();
            }
        });
    }

    static /* synthetic */ void lambda$7() {
        WATCHERS.removeIf(new Predicate() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda13
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return StudioTabs.lambda$8((WeakReference) obj);
            }
        });
        Iterator<WeakReference<StudioTabs>> it = WATCHERS.iterator();
        while (it.hasNext()) {
            StudioTabs studioTabs = it.next().get();
            if (studioTabs != null) {
                studioTabs.refreshAfter(0L);
            }
        }
    }

    static /* synthetic */ boolean lambda$8(WeakReference weakReference) {
        return weakReference.get() == null;
    }

    static void activityState(Activity activity, boolean z) {
        Iterator<WeakReference<StudioTabs>> it = WATCHERS.iterator();
        while (it.hasNext()) {
            StudioTabs studioTabs = it.next().get();
            if (studioTabs != null && studioTabs.activity == activity) {
                studioTabs.setResumed(z);
            }
        }
    }

    StudioTabs(FrameLayout frameLayout, View view, Object obj, TabSwipe.Route route) {
        this.frame = frameLayout;
        this.content = view;
        this.home = obj;
        this.route = route;
        this.activity = HostScreens.activityOf(frameLayout.getContext());
        this.accessibility = (AccessibilityManager) frameLayout.getContext().getSystemService(AccessibilityManager.class);
        this.prefs = StudioAppearance.prefs(frameLayout.getContext());
        this.glass = new LiquidGlassTabsView(frameLayout.getContext());
        this.mainSurfaces = new MainSurfaces(view, new BooleanSupplier() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda9
            @Override // java.util.function.BooleanSupplier
            public final boolean getAsBoolean() {
                return this.f$0.hostIsLight();
            }
        });
        this.glass.setRenderFailureHandler(new Runnable() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.restoreBar();
            }
        });
        this.badge.setColor(-1423539);
        this.badgeText.setColor(-1);
        this.badgeText.setTextAlign(Paint.Align.CENTER);
        this.badgeText.setTextSize(dp(9.0f));
        this.glass.bind(new LiquidGlassTabsView.BackdropHost() { // from class: app.hushmessenger.extension.StudioTabs.1
            @Override // app.hushmessenger.extension.LiquidGlassTabsView.BackdropHost
            public void drawLiveSource(View view2, Canvas canvas) {
                StudioTabs.this.drawBackground(view2, canvas);
            }

            @Override // app.hushmessenger.extension.LiquidGlassTabsView.BackdropHost
            public int selectedGlowColor() {
                return -12219414;
            }
        }, new LiquidGlassTabsView.TabIconRenderer() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda11
            @Override // app.hushmessenger.extension.LiquidGlassTabsView.TabIconRenderer
            public final void drawIcon(Canvas canvas, int i, float f, float f2, float f3, int i2, Paint paint) {
                this.f$0.drawIcon(canvas, i, f, f2, f3, i2, paint);
            }
        }, new IntConsumer() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda2
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                this.f$0.choose(i);
            }
        }, null);
        this.glass.setVisibility(8);
        frameLayout.addView(this.glass, new FrameLayout.LayoutParams(-1, dp(122.0f), 51));
        frameLayout.addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.observer = this.frame.getViewTreeObserver();
        this.observer.addOnGlobalLayoutListener(this.changed);
        this.observer.addOnScrollChangedListener(this.scrolled);
        this.prefs.registerOnSharedPreferenceChangeListener(this.preferencesChanged);
        if (this.accessibility != null) {
            this.accessibility.addTouchExplorationStateChangeListener(this.touchExploration);
        }
        WATCHERS.add(new WeakReference<>(this));
        setResumed(HostScreens.isResumed(this.activity));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        if (this.observer != null && this.observer.isAlive()) {
            this.observer.removeOnGlobalLayoutListener(this.changed);
            this.observer.removeOnScrollChangedListener(this.scrolled);
        }
        this.observer = null;
        this.prefs.unregisterOnSharedPreferenceChangeListener(this.preferencesChanged);
        if (this.accessibility != null) {
            this.accessibility.removeTouchExplorationStateChangeListener(this.touchExploration);
        }
        WATCHERS.removeIf(new Predicate() { // from class: app.hushmessenger.extension.StudioTabs$$ExternalSyntheticLambda14
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.m84lambda$13$apphushmessengerextensionStudioTabs((WeakReference) obj);
            }
        });
        setResumed(false);
        if (this.blurred != null) {
            this.blurred.discardDisplayList();
            this.blurred = null;
            this.blurDp = -1;
        }
        restoreBar();
    }

    /* JADX INFO: renamed from: lambda$13$app-hushmessenger-extension-StudioTabs, reason: not valid java name */
    /* synthetic */ boolean m84lambda$13$apphushmessengerextensionStudioTabs(WeakReference weakReference) {
        return weakReference.get() == null || weakReference.get() == this;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    void setCollapsed(boolean z) {
        boolean z2;
        if (this.placed) {
            LiquidGlassTabsView liquidGlassTabsView = this.glass;
            if (z) {
                z2 = this.prefs.getBoolean("auto_compact", true);
            }
            liquidGlassTabsView.setCollapsed(z2);
        }
    }

    boolean ownsTouch(float f, float f2) {
        return this.placed && this.glass.hitDock(f - ((float) this.glass.getLeft()), f2 - ((float) this.glass.getTop()));
    }

    void windowVisibilityChanged(int i) {
        if (i != 0 || !this.resumed) {
            return;
        }
        setResumed(true);
    }

    private void setResumed(boolean z) {
        this.resumed = z;
        this.frame.removeCallbacks(this.retry);
        this.frame.removeCallbacks(this.refresh);
        this.frame.removeCallbacks(this.sample);
        this.sampling = false;
        this.refreshQueued = false;
        if (z) {
            this.retryStep = 0;
            runRefresh();
            FrameLayout frameLayout = this.frame;
            Runnable runnable = this.retry;
            int[] iArr = RESUME_RETRIES;
            int i = this.retryStep;
            this.retryStep = i + 1;
            frameLayout.postDelayed(runnable, iArr[i]);
            return;
        }
        this.glass.cancelInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retryAfterResume() {
        if (!this.resumed || !this.frame.isAttachedToWindow()) {
            return;
        }
        refreshAfter(0L);
        if (this.retryStep < RESUME_RETRIES.length) {
            FrameLayout frameLayout = this.frame;
            Runnable runnable = this.retry;
            int[] iArr = RESUME_RETRIES;
            int i = this.retryStep;
            this.retryStep = i + 1;
            frameLayout.postDelayed(runnable, iArr[i]);
        }
    }

    private void refreshAfter(long j) {
        if (!this.resumed || !this.frame.isAttachedToWindow()) {
            return;
        }
        if (!this.refreshQueued || j <= 0) {
            this.frame.removeCallbacks(this.refresh);
            this.refreshQueued = true;
            this.frame.postDelayed(this.refresh, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runRefresh() {
        this.refreshQueued = false;
        if (!this.resumed || !this.frame.isAttachedToWindow()) {
            return;
        }
        refresh();
    }

    private void sampleSoon() {
        if (!this.resumed || !this.placed || this.sampling) {
            return;
        }
        this.sampling = true;
        this.frame.postOnAnimation(this.sample);
    }

    private void refresh() {
        if (!this.frame.isAttachedToWindow() || this.frame.getWindowVisibility() != 0 || Build.VERSION.SDK_INT < 33 || !this.prefs.getBoolean("glass", true) || ((Settings.preferences != null && Settings.preferences.getBoolean("paused", false)) || CrashGuard.isSafeMode() || this.glass.hasRenderingFailed() || secureOrIme() || (this.accessibility != null && this.accessibility.isTouchExplorationEnabled()))) {
            restoreBar();
            return;
        }
        try {
            Object objField = field(this.home, "A0G");
            View view = objField == null ? null : (View) field(objField, "A01");
            List<?> list = published.get();
            if (list == null && !this.models.isEmpty()) {
                list = this.models;
            }
            if (view != null && view.isShown() && view.getHeight() >= dp(22.0f) && view.getWidth() >= dp(180.0f) && owns(view) && list != null) {
                Object objCurrent = this.route.current(this.home);
                if (list != this.models && !readModels(list)) {
                    restoreBar();
                    return;
                }
                int iIndexOf = Arrays.asList(this.nativeTabs).indexOf(objCurrent);
                if (iIndexOf < 0) {
                    restoreBar();
                    return;
                }
                View viewNavigationSurface = this.underlay.navigationSurface(this.content, view);
                if (this.bar != view || this.nativeSurface != viewNavigationSurface) {
                    restoreBar();
                    this.bar = view;
                    this.nativeSurface = viewNavigationSurface;
                    this.nativeTransitionAlpha = this.nativeSurface.getTransitionAlpha();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.glass.getLayoutParams();
                this.frame.getLocationInWindow(this.frameAt);
                int width = this.frame.getWidth();
                int i = this.prefs.getInt("height", StudioAppearance.DEFAULT[4]);
                int i2 = this.prefs.getInt("gap", StudioAppearance.DEFAULT[5]);
                int iContentBottom = contentBottom();
                int iDp = (iContentBottom - dp(i2)) - ((layoutParams.height + dp(i)) / 2);
                if (width > 0 && layoutParams.height + iDp > 0 && iDp < this.frame.getHeight()) {
                    if (layoutParams.width != width || layoutParams.leftMargin != 0 || layoutParams.topMargin != iDp) {
                        layoutParams.width = width;
                        layoutParams.leftMargin = 0;
                        layoutParams.topMargin = iDp;
                        this.glass.setLayoutParams(layoutParams);
                        this.glass.invalidateBackdrop();
                    }
                    this.glass.setVisibleBottom(iContentBottom - iDp);
                    this.glass.setDockMetrics(i, 0, 0);
                    this.glass.setDockWidthPercent(this.prefs.getInt("width", StudioAppearance.DEFAULT[3]));
                    this.glass.setTintOpacity(this.prefs.getInt("opacity", 18));
                    this.glass.setOpticsStrength(this.prefs.getInt("refraction", 100) / 100.0f);
                    this.glass.setLightTheme(hostIsLight());
                    if (!this.prefs.getBoolean("auto_compact", true)) {
                        this.glass.setCollapsed(false);
                    }
                    this.glass.setTabs(this.labels, !Settings.enabled("hide_tab_labels"), iIndexOf, (this.placed || this.glass.hasDrawnContent()) ? false : true);
                    this.glass.setVisibility(0);
                    if (this.glass.getWidth() == width && this.glass.isLaidOut() && this.glass.hasDrawnContent() && !this.placed) {
                        this.nativeSurface.setTransitionAlpha(0.0f);
                        this.nativeHidden = true;
                        this.placed = true;
                        this.glass.invalidateBackdrop();
                    }
                    if (this.placed) {
                        if (this.nativeSurface.getTransitionAlpha() != 0.0f) {
                            this.nativeTransitionAlpha = this.nativeSurface.getTransitionAlpha();
                            this.nativeSurface.setTransitionAlpha(0.0f);
                        }
                        this.underlay.update(this.content, this.nativeSurface, overlayPage(), dp(96.0f));
                    }
                    if (iIndexOf == 0) {
                        this.mainSurfaces.refresh();
                    } else {
                        this.mainSurfaces.clear();
                    }
                    if (this.lastSelected != objCurrent) {
                        this.lastSelected = objCurrent;
                        this.glass.invalidateContent();
                        sampleSoon();
                    }
                    if (!this.placed) {
                        refreshAfter(32L);
                        return;
                    }
                    return;
                }
                restoreBar();
                return;
            }
            restoreBar();
        } catch (ReflectiveOperationException e) {
            restoreBar();
        } catch (RuntimeException e2) {
            restoreBar();
        } catch (Throwable th) {
            restoreBar();
            Settings.hookFailedPrivately("lm_glass", "Couldn't read the native tab selection", th);
        }
    }

    private boolean readModels(List<?> list) throws Throwable {
        int iIntValue;
        List<?> listTabs = this.route.tabs(this.home);
        if (listTabs == null) {
            return false;
        }
        List listVisibleTabs = Settings.visibleTabs(new ArrayList(listTabs));
        Object[] objArr = new Object[list.size()];
        Bitmap[] bitmapArr = new Bitmap[list.size()];
        int[] iArr = new int[list.size()];
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            objArr[i] = field(obj, "A02");
            if (objArr[i] == null || !listVisibleTabs.contains(objArr[i])) {
                return false;
            }
            Object objField = field(field(obj, "A00"), "A04");
            if (objField instanceof Drawable) {
                bitmapArr[i] = rasterize((Drawable) objField);
            }
            Object objField2 = field(obj, "A05");
            strArr[i] = StudioTabs$$ExternalSyntheticBackport0.m((objField2 == null ? String.valueOf(field(obj, "A04")).split(",", 2)[0] : objField2.toString()).replaceFirst("(?iu)^tab[\\s\\p{Z}:：]+", ""));
            if (strArr[i].isEmpty() || "null".equals(strArr[i])) {
                strArr[i] = StudioTabIcons.label(String.valueOf(objArr[i]));
            }
            Object objField3 = field(obj, "A01");
            if (objField3 == null) {
                iIntValue = 0;
            } else {
                iIntValue = "RED_DOT".equals(String.valueOf(field(objField3, "A02"))) ? -1 : ((Integer) field(objField3, "A00")).intValue();
            }
            iArr[i] = iIntValue;
        }
        this.models = list;
        this.nativeTabs = objArr;
        this.glyphs = bitmapArr;
        this.labels = strArr;
        this.badges = iArr;
        this.glass.invalidateContent();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void choose(int i) {
        if (!this.placed || i < 0 || i >= this.nativeTabs.length) {
            return;
        }
        try {
            this.route.select(this.home, this.nativeTabs[i]);
            this.glass.setTabs(this.labels, !Settings.enabled("hide_tab_labels"), i, false);
            refreshAfter(100L);
        } catch (Throwable th) {
            Settings.hookFailedPrivately("lm_glass", "Couldn't select a native tab", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void drawIcon(Canvas canvas, int i, float f, float f2, float f3, int i2, Paint paint) {
        Bitmap bitmap = this.glyphs[i];
        if (bitmap == null) {
            StudioTabIcons.draw(canvas, String.valueOf(this.nativeTabs[i]), f, f2, f3, i2, paint);
        } else {
            this.iconInk.setFilterBitmap(true);
            this.iconInk.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            float f4 = 0.5f * f3;
            this.iconBounds.set(f - f4, f2 - f4, f + f4, f4 + f2);
            canvas.drawBitmap(bitmap, (Rect) null, this.iconBounds, this.iconInk);
        }
        int i3 = this.badges[i];
        if (i3 == 0) {
            return;
        }
        float f5 = f + (0.36f * f3);
        float f6 = f2 - (f3 * 0.35f);
        if (i3 < 0) {
            canvas.drawCircle(f5, f6, dp(3.0f), this.badge);
            return;
        }
        String string = i3 > 99 ? "99+" : Integer.toString(i3);
        float fDp = dp(7.0f);
        float fMax = Math.max(fDp, (this.badgeText.measureText(string) / 2.0f) + dp(3.0f));
        canvas.drawRoundRect(f5 - fMax, f6 - fDp, f5 + fMax, f6 + fDp, fDp, fDp, this.badge);
        canvas.drawText(string, f5, f6 - ((this.badgeText.ascent() + this.badgeText.descent()) / 2.0f), this.badgeText);
    }

    private Bitmap rasterize(Drawable drawable) {
        int iMax = Math.max(1, dp(32.0f));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
        Rect rect = new Rect(drawable.getBounds());
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                intrinsicWidth = iMax;
                intrinsicHeight = intrinsicWidth;
            }
            float fMax = iMax / Math.max(intrinsicWidth, intrinsicHeight);
            int iRound = Math.round(intrinsicWidth * fMax);
            int iRound2 = Math.round(intrinsicHeight * fMax);
            int i = (iMax - iRound) / 2;
            int i2 = (iMax - iRound2) / 2;
            drawable.setBounds(i, i2, iRound + i, iRound2 + i2);
            drawable.draw(new Canvas(bitmapCreateBitmap));
            for (int i3 = 0; i3 < iMax; i3 += 2) {
                for (int i4 = 0; i4 < iMax; i4 += 2) {
                    if (Color.alpha(bitmapCreateBitmap.getPixel(i4, i3)) > 32) {
                        drawable.setBounds(rect);
                        return bitmapCreateBitmap;
                    }
                }
            }
        } catch (LinkageError e) {
        } catch (RuntimeException e2) {
        } catch (Throwable th) {
            drawable.setBounds(rect);
            throw th;
        }
        drawable.setBounds(rect);
        bitmapCreateBitmap.recycle();
        return null;
    }

    private int contentBottom() {
        WindowInsets rootWindowInsets = this.frame.getRootWindowInsets();
        View decorView = this.activity.getWindow().getDecorView();
        if (rootWindowInsets == null || decorView.getHeight() <= 0) {
            return this.frame.getHeight();
        }
        decorView.getLocationInWindow(this.decorAt);
        return Math.min(this.frame.getHeight(), ((this.decorAt[1] + decorView.getHeight()) - rootWindowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()).bottom) - this.frameAt[1]);
    }

    private View overlayPage() {
        if (!this.content.getClass().getName().equals("X.1v3")) {
            return null;
        }
        try {
            Object objField = field(this.content, "A04");
            if (!(objField instanceof View)) {
                return null;
            }
            View view = (View) objField;
            if (!owns(view) || view == this.bar) {
                return null;
            }
            return view;
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void drawBackground(View view, Canvas canvas) {
        RenderEffect renderEffectCreateBlurEffect;
        if (!this.resumed || !this.nativeHidden || secureOrIme() || !canvas.isHardwareAccelerated() || !view.getGlobalVisibleRect(this.sampleBounds) || hasSeparateSurface(this.content)) {
            return;
        }
        this.lensGlobal.reset();
        this.sourceGlobal.reset();
        view.transformMatrixToGlobal(this.lensGlobal);
        this.content.transformMatrixToGlobal(this.sourceGlobal);
        if (this.lensGlobal.invert(this.globalToLens)) {
            this.sourceToLens.setConcat(this.globalToLens, this.sourceGlobal);
            int width = view.getWidth();
            int height = view.getHeight();
            if (width < 2 || height < 2) {
                return;
            }
            if (this.blurred == null) {
                this.blurred = new RenderNode("MessengerLM crop");
            }
            this.blurred.setPosition(0, 0, width, height);
            int i = this.prefs.getInt("blur", StudioAppearance.DEFAULT[1]);
            int iMax = i != 0 ? Math.max(14, i) : 0;
            if (iMax != this.blurDp) {
                this.blurDp = iMax;
                RenderNode renderNode = this.blurred;
                if (iMax > 0) {
                    float f = iMax;
                    renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(dp(f), dp(f), Shader.TileMode.CLAMP);
                } else {
                    renderEffectCreateBlurEffect = null;
                }
                renderNode.setRenderEffect(renderEffectCreateBlurEffect);
            }
            RecordingCanvas recordingCanvasBeginRecording = this.blurred.beginRecording(width, height);
            try {
                recordingCanvasBeginRecording.concat(this.sourceToLens);
                this.content.draw(recordingCanvasBeginRecording);
                this.blurred.endRecording();
                canvas.drawRenderNode(this.blurred);
            } catch (Throwable th) {
                this.blurred.endRecording();
                throw th;
            }
        }
    }

    private boolean hasSeparateSurface(View view) {
        if (!view.isShown() || !view.getGlobalVisibleRect(this.childBounds) || !Rect.intersects(this.sampleBounds, this.childBounds)) {
            return false;
        }
        if ((view instanceof SurfaceView) || (view instanceof TextureView)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (hasSeparateSurface(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hostIsLight() {
        WindowInsetsController insetsController;
        if (MaterialYouTheme.hasDarkModeAnswer()) {
            return !MaterialYouTheme.isDarkMode();
        }
        Drawable background = this.content.getBackground();
        if (background instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) background;
            if (Color.alpha(colorDrawable.getColor()) == 255) {
                return Color.luminance(colorDrawable.getColor()) > 0.35f;
            }
        }
        if (this.activity == null || (insetsController = this.activity.getWindow().getInsetsController()) == null) {
            return (this.frame.getResources().getConfiguration().uiMode & 48) != 32;
        }
        return (insetsController.getSystemBarsAppearance() & 8) != 0;
    }

    private boolean secureOrIme() {
        WindowInsets rootWindowInsets = this.frame.getRootWindowInsets();
        return (Build.VERSION.SDK_INT >= 30 && rootWindowInsets != null && rootWindowInsets.isVisible(WindowInsets.Type.ime())) || this.activity == null || (this.activity.getWindow().getAttributes().flags & 8192) != 0;
    }

    private boolean owns(View view) {
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.content) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreBar() {
        if (this.mainSurfaces != null) {
            this.mainSurfaces.clear();
        }
        this.underlay.restore();
        if (this.nativeSurface != null && this.nativeHidden && this.nativeSurface.getTransitionAlpha() == 0.0f) {
            this.nativeSurface.setTransitionAlpha(this.nativeTransitionAlpha);
        }
        this.nativeSurface = null;
        this.nativeHidden = false;
        this.bar = null;
        this.placed = false;
        this.glass.cancelInput();
        if (this.glass.getVisibility() != 8) {
            this.glass.setVisibility(8);
        }
    }

    static final class MainSurfaces {
        final BooleanSupplier light;
        final IdentityHashMap<View, LiveMaterial> materials = new IdentityHashMap<>();
        boolean recording;
        final View root;
        long scannedAt;

        MainSurfaces(View view, BooleanSupplier booleanSupplier) {
            this.root = view;
            this.light = booleanSupplier;
        }

        void refresh() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - this.scannedAt >= 500 || this.scannedAt == 0) {
                this.scannedAt = jUptimeMillis;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.add(this.root);
                Set<View> setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                Rect rect = new Rect();
                int i = 0;
                while (!arrayDeque.isEmpty()) {
                    int i2 = i + 1;
                    if (i >= 240) {
                        break;
                    }
                    View view = (View) arrayDeque.removeFirst();
                    if (view.isShown() && view.getGlobalVisibleRect(rect)) {
                        if ((view instanceof SurfaceView) || (view instanceof TextureView)) {
                            clear();
                            return;
                        }
                        if (candidate(view) && setNewSetFromMap.size() < 4) {
                            setNewSetFromMap.add(view);
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                arrayDeque.add(viewGroup.getChildAt(i3));
                            }
                        }
                    }
                    i = i2;
                }
                for (View view2 : new ArrayList(this.materials.keySet())) {
                    if (!setNewSetFromMap.contains(view2)) {
                        restore(view2);
                    }
                }
                for (View view3 : setNewSetFromMap) {
                    if (!this.materials.containsKey(view3)) {
                        LiveMaterial liveMaterial = new LiveMaterial(this, view3, view3.getBackground());
                        this.materials.put(view3, liveMaterial);
                        int paddingLeft = view3.getPaddingLeft();
                        int paddingTop = view3.getPaddingTop();
                        int paddingRight = view3.getPaddingRight();
                        int paddingBottom = view3.getPaddingBottom();
                        view3.setBackground(liveMaterial);
                        view3.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                    }
                }
            }
        }

        static boolean candidate(View view) {
            AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo;
            float f = view.getResources().getDisplayMetrics().density;
            float width = view.getWidth() / f;
            float height = view.getHeight() / f;
            if (height < 28.0f || height > 64.0f || width < 36.0f || !view.isEnabled() || !(view.isClickable() || view.isFocusable())) {
                return false;
            }
            String string = view.getContentDescription() == null ? "" : view.getContentDescription().toString();
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                if (textView.getHint() != null) {
                    string = string + " " + String.valueOf(textView.getHint());
                }
                if (width >= 150.0f && textView.getText() != null) {
                    string = string + " " + String.valueOf(textView.getText());
                }
            }
            if (width >= 150.0f && (view instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < Math.min(8, viewGroup.getChildCount()); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof TextView) {
                        TextView textView2 = (TextView) childAt;
                        if (textView2.getHint() != null) {
                            string = string + " " + String.valueOf(textView2.getHint());
                        }
                        if (textView2.getText() != null) {
                            string = string + " " + String.valueOf(textView2.getText());
                        }
                    }
                }
            }
            if (SettingsActivity$$ExternalSyntheticBackport2.m(string) && (accessibilityNodeInfoCreateAccessibilityNodeInfo = view.createAccessibilityNodeInfo()) != null) {
                if (accessibilityNodeInfoCreateAccessibilityNodeInfo.getText() != null) {
                    string = string + " " + String.valueOf(accessibilityNodeInfoCreateAccessibilityNodeInfo.getText());
                }
                if (accessibilityNodeInfoCreateAccessibilityNodeInfo.getContentDescription() != null) {
                    string = string + " " + String.valueOf(accessibilityNodeInfoCreateAccessibilityNodeInfo.getContentDescription());
                }
                accessibilityNodeInfoCreateAccessibilityNodeInfo.recycle();
            }
            String lowerCase = StudioTabs$$ExternalSyntheticBackport0.m(string).toLowerCase(Locale.ROOT);
            return ((width > 150.0f ? 1 : (width == 150.0f ? 0 : -1)) >= 0 && (lowerCase.contains("search") || lowerCase.contains("tìm kiếm") || lowerCase.contains("tìm đoạn chat"))) || ((width > 72.0f ? 1 : (width == 72.0f ? 0 : -1)) <= 0 && (lowerCase.equals("new message") || lowerCase.equals("compose") || lowerCase.equals("tạo tin nhắn mới") || lowerCase.equals("tin nhắn mới") || lowerCase.equals("soạn tin nhắn")));
        }

        void invalidate() {
            for (LiveMaterial liveMaterial : this.materials.values()) {
                liveMaterial.dirty = true;
                liveMaterial.invalidateSelf();
            }
        }

        void restore(View view) {
            LiveMaterial liveMaterialRemove = this.materials.remove(view);
            if (liveMaterialRemove == null) {
                return;
            }
            if (view.getBackground() == liveMaterialRemove) {
                int paddingLeft = view.getPaddingLeft();
                int paddingTop = view.getPaddingTop();
                int paddingRight = view.getPaddingRight();
                int paddingBottom = view.getPaddingBottom();
                view.setBackground(liveMaterialRemove.original);
                view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            }
            liveMaterialRemove.scene.clear();
        }

        void clear() {
            Iterator it = new ArrayList(this.materials.keySet()).iterator();
            while (it.hasNext()) {
                restore((View) it.next());
            }
            this.scannedAt = 0L;
        }
    }

    static final class LiveMaterial extends Drawable implements Drawable.Callback {
        int lastHeight;
        int lastWidth;
        final Drawable original;
        final MainSurfaces owner;
        final RippleDrawable ripple;
        final View view;
        final LiquidGlassCore.BackdropBuffer scene = new LiquidGlassCore.BackdropBuffer();
        final DockLens lens = new DockLens();
        final Paint paint = new Paint(1);
        final RectF box = new RectF();
        final Matrix world = new Matrix();
        final Matrix inverse = new Matrix();
        final Matrix source = new Matrix();
        boolean dirty = true;

        LiveMaterial(MainSurfaces mainSurfaces, View view, Drawable drawable) {
            this.owner = mainSurfaces;
            this.view = view;
            this.original = drawable;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(1000.0f);
            this.ripple = new RippleDrawable(ColorStateList.valueOf(604005600), null, gradientDrawable);
            this.ripple.setCallback(this);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        protected boolean onStateChange(int[] iArr) {
            this.ripple.setState(iArr);
            invalidateSelf();
            return true;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            unscheduleSelf(runnable);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.owner.recording) {
                if (this.original != null) {
                    this.original.setBounds(getBounds());
                    this.original.draw(canvas);
                    return;
                }
                return;
            }
            Rect bounds = getBounds();
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            if (iWidth < 2 || iHeight < 2) {
                return;
            }
            int iSave = canvas.save();
            canvas.translate(bounds.left, bounds.top);
            float f = iHeight;
            this.box.set(0.0f, 0.0f, iWidth, f);
            try {
                try {
                    if (this.dirty || this.lastWidth != iWidth || this.lastHeight != iHeight) {
                        Canvas canvasBegin = this.scene.begin(canvas, iWidth, iHeight);
                        canvasBegin.drawColor(this.owner.light.getAsBoolean() ? -657414 : -15461356);
                        this.world.reset();
                        this.view.transformMatrixToGlobal(this.world);
                        this.source.reset();
                        this.owner.root.transformMatrixToGlobal(this.source);
                        if (!this.world.invert(this.inverse)) {
                            this.scene.publish();
                            canvas.restoreToCount(iSave);
                            return;
                        }
                        this.inverse.preConcat(this.source);
                        canvasBegin.concat(this.inverse);
                        this.owner.recording = true;
                        try {
                            drawBehind(this.owner.root, this.view, canvasBegin);
                            this.owner.recording = false;
                            this.scene.publish();
                            this.dirty = false;
                            this.lastWidth = iWidth;
                            this.lastHeight = iHeight;
                        } catch (Throwable th) {
                            this.owner.recording = false;
                            this.scene.publish();
                            throw th;
                        }
                    }
                    float f2 = this.view.getResources().getDisplayMetrics().density;
                    this.lens.draw(canvas, this.scene, this.box, Math.min(8.0f * f2, 0.4f * f), Math.min(10.0f * f2, 0.28f * f), 0.0f, 0.0f);
                    this.paint.setColor(this.owner.light.getAsBoolean() ? 1895825407 : 1881153568);
                    float f3 = f * 0.5f;
                    canvas.drawRoundRect(this.box, f3, f3, this.paint);
                    this.paint.setStyle(Paint.Style.STROKE);
                    this.paint.setStrokeWidth(Math.max(0.6f, f2 * 0.6f));
                    this.paint.setColor(this.owner.light.getAsBoolean() ? 1711276031 : 1090519039);
                    canvas.drawRoundRect(this.box, f3, f3, this.paint);
                    this.paint.setStyle(Paint.Style.FILL);
                    this.ripple.setBounds(0, 0, iWidth, iHeight);
                    this.ripple.draw(canvas);
                } catch (Throwable th2) {
                    canvas.restoreToCount(iSave);
                    throw th2;
                }
            } catch (LinkageError | RuntimeException e) {
                if (this.original != null) {
                    this.original.setBounds(0, 0, iWidth, iHeight);
                    this.original.draw(canvas);
                }
            }
            canvas.restoreToCount(iSave);
        }

        static boolean drawBehind(View view, View view2, Canvas canvas) {
            boolean zDrawBehind;
            if (view == view2) {
                return true;
            }
            Drawable background = view.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            if (!(view instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            HashSet hashSet = new HashSet();
            Object parent = view2.getParent();
            while (parent instanceof View) {
                View view3 = (View) parent;
                hashSet.add(view3);
                parent = view3.getParent();
            }
            ArrayList<View> arrayList = new ArrayList();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                arrayList.add(viewGroup.getChildAt(i));
            }
            arrayList.sort(Comparator.comparingDouble(new ToDoubleFunction() { // from class: app.hushmessenger.extension.StudioTabs$LiveMaterial$$ExternalSyntheticLambda0
                @Override // java.util.function.ToDoubleFunction
                public final double applyAsDouble(Object obj) {
                    return ((View) obj).getZ();
                }
            }));
            for (View view4 : arrayList) {
                if (view4.getVisibility() == 0 && view4.getAlpha() > 0.0f && view4.getTransitionAlpha() > 0.0f) {
                    if (view4 == view2) {
                        return true;
                    }
                    int iSave = canvas.save();
                    canvas.translate(view4.getLeft() - viewGroup.getScrollX(), view4.getTop() - viewGroup.getScrollY());
                    canvas.concat(view4.getMatrix());
                    if (hashSet.contains(view4)) {
                        zDrawBehind = drawBehind(view4, view2, canvas);
                    } else {
                        view4.draw(canvas);
                        zDrawBehind = false;
                    }
                    canvas.restoreToCount(iSave);
                    if (zDrawBehind) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            if (this.original == null) {
                return 0;
            }
            return this.original.getMinimumWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            if (this.original == null) {
                return 0;
            }
            return this.original.getMinimumHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            if (this.original == null) {
                return -1;
            }
            return this.original.getIntrinsicWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            if (this.original == null) {
                return -1;
            }
            return this.original.getIntrinsicHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return this.original != null && this.original.getPadding(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }
    }

    private int dp(float f) {
        return Math.round(f * this.frame.getResources().getDisplayMetrics().density);
    }

    private static Object field(Object obj, String str) throws ReflectiveOperationException {
        if (obj == null) {
            return null;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (NoSuchFieldException e) {
            }
        }
        throw new NoSuchFieldException(str);
    }
}
