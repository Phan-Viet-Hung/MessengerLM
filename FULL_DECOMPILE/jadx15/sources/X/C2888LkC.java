package X;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LkC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2888LkC extends 1NX {
    public float A00;
    public long A01;
    public 1Rt A02;
    public CharSequence A03;

    public 1Jx render(2Gk r66) {
        csz.A0q(r66, 0);
        r66.A09(1440080862, 0);
        try {
            float f = this.A00;
            AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
            r66.A09(308458505, 0);
            try {
                2Vu r7 = 2Vk.A01(r66, new Fdx(99), 1OA.A00);
                r66.A07();
                r66.A09(308458506, 0);
                ValueAnimator valueAnimator = (ValueAnimator) 2Gp.A00(r66, new NMH(accelerateDecelerateInterpolator, r7), new Object[0]);
                r66.A07();
                r66.A09(308458507, 0);
                2mc.A01(r66, new T45(valueAnimator, f, 4), new Object[]{Float.valueOf(f)});
                r66.A07();
                r66.A07();
                1Rt r15 = this.A02;
                2JR r44 = 2JR.A03;
                2JS r59 = 2JS.A04;
                ArrayList arrayListA0z = 001.A0z();
                20X r3 = 1Rt.A02;
                1Rt r49 = 2QL.A05(2H1.A0E(r3, this.A01));
                ArrayList arrayListA0z2 = 001.A0z();
                float fA02 = 18k.A02(r7.getValue());
                1Rt r11 = Fv5.A0Q(r3, 100.0f);
                int iA06 = AbstractC5346Mmq.A06(r66, MGY.A2j, null);
                int iA07 = AbstractC5346Mmq.A06(r66, MGY.A2U, null);
                long jA07 = 2J6.A07();
                C2967LlT c2967LlT = new C2967LlT();
                c2967LlT.A00 = fA02;
                c2967LlT.A03 = jA07;
                c2967LlT.A02 = iA06;
                c2967LlT.A01 = iA07;
                c2967LlT.A04 = r11;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                1Rt r39 = Fv5.A0Q(AbstractC1601L6u.A0X(r3, c2967LlT, arrayListA0z2), 100.0f);
                ArrayList arrayListA0z3 = 001.A0z();
                String strA0C = 0SF.A0C(Dhg.A02(f, 100.0f), "%");
                MGV mgv = MGV.A03;
                MGY mgy = MGY.A2d;
                1QN r20 = 1QN.A01;
                1RT r22 = 1RT.A03;
                GqK gqK = GqK.A00;
                arrayListA0z3.add(new C3489Ltt(null, null, null, r20, null, r22, mgy, mgv, gqK, strA0C, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                arrayListA0z2.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r44, (5tT) null, (String) null, arrayListA0z3, false));
                arrayListA0z.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                CharSequence charSequence = this.A03;
                if (charSequence != null) {
                    arrayListA0z.add(new C3489Ltt(null, null, ANS.A0P(r3, 2J6.A0G()), 1QN.A07, null, r22, mgy, mgv, gqK, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                }
                return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r59, r44, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r66.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r66.A07();
            throw th2;
        }
    }
}
