package X;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: X.Mq4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnLayoutChangeListenerC5449Mq4 implements View.OnLayoutChangeListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ MMk A02;

    public ViewOnLayoutChangeListenerC5449Mq4(View view, MMk mMk, long j) {
        this.A01 = view;
        this.A02 = mMk;
        this.A00 = j;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        View view2 = this.A01;
        View viewFindViewWithTag = view2.findViewWithTag("fds_instant_feedback_right_addon_action");
        if (viewFindViewWithTag == null || !viewFindViewWithTag.requestFocus()) {
            return;
        }
        MMk mMk = this.A02;
        ViewTreeObserverOnTouchModeChangeListenerC5464MqJ viewTreeObserverOnTouchModeChangeListenerC5464MqJ = new ViewTreeObserverOnTouchModeChangeListenerC5464MqJ(view2, mMk, this.A00);
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        viewTreeObserver.addOnWindowFocusChangeListener(viewTreeObserverOnTouchModeChangeListenerC5464MqJ);
        viewTreeObserver.addOnTouchModeChangeListener(viewTreeObserverOnTouchModeChangeListenerC5464MqJ);
        mMk.A09 = C6569NMr.A03(viewTreeObserver, viewTreeObserverOnTouchModeChangeListenerC5464MqJ, 22);
        viewTreeObserverOnTouchModeChangeListenerC5464MqJ.A00();
    }
}
