package X;

import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ll8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2946Ll8 extends 1NX {
    public int A00;
    public long A01;
    public List A02;
    public Function0 A03;
    public boolean A04;

    public 1Jx render(2Gk r56) {
        csz.A0q(r56, 0);
        r56.A09(-249439260, 0);
        try {
            1js r1 = 1js.A01;
            1PS r2 = r56.A0D;
            int iA04 = AbstractC5343Mmn.A04(r1, r2, r56);
            r56.A09(-249439259, 0);
            1js r12 = 1js.A09;
            int iA05 = AbstractC5343Mmn.A04(r12, r2, r56);
            float fA00 = 18m.A00(r2.A0B);
            r56.A09(-249439258, 0);
            Integer numValueOf = Integer.valueOf(iA04);
            Float fValueOf = Float.valueOf(fA00);
            Boolean boolValueOf = Boolean.valueOf(this.A04);
            9A6 r9 = AbstractC1602L6v.A0g(r56, new C6522NKw(this, fA00, iA04, 5), new Object[]{numValueOf, fValueOf, boolValueOf});
            r56.A09(-249439257, 0);
            9A6 r13 = AbstractC1602L6v.A0g(r56, new C6522NKw(this, fA00, iA04, 6), new Object[]{numValueOf, fValueOf, boolValueOf});
            r56.A09(-249439256, 0);
            9A6 r15 = AbstractC1602L6v.A0g(r56, new C6513NKn(fA00, iA05, 8), new Object[]{Integer.valueOf(iA05), fValueOf});
            r56.A09(-249439255, 0);
            9A6 r20 = AbstractC1602L6v.A0g(r56, new C6513NKn(fA00, iA04, 9), new Object[]{numValueOf, fValueOf});
            1S9 r45 = Fv5.A0r();
            20X r6 = 1Rt.A02;
            1Rt r44 = Fv5.A0U(r6, 52);
            ArrayList arrayListA0z = 001.A0z();
            2JS r38 = 2JS.A04;
            1S9 r34 = Fv5.A0m();
            Float fA0d = 7Bs.A0d();
            1Rt r33 = 20Y.A02(r9, 2H1.A0h(2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null), Fv5.A0t(), Fv5.A0l()));
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r22 = 2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new C3587LvU(r12, r12, ME8.RECORDER, QJb.A1X(this.A02, this.A00), 0.0f));
            arrayListA0z2.add(new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            long jA00 = (long) AbstractC1602L6v.A00(this.A01);
            arrayListA0z2.add(new FDSText(r12, null, 5Hc.A0N, null, null, String.format(Fv8.A14(), "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jA00 / 60), Long.valueOf(jA00 % 60)}, 2))));
            arrayListA0z.add(new 2JV(r33, r34, (1S9) null, (1S9) null, (2JS) null, r38, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            2JR r28 = 2JR.A03;
            1Rt r35 = C6611NOi.A01(Fv7.A0a(20Y.A0Q(20Y.A02(r13, Fv4.A0Q(r6, 46)), (1S9) null, Fv6.A0u(2), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null), 2ZT.A0I(r56, 2132038514)), this, 95);
            ArrayList arrayListA0z4 = 001.A0z();
            1Rt r23 = 20Y.A02(r15, Fv7.A0V(r6));
            ArrayList arrayListA0z5 = 001.A0z();
            arrayListA0z5.add(new 2IP(20Y.A02(r20, Fv8.A0S(r6, 9)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z4.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r38, r28, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z.add(new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, r38, r28, (5tT) null, (String) null, arrayListA0z4, false));
            return new 2JV(r44, r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
