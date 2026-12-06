package X;

import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.task.topicsubscriptions.viewmodel.TopicSubscriptionsViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LkV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2907LkV extends 1NX {
    public TopicSubscriptionsViewModel A00;
    public Function0 A01;
    public Function0 A02;
    public Function1 A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r63) throws 0S4 {
        String str;
        1S9 r53;
        2IP r1;
        1PS r9 = Fv3.A0N(r63);
        6wt r3 = AbstractC1602L6v.A0x(r9);
        r63.A09(-408215356, 0);
        try {
            C5247MkX c5247MkX = (C5247MkX) 4a9.A01(r63, this.A00.A07);
            r63.A07();
            r63.A09(-408215355, 0);
            Function1 function1A0r = Fv4.A0r(r63, C6609NOg.A01(this, 43));
            int iAYS = r3.AYS(MGY.A3K, MEJ.Default.A00());
            boolean z = c5247MkX.A0A;
            20X r4 = 1Rt.A02;
            1Rt r52 = 20Y.A0G(2H1.A00(r4), iAYS);
            ArrayList arrayListA0z = 001.A0z();
            Function0 function0 = this.A02;
            Function0 function1 = this.A01;
            csz.A0q(function0, 0);
            csz.A0o(function1);
            C2728Lhc c2728Lhc = new C2728Lhc();
            c2728Lhc.A01 = function0;
            c2728Lhc.A00 = function1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (z) {
                arrayListA0z.add(c2728Lhc);
                arrayListA0z.add(new C3291Lqh(2QL.A0Q(r4, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), C6214N6s.A00, false));
                return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            arrayListA0z.add(c2728Lhc);
            List list = c5247MkX.A06;
            if (list.isEmpty()) {
                2JS r32 = 2JS.A04;
                2JR r33 = 2JR.A03;
                r53 = null;
                1Rt r28 = 2QL.A0Q(r4, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                String strA0I = 2ZT.A0I(r63, 2132039788);
                str = null;
                arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, MGY.A2p, MGV.A02, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                r1 = new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, r32, r33, (5tT) null, (String) null, arrayListA0z2, false);
            } else {
                int iA0C = 18k.A0C(list);
                str = null;
                r53 = null;
                1Rt r22 = 2QL.A0Q(r4, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                long jA07 = ANS.A07();
                6C6 r17 = 8et.A0U;
                04s r5 = r9.A03.A01;
                XTE xte = r5.A06;
                boolean z2 = r5.A0O;
                boolean z3 = r5.A0g;
                Integer num = 0Rv.A00;
                8ek r7 = Fv3.A0b(r9);
                1Rt r6 = 2H1.A0d(r4, Fv5.A0m(), Fv5.A0t());
                GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                gradientDrawableA08.setCornerRadius(Fv5.A0A(r7.A00).density * 12.0f);
                AbstractC5346Mmq.A0O(gradientDrawableA08, r7, MGY.A0N);
                1Rt r24 = 20Y.A02(gradientDrawableA08, r6);
                ArrayList arrayListA0z3 = 001.A0z();
                int iA0B = 0;
                for (Object obj : list) {
                    int i = iA0B + 1;
                    if (iA0B < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    MPC mpc = (MPC) obj;
                    boolean zA1S = ANS.A1S(iA0B, iA0C);
                    csz.A0q(mpc, 0);
                    csz.A0f(function1A0r);
                    C2828LjE c2828LjE = new C2828LjE();
                    c2828LjE.A00 = mpc;
                    c2828LjE.A02 = zA1S;
                    c2828LjE.A01 = function1A0r;
                    iA0B = AbstractC1600L6t.A0B(c2828LjE, arrayListA0z3, i);
                }
                8ek.A02(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), r7, "subscriptions_card");
                r1 = new 8er(r17, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r22, (2rI) null, (5pK) null, 9Pv.A0A(r9, xte, AbstractC1600L6t.A08(r9.A0E, 1, jA07), z2, z3), r7.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
            }
            arrayListA0z.add(r1);
            return new 2IP(r52, r53, str, str, str, str, str, str, arrayListA0z, false);
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
