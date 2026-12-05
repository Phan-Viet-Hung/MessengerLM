package app.hushmessenger.extension;

import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class IosBars {
    static final String KEY = "ios_bars";
    static final long LOOK_MS = 400;
    static final int RADIUS_DP = 20;
    private static final int SLACK = 8;
    private static final float TALL = 0.9f;
    static final int TINT = 191;
    private static final float WIDE = 0.9f;
    private static final Set<View> watched = Collections.newSetFromMap(new WeakHashMap());
    private static final Map<View, Install> installs = new WeakHashMap();
    private static final Map<View, Long> lastLook = new WeakHashMap();
    static LongSupplier clock = new InvisibleButtons$$ExternalSyntheticLambda1();
    static BooleanSupplier blurs = new BooleanSupplier() { // from class: app.hushmessenger.extension.IosBars$$ExternalSyntheticLambda3
        @Override // java.util.function.BooleanSupplier
        public final boolean getAsBoolean() {
            return IosBars.lambda$1();
        }
    };

    static /* synthetic */ boolean lambda$1() {
        return Build.VERSION.SDK_INT >= 31;
    }

    private IosBars() {
    }

    static void resetForTests() {
        watched.clear();
        installs.clear();
        lastLook.clear();
        clock = new InvisibleButtons$$ExternalSyntheticLambda1();
        blurs = new BooleanSupplier() { // from class: app.hushmessenger.extension.IosBars$$ExternalSyntheticLambda4
            @Override // java.util.function.BooleanSupplier
            public final boolean getAsBoolean() {
                return IosBars.lambda$3();
            }
        };
    }

    static /* synthetic */ boolean lambda$3() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static void chatShown(Object obj, final View view) throws PackageManager.NameNotFoundException {
        if (view == null) {
            return;
        }
        try {
            if (watched.add(view)) {
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: app.hushmessenger.extension.IosBars$$ExternalSyntheticLambda0
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() throws PackageManager.NameNotFoundException {
                        IosBars.look(view, false);
                    }
                };
                final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: app.hushmessenger.extension.IosBars$$ExternalSyntheticLambda1
                    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                    public final void onScrollChanged() {
                        IosBars.redraw(view);
                    }
                };
                final ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: app.hushmessenger.extension.IosBars$$ExternalSyntheticLambda2
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        return IosBars.lambda$6(view);
                    }
                };
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: app.hushmessenger.extension.IosBars.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view2) throws PackageManager.NameNotFoundException {
                        IosBars.listen(view2.getViewTreeObserver(), onGlobalLayoutListener, onScrollChangedListener, onPreDrawListener);
                        IosBars.look(view2, true);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view2) {
                        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
                        viewTreeObserver.removeOnScrollChangedListener(onScrollChangedListener);
                        viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
                        IosBars.restore(view2);
                    }
                });
                if (view.isAttachedToWindow()) {
                    listen(view.getViewTreeObserver(), onGlobalLayoutListener, onScrollChangedListener, onPreDrawListener);
                }
            }
            if (view.isAttachedToWindow()) {
                look(view, true);
            }
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't look over the chat's bars", th);
        }
    }

    static /* synthetic */ boolean lambda$6(View view) throws PackageManager.NameNotFoundException {
        upkeep(view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void listen(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
        viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void look(View view, boolean z) throws PackageManager.NameNotFoundException {
        if (view == null) {
            return;
        }
        try {
            if (blurs.getAsBoolean() && Settings.wouldUse(KEY)) {
                long asLong = clock.getAsLong();
                Long l = lastLook.get(view);
                if (z || l == null || asLong - l.longValue() >= LOOK_MS || !installs.containsKey(view)) {
                    lastLook.put(view, Long.valueOf(asLong));
                    Install install = installs.get(view);
                    Bars barsBarsIn = (install == null || !install.alive()) ? barsIn(view) : install.bars;
                    if (barsBarsIn == null) {
                        restore(view);
                        return;
                    } else {
                        if (install(view, barsBarsIn)) {
                            Settings.enabled(KEY);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            restore(view);
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't look over the chat's bars", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void redraw(View view) {
        Install install = installs.get(view);
        if (install == null) {
            return;
        }
        if (install.top != null) {
            install.top.invalidate();
        }
        if (install.bottom != null) {
            install.bottom.invalidate();
        }
    }

    static void upkeep(View view) throws PackageManager.NameNotFoundException {
        Install install = installs.get(view);
        if (install == null || install.broken) {
            return;
        }
        try {
            frost(install.top, install.list);
            frost(install.bottom, install.list);
            ride(install);
        } catch (Throwable th) {
            install.broken = true;
            Settings.hookFailedPrivately(KEY, "Can't keep the chat's bars see-through", th);
        }
    }

    static final class Bars {
        final View bottom;
        final View bottomSide;
        final View grown;
        final View list;
        final View top;
        final View topSide;

        Bars(View view, View view2, View view3, View view4, View view5, View view6) {
            this.list = view;
            this.grown = view2;
            this.top = view3;
            this.bottom = view4;
            this.topSide = view5;
            this.bottomSide = view6;
        }

        boolean growsUp() {
            return (this.top == null || this.grown == null || !IosBars.inside(this.grown, this.topSide)) ? false : true;
        }

        boolean growsDown() {
            return (this.bottom == null || this.grown == null || !IosBars.inside(this.grown, this.bottomSide)) ? false : true;
        }
    }

    static Bars barsIn(View view) {
        View view2;
        View view3;
        View viewListIn = ChatJump.listIn(view);
        View view4 = null;
        if (viewListIn == null) {
            return null;
        }
        View view5 = null;
        View view6 = null;
        View view7 = null;
        View view8 = null;
        View view9 = null;
        View view10 = viewListIn;
        while (true) {
            if (view10 != null && view10 != view) {
                if (view5 != null && view6 != null) {
                    break;
                }
                ViewParent parent = view10.getParent();
                if (!(parent instanceof ViewGroup)) {
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                View view11 = (view7 == null && placesByMargins(viewGroup, view10)) ? view10 : view7;
                Rect rectBounds = bounds(view10);
                int i = 0;
                View view12 = view4;
                View view13 = view12;
                while (i < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt == view10) {
                        view2 = view4;
                        view3 = viewListIn;
                    } else if (childAt.isShown()) {
                        Rect rectBounds2 = bounds(childAt);
                        if (rectBounds2.height() > 0) {
                            view2 = view4;
                            view3 = viewListIn;
                            if (rectBounds2.height() <= rectBounds.height() && rectBounds2.width() >= rectBounds.width() * 0.9f) {
                                if (rectBounds2.bottom <= rectBounds.top + SLACK && (view12 == null || rectBounds2.bottom > bounds(view12).bottom)) {
                                    view12 = childAt;
                                }
                                if (rectBounds2.top >= rectBounds.bottom - 8 && (view13 == null || rectBounds2.top < bounds(view13).top)) {
                                    view13 = childAt;
                                }
                            }
                        } else {
                            view2 = view4;
                            view3 = viewListIn;
                        }
                    } else {
                        view2 = view4;
                        view3 = viewListIn;
                    }
                    i++;
                    view4 = view2;
                    viewListIn = view3;
                }
                if (view5 == null && view12 != null) {
                    view8 = view10;
                    view5 = view12;
                }
                if (view6 == null && view13 != null) {
                    view9 = view10;
                    view6 = view13;
                }
                view10 = viewGroup;
                view7 = view11;
            } else {
                break;
            }
        }
        if (view5 == null && view6 == null) {
            return view4;
        }
        return new Bars(viewListIn, view7, view5, view6, view8, view9);
    }

    private static boolean placesByMargins(ViewGroup viewGroup, View view) {
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return false;
        }
        if ((viewGroup instanceof FrameLayout) || (viewGroup instanceof LinearLayout) || (viewGroup instanceof RelativeLayout)) {
            return true;
        }
        for (Class<?> superclass = viewGroup.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            String name = superclass.getName();
            if (name.equals("androidx.coordinatorlayout.widget.CoordinatorLayout") || name.equals("androidx.constraintlayout.widget.ConstraintLayout")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean inside(View view, View view2) {
        while (view != null) {
            if (view == view2) {
                return true;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    private static Rect bounds(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Rect(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    private static final class Install {
        final Bars bars;
        final View bottom;
        final int bottomHeight;
        final int bottomMargin;
        final ViewOutlineProvider bottomOutline;
        final Float bottomZ;
        boolean broken;
        final boolean clipped;
        final int grewBottom;
        final int grewTop;
        final View grown;
        final View list;
        final int padBottom;
        final int padTop;
        final Map<View, float[]> riders = new IdentityHashMap();
        final View top;
        final int topHeight;
        final int topMargin;
        final ViewOutlineProvider topOutline;
        final Float topZ;

        Install(Bars bars) {
            this.bars = bars;
            this.grown = bars.grown;
            this.list = bars.list;
            this.top = bars.top;
            this.bottom = bars.bottom;
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            this.topZ = this.top != null ? Float.valueOf(this.top.getZ()) : null;
            this.bottomZ = this.bottom != null ? Float.valueOf(this.bottom.getZ()) : null;
            this.topOutline = this.top != null ? this.top.getOutlineProvider() : null;
            this.bottomOutline = this.bottom != null ? this.bottom.getOutlineProvider() : null;
            if (this.grown != null && (this.grown.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) this.grown.getLayoutParams();
            }
            int i = 0;
            boolean z = (marginLayoutParams == null || this.list.getParent() == null) ? false : true;
            this.topMargin = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
            this.bottomMargin = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
            this.padTop = this.list.getPaddingTop();
            this.padBottom = this.list.getPaddingBottom();
            this.clipped = (this.list instanceof ViewGroup) && ((ViewGroup) this.list).getClipToPadding();
            this.topHeight = this.top != null ? this.top.getHeight() : 0;
            this.bottomHeight = this.bottom != null ? this.bottom.getHeight() : 0;
            this.grewTop = (z && bars.growsUp()) ? this.topHeight : 0;
            if (z && bars.growsDown()) {
                i = this.bottomHeight;
            }
            this.grewBottom = i;
        }

        boolean holds(Bars bars) {
            if (this.grown != bars.grown || this.list != bars.list || this.top != bars.top || this.bottom != bars.bottom) {
                return false;
            }
            if (this.top == null || this.top.getHeight() == this.topHeight) {
                return this.bottom == null || this.bottom.getHeight() == this.bottomHeight;
            }
            return false;
        }

        boolean alive() {
            if (this.list.getParent() == null) {
                return false;
            }
            if (this.grown != null && this.grown.getParent() == null) {
                return false;
            }
            if (this.top != null && (this.top.getParent() == null || !this.top.isShown())) {
                return false;
            }
            if (this.bottom != null) {
                return this.bottom.getParent() != null && this.bottom.isShown();
            }
            return true;
        }
    }

    private static boolean install(View view, Bars bars) throws PackageManager.NameNotFoundException {
        Install install = installs.get(view);
        if (install != null && install.holds(bars)) {
            return false;
        }
        if (install != null) {
            restore(view);
        }
        Install install2 = new Install(bars);
        installs.put(view, install2);
        frost(bars.top, bars.list);
        frost(bars.bottom, bars.list);
        raise(bars.top);
        raise(bars.bottom);
        if (install2.grewTop > 0 || install2.grewBottom > 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bars.grown.getLayoutParams();
            marginLayoutParams.topMargin -= install2.grewTop;
            marginLayoutParams.bottomMargin -= install2.grewBottom;
            bars.list.setPadding(bars.list.getPaddingLeft(), install2.padTop + install2.grewTop, bars.list.getPaddingRight(), install2.padBottom + install2.grewBottom);
            if (bars.list instanceof ViewGroup) {
                ((ViewGroup) bars.list).setClipToPadding(false);
            }
            bars.grown.setLayoutParams(marginLayoutParams);
        }
        upkeep(view);
        return true;
    }

    private static void frost(View view, View view2) {
        if (Build.VERSION.SDK_INT < 31 || view == null || (view.getBackground() instanceof Frost)) {
            return;
        }
        Drawable background = view.getBackground();
        view.setBackground(new Frost(new Backdrop(view2, view, view.getResources().getDisplayMetrics().density * 20.0f), background, faded(background, view)));
    }

    private static Drawable faded(Drawable drawable, View view) {
        if (drawable == null) {
            return null;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        Drawable drawableNewDrawable = constantState != null ? constantState.newDrawable(view.getResources()) : null;
        if (drawableNewDrawable == null) {
            return new Faded(drawable);
        }
        Drawable drawableMutate = drawableNewDrawable.mutate();
        drawableMutate.setAlpha(TINT);
        return drawableMutate;
    }

    static final class Frost extends LayerDrawable {
        final Drawable own;

        Frost(Drawable drawable, Drawable drawable2, Drawable drawable3) {
            super(drawable3 == null ? new Drawable[]{drawable} : new Drawable[]{drawable, drawable3});
            this.own = drawable2;
        }
    }

    static final class Faded extends Drawable {
        final Drawable own;

        Faded(Drawable drawable) {
            this.own = drawable;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            int iSaveLayerAlpha = canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, IosBars.TINT);
            this.own.setBounds(bounds);
            this.own.draw(canvas);
            canvas.restoreToCount(iSaveLayerAlpha);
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

    private static void ride(Install install) {
        if (install.grown == null || install.grown == install.list) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        View view = install.list;
        while (view != install.grown) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                break;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != view && childAt != install.top && childAt != install.bottom) {
                    float fShiftFor = shiftFor(install, viewGroup, childAt);
                    if (fShiftFor != 0.0f) {
                        setNewSetFromMap.add(childAt);
                        float[] fArr = install.riders.get(childAt);
                        if (fArr == null || fArr[0] != fShiftFor || fArr[1] != childAt.getTranslationY()) {
                            childAt.setTranslationY(((fArr == null || fArr[1] != childAt.getTranslationY()) ? childAt.getTranslationY() : childAt.getTranslationY() - fArr[0]) + fShiftFor);
                            install.riders.put(childAt, new float[]{fShiftFor, childAt.getTranslationY()});
                        }
                    }
                }
            }
            view = viewGroup;
        }
        Iterator<Map.Entry<View, float[]>> it = install.riders.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<View, float[]> next = it.next();
            if (!setNewSetFromMap.contains(next.getKey())) {
                unride(next.getKey(), next.getValue());
                it.remove();
            }
        }
    }

    private static float shiftFor(Install install, ViewGroup viewGroup, View view) {
        if (viewGroup.getHeight() <= 0 || view.getHeight() >= viewGroup.getHeight() * 0.9f) {
            return 0.0f;
        }
        return ((((float) (view.getTop() + view.getBottom())) / 2.0f) > (((float) viewGroup.getHeight()) / 2.0f) ? 1 : ((((float) (view.getTop() + view.getBottom())) / 2.0f) == (((float) viewGroup.getHeight()) / 2.0f) ? 0 : -1)) > 0 ? -install.grewBottom : install.grewTop;
    }

    private static void unride(View view, float[] fArr) {
        if (view.getTranslationY() == fArr[1]) {
            view.setTranslationY(fArr[1] - fArr[0]);
        }
    }

    private static void raise(View view) {
        if (view == null) {
            return;
        }
        view.setOutlineProvider(null);
        view.setZ(view.getZ() + 1.0f);
    }

    static void restore(View view) {
        Install installRemove = installs.remove(view);
        if (installRemove == null) {
            return;
        }
        give(installRemove.top, installRemove.topZ, installRemove.topOutline);
        give(installRemove.bottom, installRemove.bottomZ, installRemove.bottomOutline);
        for (Map.Entry<View, float[]> entry : installRemove.riders.entrySet()) {
            unride(entry.getKey(), entry.getValue());
        }
        if (installRemove.grewTop == 0 && installRemove.grewBottom == 0) {
            return;
        }
        installRemove.list.setPadding(installRemove.list.getPaddingLeft(), installRemove.padTop, installRemove.list.getPaddingRight(), installRemove.padBottom);
        if (installRemove.list instanceof ViewGroup) {
            ((ViewGroup) installRemove.list).setClipToPadding(installRemove.clipped);
        }
        ViewGroup.LayoutParams layoutParams = installRemove.grown.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = installRemove.topMargin;
            marginLayoutParams.bottomMargin = installRemove.bottomMargin;
            installRemove.grown.setLayoutParams(layoutParams);
        }
    }

    private static void give(View view, Float f, ViewOutlineProvider viewOutlineProvider) {
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof Frost) {
            view.setBackground(((Frost) background).own);
        }
        view.setOutlineProvider(viewOutlineProvider);
        if (f != null) {
            view.setZ(f.floatValue());
        }
    }

    static final class Backdrop extends Drawable {
        private final WeakReference<View> holder;
        private final RenderNode node = new RenderNode("hush-ios-bar");
        private final float radius;
        private final WeakReference<View> source;

        Backdrop(View view, View view2, float f) {
            this.source = new WeakReference<>(view);
            this.holder = new WeakReference<>(view2);
            this.radius = f;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) throws PackageManager.NameNotFoundException {
            View view = this.source.get();
            View view2 = this.holder.get();
            Rect bounds = getBounds();
            if (view == null || view2 == null || bounds.isEmpty() || !(canvas instanceof RecordingCanvas) || view.getWidth() <= 0 || view.getHeight() <= 0) {
                return;
            }
            try {
                this.node.setPosition(0, 0, bounds.width(), bounds.height());
                RecordingCanvas recordingCanvasBeginRecording = this.node.beginRecording();
                try {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    view2.getLocationOnScreen(iArr);
                    view.getLocationOnScreen(iArr2);
                    recordingCanvasBeginRecording.translate((iArr2[0] - iArr[0]) - bounds.left, (iArr2[1] - iArr[1]) - bounds.top);
                    view.draw(recordingCanvasBeginRecording);
                    this.node.endRecording();
                    this.node.setRenderEffect(RenderEffect.createBlurEffect(this.radius, this.radius, Shader.TileMode.CLAMP));
                    canvas.save();
                    canvas.translate(bounds.left, bounds.top);
                    ((RecordingCanvas) canvas).drawRenderNode(this.node);
                    canvas.restore();
                } catch (Throwable th) {
                    this.node.endRecording();
                    throw th;
                }
            } catch (Throwable th2) {
                Settings.hookFailedPrivately(IosBars.KEY, "Can't blur behind the chat's bar", th2);
            }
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
}
