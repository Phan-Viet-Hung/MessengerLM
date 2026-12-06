package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: renamed from: X.L9r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1675L9r extends AnimatorListenerAdapter {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C1675L9r(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (2 - this.$t != 0) {
            super.onAnimationCancel(animator);
        } else {
            ((Animator) this.A01).removeListener(this);
            ((5xQ) this.A00).AUg((Throwable) null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.$t) {
            case 0:
                C5718MuQ c5718MuQ = (C5718MuQ) this.A01;
                C5237MkH c5237MkH = c5718MuQ.A03;
                if (c5237MkH == null) {
                    throw 001.A0P();
                }
                ((1PO) this.A00).A01().setScaleX(c5237MkH.A02(c5718MuQ.A04));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                C5718MuQ c5718MuQ2 = (C5718MuQ) this.A01;
                C5237MkH c5237MkH2 = c5718MuQ2.A03;
                if (c5237MkH2 == null) {
                    throw 001.A0P();
                }
                ((1PO) this.A00).A01().setScaleY(c5237MkH2.A02(c5718MuQ2.A04));
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((Animator) this.A01).removeListener(this);
                ((5xQ) this.A00).FZc(new VyE(93), Unit.INSTANCE);
                return;
            case 3:
                if (((C5046Mfx) this.A01).A0F) {
                    return;
                }
                4HW.A1R(this.A00);
                return;
            case 4:
                C3538Luh c3538Luh = (C3538Luh) this.A01;
                Fuk fuk = C3538Luh.A07;
                c3538Luh.A01.A04.invoke(this.A00);
                return;
            default:
                View view = (View) this.A01;
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = (ViewGroup) this.A00;
                if (csz.areEqual(parent, viewGroup)) {
                    viewGroup.removeView(view);
                    return;
                }
                return;
        }
    }
}
