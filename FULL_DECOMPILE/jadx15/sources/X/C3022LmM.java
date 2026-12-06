package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3022LmM extends 1NX {
    public Fragment A00;
    public C4688MZu A01;
    public InterfaceC6707NSb A02;
    public Integer A03;
    public Function1 A04;
    public Function1 A05;

    public 1Jx render(2Gk r65) {
        Function0 function0;
        boolean z;
        csz.A0q(r65, 0);
        r65.A09(-1768182362, 0);
        try {
            2Vu r15 = C6564NMm.A01(r65, 28);
            Integer num = this.A03;
            Integer num2 = 0Rv.A01;
            boolean zA1W = 001.A1W(num, num2);
            r65.A09(-1768182361, 0);
            C6570NMs.A01(r65, r15, this, new Object[]{r15.getValue()}, 85);
            r65.A07();
            r65.A09(-1768182360, 0);
            long jA07 = AbstractC1604L6x.A07(r65, C6558NMg.A02(r65, 73), new Object[]{Unit.INSTANCE});
            20X r5 = 1Rt.A02;
            1Rt r54 = 2H1.A02(2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null));
            ArrayList arrayListA0z = 001.A0z();
            1S9 r9 = Fv5.A0p();
            long jA0G = 2J6.A0G();
            1Rt r3 = Fv6.A0h(r5, r9, 1S9.A06(jA0G), jA0G);
            Float fA0i = ANR.A0i();
            1Rt r44 = 2QL.A0Q(r3, (1S9) null, (Float) null, fA0i, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            if (zA1W) {
                CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(2ZT.A0I(r65, 2132026282), AbstractC5254Mkg.A00(r65, C6615NOm.A04(r65, this, 73)));
                csz.A0p(charSequenceExpandTemplate);
                function0 = null;
                z = false;
                arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0R(r5, Fv5.A0t()), 1QN.A01, null, 1RT.A03, MGY.A2d, MGV.A02, C4035M9g.A00(2J6.A06()), charSequenceExpandTemplate, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            } else {
                String strA0o = Fv4.A0o(r65, C5340Mmk.A01(this.A02), 2132028356);
                MGY mgy = MGY.A2d;
                MGV mgv = MGV.A0b;
                long jA06 = 2J6.A06();
                C4035M9g c4035M9gA00 = C4035M9g.A00(jA06);
                1QN r25 = 1QN.A01;
                long jA09 = 2J6.A09();
                1Rt r24 = 2Jv.A0B(2Jv.A0A(Fv6.A0S(r5, jA09), true), true);
                1RT r27 = 1RT.A03;
                function0 = null;
                z = false;
                arrayListA0z2.add(new C3489Ltt(null, null, r24, r25, null, r27, mgy, mgv, c4035M9gA00, strA0o, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                CharSequence charSequenceExpandTemplate2 = TextUtils.expandTemplate(2ZT.A0I(r65, 2132028354), AbstractC5254Mkg.A00(r65, C6615NOm.A04(r65, this, 72)));
                csz.A0p(charSequenceExpandTemplate2);
                arrayListA0z2.add(new C3489Ltt(null, null, 2Jv.A0B(ANS.A0P(r5, jA09), true), r25, null, r27, mgy, MGV.A02, C4035M9g.A00(jA06), charSequenceExpandTemplate2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            arrayListA0z.add(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            InterfaceC6707NSb interfaceC6707NSb = this.A02;
            C6613NOk c6613NOkA04 = C6613NOk.A04(r15, 124);
            int iA01 = C5340Mmk.A01(interfaceC6707NSb);
            Fragment fragment = this.A00;
            if (fragment == null) {
                throw 001.A0P();
            }
            arrayListA0z.add(new C3443Lt9(fragment, this.A01, MBT.ImageOnly, interfaceC6707NSb, function0, null, c6613NOkA04, iA01, false, false));
            List list = (List) r15.getValue();
            boolean zIsEmpty = list.isEmpty();
            if (zA1W) {
                if (zIsEmpty) {
                    2JS r18 = 2JS.A04;
                    2JR r19 = 2JR.A07;
                    1Rt r13 = 2QL.A0Q(2H1.A02(2H1.A0l(2QL.A08(2QL.A06(r5), Fv8.A0o()), Fv5.A0n(), 1S9.A06(jA07))), (1S9) null, (Float) null, fA0i, (Float) null);
                    ArrayList arrayListA0z3 = 001.A0z();
                    String strA0I = 2ZT.A0I(r65, 2132028358);
                    Integer num3 = 0Rv.A00;
                    MGT mgt = MGT.A0j;
                    C6558NMg c6558NMgA02 = C6558NMg.A02(this, 72);
                    Integer numA0w = AbstractC1600L6t.A0w();
                    arrayListA0z3.add(new C3485Ltp(null, null, null, null, function0, null, mgt, null, strA0I, num2, num3, num3, numA0w, numA0w, c6558NMgA02, true, z));
                    arrayListA0z.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z3, false));
                } else {
                    C6570NMs c6570NMsA00 = C6570NMs.A00(list, this, 88);
                    1Rt r0 = AbstractC5346Mmq.A0H(r65, 2QL.A0Q(2H1.A02(Fv6.A0S(2QL.A08(2QL.A06(r5), Fv8.A0o()), jA07)), (1S9) null, (Float) null, fA0i, (Float) null), MGY.A2k, null);
                    C2802Lio c2802Lio = new C2802Lio();
                    c2802Lio.A01 = list;
                    c2802Lio.A02 = c6570NMsA00;
                    c2802Lio.A00 = r0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2802Lio);
                }
            } else if (!zIsEmpty) {
                C6570NMs c6570NMsA01 = C6570NMs.A00(list, this, 89);
                1Rt r1 = AbstractC5346Mmq.A0H(r65, 2QL.A0Q(2H1.A02(Fv6.A0S(2QL.A08(2QL.A06(r5), Fv8.A0o()), jA07)), (1S9) null, (Float) null, fA0i, (Float) null), MGY.A2k, null);
                C2802Lio c2802Lio2 = new C2802Lio();
                c2802Lio2.A01 = list;
                c2802Lio2.A02 = c6570NMsA01;
                c2802Lio2.A00 = r1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2802Lio2);
            }
            return new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r65.A07();
            throw th;
        }
    }
}
