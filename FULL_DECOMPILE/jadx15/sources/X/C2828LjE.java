package X;

import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.task.topicsubscriptions.viewmodel.TopicSubscriptionsViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LjE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2828LjE extends 1NX {
    public MPC A00;
    public Function1 A01;
    public boolean A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r64) throws 0Up {
        csz.A0q(r64, 0);
        String strA00 = TopicSubscriptionsViewModel.A00(this.A00.A00);
        20X r4 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        2JS r51 = 2JS.A04;
        1S9 r1 = Fv5.A0m();
        long jA0E = 2J6.A0E();
        1Rt r46 = C6609NOg.A00(2H1.A0m(r4, r1, 1S9.A06(jA0E)), this, 44);
        ArrayList arrayListA0z2 = 001.A0z();
        2JR r40 = 2JR.A03;
        1Rt r2 = Fv6.A0Q(Fv4.A0S(r4, 2J6.A0C()), jA0E);
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setShape(1);
        AbstractC5346Mmq.A0O(gradientDrawableA09, r64, MGY.A07);
        1Rt r35 = 20Y.A02(gradientDrawableA09, r2);
        ArrayList arrayListA0z3 = 001.A0z();
        MPC mpc = this.A00;
        String str = mpc.A02;
        if (str == null) {
            str = "📰";
        }
        MGV mgv = MGV.A02;
        MGY mgy = MGY.A2d;
        1QN r14 = 1QN.A01;
        1RT r16 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r14, null, r16, mgy, mgv, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        1Rt r53 = 2QL.A0Q(r4, (1S9) null, AbstractC1604L6x.A0a(new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, r51, r40, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2), (Float) null, (Float) null);
        ArrayList arrayListA0z4 = 001.A0z();
        String str2 = mpc.A03;
        MGV mgv2 = MGV.A03;
        1QN r15 = 1QN.A07;
        arrayListA0z4.add(new C3489Ltt(null, null, null, r15, null, r16, mgy, mgv2, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        MGV mgv3 = MGV.A05;
        MGY mgy2 = MGY.A2p;
        arrayListA0z4.add(new C3489Ltt(null, null, null, r15, null, r16, mgy2, mgv3, gqK, strA00, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        AbstractC1601L6u.A1R(2H1.A0I(Fv7.A0V(r4), Fv5.A0t()), 7HS.A0y, AbstractC5346Mmq.A0N(r64, mgy2, null), arrayListA0z2);
        arrayListA0z.add(new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (this.A02) {
            arrayListA0z.add(new 2JV(AbstractC5346Mmq.A0H(r64, 2H1.A0I(Fv5.A0U(r4, 1), Fv6.A0u(72)), MGY.A1N, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        }
        return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
