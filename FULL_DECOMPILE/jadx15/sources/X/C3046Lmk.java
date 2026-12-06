package X;

import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lmk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3046Lmk extends 1NX {
    public int A00;
    public long A01;
    public C2504LdF A02;
    public List A03;
    public Function0 A04;
    public Function1 A05;
    public boolean A06;

    public 1Jx render(2Gk r71) {
        csz.A0q(r71, 0);
        r71.A09(-334052993, 0);
        try {
            1js r24 = 1js.A01;
            1PS r2 = r71.A0D;
            int iA04 = AbstractC5343Mmn.A04(r24, r2, r71);
            r71.A09(-334052992, 0);
            1js r23 = 1js.A09;
            int iA05 = AbstractC5343Mmn.A04(r23, r2, r71);
            float fA00 = 18m.A00(r2.A0B);
            r71.A09(-334052991, 0);
            Integer numValueOf = Integer.valueOf(iA04);
            Float fValueOf = Float.valueOf(fA00);
            boolean z = this.A06;
            Boolean boolValueOf = Boolean.valueOf(z);
            9A6 r10 = AbstractC1602L6v.A0g(r71, new C6522NKw(this, fA00, iA04, 3), new Object[]{numValueOf, fValueOf, boolValueOf});
            r71.A09(-334052990, 0);
            9A6 r22 = AbstractC1602L6v.A0g(r71, new C6522NKw(this, fA00, iA04, 4), new Object[]{numValueOf, fValueOf, boolValueOf});
            r71.A09(-334052989, 0);
            9A6 r21 = AbstractC1602L6v.A0g(r71, new C6513NKn(fA00, iA05, 7), new Object[]{Integer.valueOf(iA05), fValueOf});
            r71.A09(-334052988, 0);
            List listA13 = Fv7.A13(r71, C6559NMh.A02(this, 134), new Object[]{this.A03, Integer.valueOf(this.A00)});
            C2504LdF c2504LdF = this.A02;
            boolean z2 = c2504LdF.A01;
            boolean z3 = !z2;
            1S9 r60 = Fv5.A0r();
            20X r5 = 1Rt.A02;
            1Rt r59 = Fv5.A0U(r5, 52);
            ArrayList arrayListA0z = 001.A0z();
            2JS r31 = 2JS.A04;
            1S9 r49 = Fv5.A0m();
            Float fValueOf2 = Float.valueOf(1.0f);
            1Rt r48 = 20Y.A02(r10, 2H1.A0h(2QL.A0Q(r5, (1S9) null, fValueOf2, (Float) null, (Float) null), Fv5.A0t(), Fv5.A0l()));
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r37 = 2QL.A01(2QL.A0Q(r5, (1S9) null, fValueOf2, (Float) null, (Float) null));
            ArrayList arrayListA0z3 = 001.A0z();
            float f = c2504LdF.A00;
            Function1 function1 = this.A05;
            1Rt r26 = 20Y.A0W(Fv7.A0b(2Jv.A09(Fv4.A0V(r5, r71, 2132038517), "android.widget.SeekBar"), new Vxz(f, 2)).A01(new 3FQ(new T45(function1, f, 3), 4)), new C6604NOb(9, function1, z));
            ArrayList arrayListA0z4 = 001.A0z();
            arrayListA0z4.add(new C3587LvU(r23, 1js.A0y, ME8.RECORDER, listA13, f));
            arrayListA0z3.add(new 2JV(r26, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r31, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            long jA00 = (long) AbstractC1602L6v.A00((long) (this.A01 * (1.0f - f)));
            arrayListA0z2.add(new FDSText(r23, null, 5Hc.A0N, null, null, String.format(Fv8.A14(), "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jA00 / 60), Long.valueOf(jA00 % 60)}, 2))));
            arrayListA0z.add(new 2JV(r48, r49, (1S9) null, (1S9) null, (2JS) null, r31, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            2JR r13 = 2JR.A03;
            1Rt r3 = 20Y.A0Q(20Y.A02(r22, Fv4.A0Q(r5, 46)), (1S9) null, Fv6.A0u(2), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null);
            boolean z4 = c2504LdF.A02;
            1Rt r25 = 20Y.A0T(Fv7.A0a(r3, 2ZT.A0I(r71, z4 ? 2132038505 : 2132038506)), new C6604NOb(10, this, z3));
            ArrayList arrayListA0z5 = 001.A0z();
            1Rt r8 = 20Y.A02(r21, Fv7.A0V(r5));
            ArrayList arrayListA0z6 = 001.A0z();
            ady adyVar = z4 ? ady.AFg : ady.AGT;
            EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
            EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_12;
            if (z2) {
                r24 = 1js.A0f;
            }
            arrayListA0z6.add(new C1834LHb(adyVar, enumC4248MHx, enumC4250MHz, r24, null, false));
            arrayListA0z5.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r31, r13, (5tT) null, (String) null, arrayListA0z6, false));
            arrayListA0z.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r31, r13, (5tT) null, (String) null, arrayListA0z5, false));
            return new 2JV(r59, r60, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r71.A07();
            throw th;
        }
    }
}
