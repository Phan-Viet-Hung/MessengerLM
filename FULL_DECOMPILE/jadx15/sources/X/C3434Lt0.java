package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3434Lt0 extends 1NX {
    public static final long A09 = 2J6.A09();
    public int A00;
    public 1Rt A01;
    public 1S9 A02;
    public 1S9 A03;
    public String A04;
    public List A05;
    public Function0 A06;
    public Function1 A07;
    public boolean A08;

    public 1Jx render(2Gk r55) {
        csz.A0q(r55, 0);
        List<C4423MOy> listA1S = QJb.A1S(this.A05, this.A00);
        boolean z = this.A08;
        float f = z ? 1.0f : 0.5f;
        8ej r20 = 8ei.A00(r55, (1S9) null, 1S9.A06(A09), (1S9) null, (1S9) null);
        1S9 r0 = this.A03;
        Boolean bool = (r0 == null && this.A02 == null) ? null : false;
        1S9 r1 = this.A02;
        1Rt r24 = 2H1.A0V(20Y.A0C(Fv3.A0T(), f), Fv5.A0l()).A00(this.A01);
        long jA07 = ANS.A07();
        6C6 r19 = 8et.A0U;
        1PS r6 = r55.A0D;
        04s r2 = r6.A03.A01;
        XTE xte = r2.A06;
        boolean z2 = r2.A0O;
        boolean z3 = r2.A0g;
        Integer num = 0Rv.A00;
        8ek r5 = Fv3.A0b(r6);
        for (C4423MOy c4423MOy : listA1S) {
            String str = c4423MOy.A00;
            long j = C3388LsG.A08;
            String str2 = c4423MOy.A01;
            7HS r3 = str2 == null ? 7HS.A0S : null;
            String str3 = c4423MOy.A02;
            boolean zAreEqual = csz.areEqual(str, this.A04);
            C6570NMs c6570NMsA00 = C6570NMs.A00(c4423MOy, this, 8);
            csz.A0f(str3);
            C3388LsG c3388LsG = new C3388LsG();
            c3388LsG.A01 = str2;
            c3388LsG.A00 = r3;
            c3388LsG.A02 = str3;
            c3388LsG.A05 = zAreEqual;
            c3388LsG.A04 = z;
            c3388LsG.A03 = c6570NMsA00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c3388LsG, r5, str);
        }
        long j2 = C3388LsG.A08;
        7HS r4 = 7HS.A2G;
        C1618L7l c1618L7lA04 = C1618L7l.A04(this, 125);
        C3388LsG c3388LsG2 = new C3388LsG();
        c3388LsG2.A01 = null;
        c3388LsG2.A00 = r4;
        c3388LsG2.A02 = "Add";
        c3388LsG2.A05 = false;
        c3388LsG2.A04 = z;
        c3388LsG2.A03 = c1618L7lA04;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        8ek.A02(c3388LsG2, r5, "add_more");
        return new 8er(r19, r20, (5yA) null, (9S6) null, (2Cj) null, r24, (2rI) null, (5pK) null, 9Pv.A07(r6, xte, AbstractC1600L6t.A08(r6.A0E, 1, jA07), z2, z3), r5.A01, (62i) null, (9Ua) null, r0, r1, (1S9) null, (1S9) null, (1S9) null, bool, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
    }
}
