package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ln0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3062Ln0 extends 1NX {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public 62i A04;
    public List A05;
    public Function1 A06;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r54) throws 0S4 {
        csz.A0q(r54, 0);
        8ej r19 = 8ei.A00(r54, (1S9) null, Fv7.A0w(this.A02), Fv7.A0w(this.A00), Fv7.A0w(this.A01));
        62i r0 = this.A04;
        WFb wFb = new WFb();
        2As r23 = 2As.A03;
        int i = 0;
        C6643NPo c6643NPo = new C6643NPo(r54, this, 4);
        long jA07 = ANS.A07();
        20X r12 = 1Rt.A02;
        1PS r5 = r54.A0D;
        04s r1 = r5.A03.A01;
        XTE xte = r1.A06;
        boolean z = r1.A0O;
        boolean z2 = r1.A0g;
        Integer num = 0Rv.A00;
        8ek r4 = Fv3.A0b(r5);
        List list = this.A05;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            C4843Mca c4843Mca = (C4843Mca) obj;
            float f = this.A03;
            list.size();
            long jA0W = 2J6.A0W();
            1Rt r2 = Fv6.A0X(Fv5.A0P(AbstractC5346Mmq.A0H(r4, r12, MGY.A0N, null), f), jA0W);
            String strA0I = c4843Mca.A0E;
            if (strA0I == null) {
                strA0I = 2ZT.A0I(r4, 2132029549);
            }
            8ek.A02(new C3322LrC(2Jv.A07(r2, strA0I), null, C6571NMt.A02(r4, c4843Mca, this, 146), jA0W), r4, Integer.valueOf(i));
            i = i2;
        }
        return new 8er((6C6) null, r19, (5yA) null, (9S6) null, (2Cj) null, r12, (2rI) null, (5pK) null, 9Pv.A04(wFb, r5, xte, r23, Integer.MAX_VALUE, AbstractC1600L6t.A08(r5.A0E, 1, jA07), z, z2), r4.A01, r0, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, c6643NPo, (1X4) null, true, true, true, true, false);
    }
}
