package X;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: X.MqJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewTreeObserverOnTouchModeChangeListenerC5464MqJ implements ViewTreeObserver.OnTouchModeChangeListener, ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ MMk A02;

    public ViewTreeObserverOnTouchModeChangeListenerC5464MqJ(View view, MMk mMk, long j) {
        this.A02 = mMk;
        this.A01 = view;
        this.A00 = j;
    }

    public final void A00() {
        MMk mMk = this.A02;
        0V3 r2 = mMk.A08;
        Handler handler = (Handler) r2.getValue();
        Runnable runnable = mMk.A07;
        handler.removeCallbacks(runnable);
        View view = this.A01;
        if (!view.hasWindowFocus() || view.isInTouchMode()) {
            ((Handler) r2.getValue()).postDelayed(runnable, this.A00);
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public void onTouchModeChanged(boolean z) {
        A00();
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z) {
        A00();
    }
}
