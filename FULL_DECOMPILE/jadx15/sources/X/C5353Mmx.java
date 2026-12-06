package X;

import android.animation.ValueAnimator;
import app.hushmessenger.extension.TonePalette;
import java.util.AbstractMap;
import java.util.Iterator;

/* JADX INFO: renamed from: X.Mmx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5353Mmx implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C5353Mmx(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i;
        this.A01 = obj2;
        this.A03 = obj;
        this.A02 = obj3;
        this.A00 = obj4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fA00;
        1PX r1;
        float fA01;
        switch (this.$t) {
            case 0:
                csz.A0n(valueAnimator);
                fA00 = AbstractC1603L6w.A00(valueAnimator);
                GYj gYj = (GYj) this.A03;
                5lx r0 = GYj.A08;
                1L5 r2 = 3Bc.A0J(gYj.A03);
                AbstractMap abstractMap = (AbstractMap) this.A01;
                float[] fArr = (float[]) this.A02;
                Iterator it = r2.iterator();
                while (it.hasNext()) {
                    int iA06 = 18k.A06(it);
                    1PX r3 = (1PX) abstractMap.get(Integer.valueOf(iA06));
                    if (r3 != null) {
                        Fv4.A1G(r3, fArr[iA06] * fA00);
                    }
                }
                r1 = (1PX) this.A00;
                fA01 = 1.0f - fA00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(valueAnimator);
                fA00 = AbstractC1603L6w.A00(valueAnimator);
                1PX r4 = (1PX) this.A01;
                2Gk r5 = (2Gk) this.A03;
                Fv4.A1G(r4, (-r5.Fzs(2J6.A0L())) * fA00);
                Fv4.A1G((1PX) this.A02, (-Fv4.A01(r5, 80)) * fA00);
                r1 = (1PX) this.A00;
                fA01 = 1.0f - fA00;
                break;
            default:
                csz.A0n(valueAnimator);
                double currentPlayTime = valueAnimator.getCurrentPlayTime() / 1000.0d;
                RF7 rf7 = (RF7) this.A00;
                1PX r6 = rf7.A03;
                float f = ((YA5) this.A01).element;
                Qqs qqs = (Qqs) this.A03;
                float f2 = qqs.A03;
                RBw rBw = Qqs.A0s;
                Fv4.A1G(r6, RJz.A00(rBw, currentPlayTime, f, f2, 0.0f));
                r1 = rf7.A04;
                fA01 = RJz.A00(rBw, currentPlayTime, ((YA5) this.A02).element, qqs.A04, 0.0f);
                break;
        }
        Fv4.A1G(r1, fA01);
    }
}
