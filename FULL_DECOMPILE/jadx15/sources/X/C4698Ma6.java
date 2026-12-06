package X;

import android.animation.Animator;
import android.content.Context;
import android.view.ViewPropertyAnimator;
import com.facebook.litho.LithoView;

/* JADX INFO: renamed from: X.Ma6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4698Ma6 {
    public Animator.AnimatorListener A00;
    public Context A01;
    public MY6 A02;
    public 5Hc A03;
    public LithoView A04;
    public String A05;
    public ViewPropertyAnimator A06;

    public static final void A00(C4698Ma6 c4698Ma6) {
        MY6 my6 = c4698Ma6.A02;
        if (my6 != null) {
            1xf r1 = my6.A02;
            if (!r1.element) {
                r1.element = true;
                try {
                    my6.A00.removeView(my6.A01);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        c4698Ma6.A02 = null;
        c4698Ma6.A04 = null;
        c4698Ma6.A06 = null;
    }

    public final void A01() {
        if (this.A06 == null) {
            LithoView lithoView = this.A04;
            if (lithoView == null) {
                A00(this);
                return;
            }
            ViewPropertyAnimator listener = lithoView.animate().alpha(0.0f).setDuration(4MF.A01(lithoView.A0B).A07(5aM.A03)).setInterpolator(7YF.A07.value).setListener(this.A00);
            csz.A0a(listener);
            listener.start();
            this.A06 = listener;
        }
    }
}
