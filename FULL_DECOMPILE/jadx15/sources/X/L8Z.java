package X;

import android.animation.Animator;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8Z implements Animator.AnimatorListener {
    public final int $t;
    public final Object A00;

    public L8Z(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.$t) {
            case 0:
                C4698Ma6.A00((C4698Ma6) this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                NS8 ns8 = ((LC1) this.A00).A05;
                if (ns8 != null) {
                    ns8.EZk();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                NS9 ns9 = ((LC1) this.A00).A06;
                if (ns9 != null) {
                    ns9.F5q();
                }
                break;
            case 8:
                AbstractC1600L6t.A1W(this.A00);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        VgX vgX;
        switch (this.$t) {
            case 0:
                C4698Ma6.A00((C4698Ma6) this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                NS8 ns8 = ((LC1) this.A00).A05;
                if (ns8 != null) {
                    ns8.EZk();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                NS9 ns9 = ((LC1) this.A00).A06;
                if (ns9 != null) {
                    ns9.F5q();
                }
                break;
            case 3:
                0Hq.A00((Animator) this.A00);
                break;
            case 4:
            case 5:
                M2V m2v = (M2V) this.A00;
                MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = m2v.A03;
                if (montageViewerReactionsComposerEmojiView != null) {
                    montageViewerReactionsComposerEmojiView.A06();
                }
                if (!m2v.A04 && (vgX = m2v.A02) != null) {
                    vgX.ENT();
                    break;
                }
                break;
            case 6:
            case 7:
                ((78v) this.A00).FcU(1.0f).pause();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.$t) {
            case 9:
                ((LBT) this.A00).A08++;
                break;
            case 10:
                ((Animator) this.A00).setStartDelay(367L);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.$t) {
            case 6:
            case 7:
                ((78v) this.A00).FcU(0.0f);
                break;
        }
    }
}
