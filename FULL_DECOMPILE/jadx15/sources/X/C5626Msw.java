package X;

import android.view.View;

/* JADX INFO: renamed from: X.Msw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5626Msw implements NS8 {
    public final /* synthetic */ View A00;
    public final /* synthetic */ MY5 A01;
    public final /* synthetic */ C4839McW A02;
    public final /* synthetic */ 1xf A03;
    public final /* synthetic */ 1G5 A04;

    public C5626Msw(View view, MY5 my5, C4839McW c4839McW, 1xf r4, 1G5 r5) {
        this.A03 = r4;
        this.A01 = my5;
        this.A02 = c4839McW;
        this.A04 = r5;
        this.A00 = view;
    }

    @Override // X.NS8
    public final void EZk() {
        1xf r1 = this.A03;
        if (r1.element) {
            return;
        }
        r1.element = true;
        1G5 r2 = this.A04;
        View view = this.A00;
        View.OnAttachStateChangeListener onAttachStateChangeListener = (View.OnAttachStateChangeListener) r2.element;
        if (onAttachStateChangeListener != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        r2.element = null;
        MY5 my5 = this.A01;
        if (my5.A02 == this.A02) {
            my5.A02 = null;
        }
    }
}
