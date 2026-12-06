package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LhI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2708LhI extends 1NX {
    public 1Rt A00;
    public boolean A01;

    public 1Jx render(2Gk r52) {
        Object c3291Lqh;
        csz.A0q(r52, 0);
        boolean z = this.A01;
        String strA0I = 2ZT.A0I(r52, z ? 2132029403 : 2132029402);
        String strA0I2 = 2ZT.A0I(r52, 2132029401);
        1Rt r41 = 2H1.A02(this.A00);
        2JR r46 = 2JR.A03;
        2JS r45 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        20X r2 = 1Rt.A02;
        1Rt r6 = Fv8.A0S(r2, 88);
        if (z) {
            long jA0H = 2J6.A0H();
            C3242Lpu c3242Lpu = new C3242Lpu();
            c3242Lpu.A00 = jA0H;
            c3242Lpu.A01 = r6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c3291Lqh = c3242Lpu;
        } else {
            c3291Lqh = new C3291Lqh(r6, C6218N6w.A00, false);
        }
        arrayListA0z.add(c3291Lqh);
        MGY mgy = MGY.A2d;
        MGV mgv = MGV.A0a;
        1QN r9 = 1QN.A01;
        1Rt r5 = 2H1.A0L(r2, Fv5.A0r());
        long jA07 = AbstractC1603L6w.A07();
        1Rt r8 = Fv6.A0X(r5, jA07);
        1RT r11 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(null, null, r8, r9, null, r11, mgy, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0X(2H1.A0L(Fv4.A0Q(r2, 262), Fv5.A0m()), jA07), r9, null, r11, MGY.A2p, MGV.A02, gqK, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, r45, r46, (5tT) null, (String) null, arrayListA0z, false);
    }
}
