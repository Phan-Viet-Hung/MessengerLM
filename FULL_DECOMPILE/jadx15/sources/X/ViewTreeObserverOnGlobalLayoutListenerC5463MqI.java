package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MqI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC5463MqI implements ViewTreeObserver.OnGlobalLayoutListener, View.OnLayoutChangeListener, View.OnAttachStateChangeListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnWindowFocusChangeListener {
    public float A00;
    public Rect A01;
    public View A02;
    public ViewTreeObserver A03;
    public Function1 A04;
    public boolean A05;

    public static final void A00(ViewTreeObserverOnGlobalLayoutListenerC5463MqI viewTreeObserverOnGlobalLayoutListenerC5463MqI) {
        ViewTreeObserver viewTreeObserver = viewTreeObserverOnGlobalLayoutListenerC5463MqI.A03;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC5463MqI);
            viewTreeObserver.removeOnScrollChangedListener(viewTreeObserverOnGlobalLayoutListenerC5463MqI);
            viewTreeObserver.removeOnWindowFocusChangeListener(viewTreeObserverOnGlobalLayoutListenerC5463MqI);
        }
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A03 = null;
    }

    public final void A01() {
        View view = this.A02;
        view.addOnAttachStateChangeListener(this);
        view.addOnLayoutChangeListener(this);
        if (view.isAttachedToWindow()) {
            A00(this);
            ViewTreeObserver viewTreeObserver = this.A02.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(this);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnWindowFocusChangeListener(this);
            this.A03 = viewTreeObserver;
        }
        18l.A1V(A02(), this.A04);
    }

    public final boolean A02() {
        View view = this.A02;
        if (view.isAttachedToWindow() && view.getWindowVisibility() == 0 && ((!this.A05 || view.hasWindowFocus()) && view.isShown())) {
            Rect rect = this.A01;
            if (view.getGlobalVisibleRect(rect)) {
                float f = this.A00;
                if (f > 0.0f) {
                    long width = ((long) view.getWidth()) * ((long) view.getHeight());
                    long jWidth = ((long) rect.width()) * ((long) rect.height());
                    if (width <= 0 || jWidth < f * width) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        18l.A1V(A02(), this.A04);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        18l.A1V(A02(), this.A04);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        18l.A1V(A02(), this.A04);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        A00(this);
        ViewTreeObserver viewTreeObserver = this.A02.getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(this);
        viewTreeObserver.addOnScrollChangedListener(this);
        viewTreeObserver.addOnWindowFocusChangeListener(this);
        this.A03 = viewTreeObserver;
        18l.A1V(A02(), this.A04);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        A00(this);
        18l.A1V(false, this.A04);
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z) {
        18l.A1V(A02(), this.A04);
    }
}
