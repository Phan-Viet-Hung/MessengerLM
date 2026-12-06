package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3054Lms extends 1NX {
    public int A00;
    public int A01;
    public C4731Maj A02;
    public M4L A03;
    public Function1 A04;
    public Function1 A05;
    public boolean A06;

    public 1Jx render(2Gk r50) {
        csz.A0q(r50, 0);
        r50.A09(758813890, 0);
        try {
            2Vu r7 = Fv5.A0H(r50, new Fvk(128));
            r50.A09(758813891, 0);
            62i r3 = (62i) 2Gp.A00(r50, new Fvk(129), new Object[0]);
            Boolean bool = (Boolean) Fv4.A0i(r50, r7);
            boolean zBooleanValue = bool.booleanValue();
            r50.A09(758813892, 0);
            Yod yod = this.A03.A02;
            M4P m4p = (M4P) QJb.A0y(yod);
            2Vw.A00(r50, new Hia(32, r3, this, zBooleanValue), new Object[]{m4p != null ? ((MYH) m4p).A00 : null, bool});
            20X r1 = Fv3.A0R(r50);
            1Rt r19 = 2H1.A0V(Fv5.A0U(2H1.A02(r1), 130), Fv5.A0u());
            FwJ fwJA00 = FwJ.A00(r7, 16);
            long jA07 = ANS.A07();
            6C6 r14 = 8et.A0U;
            1PS r5 = r50.A0D;
            04s r0 = r5.A03.A01;
            XTE xte = r0.A06;
            boolean z = r0.A0O;
            boolean z2 = r0.A0g;
            Integer num = 0Rv.A00;
            8ek r2 = Fv3.A0b(r5);
            8ek.A00(new 2IP(20Y.A0f(2H1.A0T(r1, Fv7.A0x(this.A01)), false), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r2);
            8ek.A05(r2, yod, L82.A01(106), new Hk0(this, 18));
            return new 8er(r14, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r19, (2rI) null, (5pK) null, 9Pv.A06(r5, xte, Fv3.A02(r5, jA07), z, z2), r2.A01, r3, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, fwJA00, (1X4) null, (1X4) null, true, true, false, true, false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
