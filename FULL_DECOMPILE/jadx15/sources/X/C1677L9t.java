package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.L9t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1677L9t extends AnimatorListenerAdapter {
    public final int $t;
    public final Object A00;

    public C1677L9t(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static void A00(Animator animator, Object obj, int i) {
        animator.addListener(new C1677L9t(obj, i));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        2Vu r1;
        Function1 function1A01;
        Function1 function1;
        MC0 mc0;
        Function0 function0;
        switch (this.$t) {
            case 0:
                9A6 r2 = ((C5718MuQ) this.A00).A02.A01();
                if (r2 != null) {
                    r2.setAlpha(0);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 6:
            default:
                super.onAnimationEnd(animator);
                break;
            case 3:
                csz.A0n(animator);
                LAS las = (LAS) this.A00;
                Interpolator interpolator = LAS.A0S;
                if (!las.A0J) {
                    ValueAnimator valueAnimator = (ValueAnimator) animator;
                    animator.removeListener(this);
                    las.A0H = true;
                    valueAnimator.setFloatValues(0.75f, 0.99f);
                    valueAnimator.setInterpolator(new DecelerateInterpolator(4.0f));
                    valueAnimator.setDuration(las.A0B);
                    0Hq.A00(valueAnimator);
                }
                break;
            case 4:
                function1 = ((C2754Li2) this.A00).A00.A04;
                mc0 = MC0.READY;
                function1.invoke(mc0);
                break;
            case 5:
                r1 = (2Vu) this.A00;
                function1A01 = C6608NOf.A01(66);
                r1.A04(function1A01);
                break;
            case 7:
                S39 s39 = ((Qqj) this.A00).A02;
                if (s39 != null) {
                    s39.A03 = false;
                }
                break;
            case 8:
                Fv3.A1X(this.A00);
                break;
            case 9:
                C3607Lvo c3607Lvo = (C3607Lvo) this.A00;
                function1 = c3607Lvo.A0P;
                mc0 = c3607Lvo.A0D;
                function1.invoke(mc0);
                break;
            case 10:
                function0 = ((LCD) this.A00).A01;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 11:
                r1 = (2Vu) this.A00;
                function1A01 = L82.A01(26);
                r1.A04(function1A01);
                break;
            case 12:
                ((ImageView) this.A00).setImageResource(2132542256);
                break;
            case 13:
                function0 = ((C3551Luu) this.A00).A06;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) throws 0Up {
        View view;
        MDE mdeA01;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0q(animator, 0);
                ObjectAnimator objectAnimator = (ObjectAnimator) animator;
                Object target = objectAnimator.getTarget();
                if ((target instanceof View) && (view = (View) target) != null) {
                    C5237MkH c5237MkH = (C5237MkH) this.A00;
                    if (c5237MkH.A0A && AbstractC4865Mcw.A00(c5237MkH.A09)) {
                        SlB slB = (SlB) 19I.A0F(new C5036Mfn(view.getContext()).A01);
                        mdeA01 = (slB == null || view.getWidth() <= 0 || view.getHeight() <= 0) ? MDE.MEDIUM : C5237MkH.A01(Math.max(AbstractC1600L6t.A02(view) / slB.A06(), AbstractC1600L6t.A03(view) / slB.A05()));
                    } else {
                        mdeA01 = c5237MkH.A07;
                    }
                    objectAnimator.setFloatValues(mdeA01.value);
                    break;
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(animator, 0);
                ((ValueAnimator) animator).setIntValues(((Drawable) this.A00).getAlpha(), 0);
                break;
            case 3:
            case 4:
            case 5:
            case 7:
            default:
                super.onAnimationStart(animator);
                break;
            case 6:
                AbstractC4475MRa.A00((R3u) this.A00);
                break;
            case 8:
                Fv3.A1W(this.A00);
                break;
        }
    }
}
