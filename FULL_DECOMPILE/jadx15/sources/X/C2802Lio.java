package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lio, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2802Lio extends 1NX {
    public 1Rt A00;
    public List A01;
    public Function0 A02;

    public 1Jx render(2Gk r62) {
        2JS r55 = Fv3.A0r(r62, 0);
        2JR r56 = 2JR.A03;
        20X r13 = this.A00;
        if (r13 == null) {
            r13 = 1Rt.A02;
        }
        ArrayList arrayListA0z = 001.A0z();
        20X r4 = 1Rt.A02;
        long jA09 = 2J6.A09();
        1Rt r25 = 2H1.A0W(r4, 1S9.A06(jA09));
        Integer numA0v = AbstractC1600L6t.A0v();
        long jA07 = ANS.A07();
        6C6 r20 = 8et.A0U;
        1PS r8 = r62.A0D;
        04s r3 = r8.A03.A01;
        XTE xte = r3.A06;
        boolean z = r3.A0O;
        boolean z2 = r3.A0g;
        Integer num = 0Rv.A00;
        8ek r6 = Fv3.A0b(r8);
        8ek.A05(r6, this.A01, L82.A01(166), NPT.A01(31));
        arrayListA0z.add(new 8er(r20, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r25, (2rI) null, (5pK) null, 9Pv.A07(r8, xte, AbstractC1600L6t.A08(r8.A0E, 1, jA07), z, z2), r6.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, numA0v, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
        String strA0I = 2ZT.A0I(r62, 2132028357);
        Integer num2 = 0Rv.A01;
        Function0 function0 = this.A02;
        1Rt r21 = Fv6.A0L(2H1.A09(2QL.A0Q(r4, (1S9) null, (Float) null, ANR.A0i(), (Float) null), 2J6.A0A()), jA09);
        1Rt r22 = AbstractC5321MmQ.A01(1S9.A06(jA09));
        Integer numA0w = AbstractC1600L6t.A0w();
        arrayListA0z.add(new C3485Ltp(r22, r21, null, null, null, null, null, null, strA0I, num2, num, num, numA0w, numA0w, function0, true, false));
        return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r55, r56, (5tT) null, (String) null, arrayListA0z, false);
    }
}
