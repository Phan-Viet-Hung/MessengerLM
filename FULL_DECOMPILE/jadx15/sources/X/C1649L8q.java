package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.RectF;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.L8q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1649L8q extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1649L8q(Stl stl, 9Ae r3, Srx srx, Uvk uvk, int i, int i2, long j) {
        super(0);
        this.$t = i2;
        if (i2 != 0) {
            this.A05 = srx;
            this.A01 = j;
            this.A04 = stl;
            this.A02 = r3;
        } else {
            this.A02 = srx;
            this.A01 = j;
            this.A04 = stl;
            this.A05 = r3;
        }
        this.A03 = uvk;
        this.A00 = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        SwT swT;
        Srx srx;
        long j;
        Stl stl;
        Object obj;
        Animator[] animatorArr;
        ValueAnimator valueAnimatorA07;
        ArrayList<Animator> childAnimations;
        switch (this.$t) {
            case 0:
                swT = SwT.A00;
                srx = (Srx) this.A02;
                j = this.A01;
                stl = (Stl) this.A04;
                obj = this.A05;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                swT = SwT.A00;
                srx = (Srx) this.A05;
                j = this.A01;
                stl = (Stl) this.A04;
                obj = this.A02;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                C3157LoX c3157LoX = (C3157LoX) this.A05;
                if (c3157LoX.A03 == null || !AbstractC1602L6v.A1Z(this.A03)) {
                    return null;
                }
                C5110MhA c5110MhA = (C5110MhA) this.A02;
                2Gk r12 = (2Gk) this.A04;
                1PS r1 = r12.A0D;
                int i = this.A00;
                Function0 function0 = c3157LoX.A04;
                NNB nnb = new NNB(2, this.A01, r12, c3157LoX);
                csz.A0q(c5110MhA, 0);
                csz.A0j(function0);
                3l2.A01(r1, c5110MhA.A00, new NP6(UTJ.A00(r1, function0, nnb, 0.0f), c5110MhA, 81, i, 0, 1, false));
                return null;
            case 3:
                ANn aNn = (ANn) this.A05;
                TimeInterpolator timeInterpolator = ANn.A0K;
                AnimatorSet animatorSet = aNn.A04;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    AnimatorSet animatorSet2 = aNn.A04;
                    if (animatorSet2 == null || (childAnimations = animatorSet2.getChildAnimations()) == null) {
                        childAnimations = QJa.A00;
                    }
                    Iterator<Animator> it = childAnimations.iterator();
                    while (it.hasNext()) {
                        it.next().removeAllListeners();
                    }
                    AnimatorSet animatorSet3 = aNn.A04;
                    if (animatorSet3 != null) {
                        animatorSet3.removeAllListeners();
                    }
                }
                aNn.A07 = (ANe) this.A03;
                aNn.A02 = this.A00;
                RectF rectF = aNn.A0J;
                rectF.set(rectF);
                Paint paint = aNn.A0I;
                paint.reset();
                paint.setAntiAlias(true);
                AbstractC1600L6t.A1K(paint);
                paint.setColor(((1k7) this.A04).A04(1js.A0u));
                aNn.setAlpha(Math.round(178.5f));
                AnimatorSet animatorSet4 = new AnimatorSet();
                aNn.A04 = animatorSet4;
                ANb aNb = (ANb) this.A02;
                animatorSet4.setStartDelay((aNb.A00 % 10) * aNb.A01);
                long j2 = this.A01;
                AnimatorSet animatorSet5 = aNn.A04;
                if (j2 == 1) {
                    if (animatorSet5 != null) {
                        animatorArr = new Animator[2];
                        valueAnimatorA07 = ANn.A06(aNn);
                        animatorArr[0] = valueAnimatorA07;
                        animatorArr[1] = ANn.A05(aNn);
                        animatorSet5.playSequentially(animatorArr);
                    }
                } else if (animatorSet5 != null) {
                    animatorArr = new Animator[2];
                    valueAnimatorA07 = ANn.A07(aNn);
                    animatorArr[0] = valueAnimatorA07;
                    animatorArr[1] = ANn.A05(aNn);
                    animatorSet5.playSequentially(animatorArr);
                }
                aNn.A06 = aNb;
                return Unit.INSTANCE;
        }
        Stl stlA04 = swT.A04(stl, (9Ae) obj, srx, (Uvk) this.A03, this.A00, j);
        if (stlA04 != null) {
            return stlA04;
        }
        csz.A0t(stlA04, "null cannot be cast to non-null type com.facebook.rendercore.RenderResult<kotlin.Any?, com.instagram.common.bloks.BloksContext>");
        throw 0S4.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1649L8q(int i, int i2, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.$t = i2;
        this.A05 = obj3;
        this.A03 = obj4;
        this.A00 = i;
        this.A02 = obj2;
        this.A04 = obj;
        this.A01 = j;
    }
}
