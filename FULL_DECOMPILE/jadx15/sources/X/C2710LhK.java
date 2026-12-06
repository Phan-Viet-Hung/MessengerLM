package X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LhK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2710LhK extends 1NX {
    public C5160Mhz A00;
    public Function1 A01;

    public 1Jx render(2Gk r45) {
        csz.A0q(r45, 0);
        r45.A09(-112876747, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r45, new Fvv(r45, this, 138), new Object[]{false});
            r45.A09(-112876746, 0);
            float fA01 = Fv8.A01(r45, FwJ.A00(r45, 28), new Object[0]);
            long jA07 = ANS.A07();
            2JS r38 = 2JS.A07;
            2JR r39 = 2JR.A06;
            1Rt r5 = 20Y.A02(drawableA00, 2H1.A0m(Fv7.A0W(1Rt.A02), Fv5.A0l(), 1S9.A06(2J6.A09())));
            long jA03 = Fv3.A03(fA01);
            1Rt r34 = Fvp.A01(Fv3.A0U(2QL.A00(MR9.A00(r45, new C5073MgV(1S9.A06(jA07), AbstractC5346Mmq.A0N(r45, MGY.A3G, null)), 1S9.A06(jA03)), Fv7.A0R(AbstractC1602L6v.A0w(r45, jA03), r5))), this, 106);
            1Rz r1 = Fv3.A0a();
            String strA12 = 4HW.A12(this.A00.A06);
            MGV mgv = MGV.A0K;
            return new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, r38, r39, (5tT) null, (String) null, Fv3.A10(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, strA12, null, null, null, null, null, 1, 0, 0, false, false, false, false), r1), false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
