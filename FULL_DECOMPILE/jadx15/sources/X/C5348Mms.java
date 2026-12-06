package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateDecelerateInterpolator;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5348Mms implements Animator.AnimatorListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5348Mms(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        fum fumVar;
        if (4 - this.$t != 0 || (fumVar = (fum) this.A00) == null) {
            return;
        }
        fumVar.invoke(AbstractC1602L6v.A11((ValueAnimator) this.A01), 001.A0M());
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Activity activity;
        switch (this.$t) {
            case 0:
                EwM ewM = (EwM) this.A01;
                AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = EwM.A0H;
                ewM.A01 = null;
                View view = (View) this.A00;
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                view.setClipToOutline(false);
                view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                if (!((C5083Mgh) this.A01).A03) {
                    ((View) this.A00).setVisibility(8);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C6608NOf.A02((2Vu) this.A00, 150);
                ((C3565Lv8) this.A01).A04.invoke();
                break;
            case 3:
                ((View) this.A00).animate().setListener(null);
                7iY r1 = ((ViewOnTouchListenerC5455MqA) this.A01).A05;
                if (r1.A09) {
                    r1.A09 = false;
                    7iY.A01(r1);
                }
                break;
            case 4:
                break;
            case 5:
                fum fumVar = (fum) this.A00;
                if (fumVar != null) {
                    fumVar.invoke(AbstractC1602L6v.A11((ValueAnimator) this.A01), 001.A0M());
                }
                break;
            default:
                Dialog dialog = (Dialog) this.A01;
                if (dialog.isShowing() && (activity = (Activity) this.A00) != null && !activity.isDestroyed()) {
                    dialog.dismiss();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
