package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2926Lko extends 1NX {
    public String A00;
    public Function0 A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;

    public 1Jx render(2Gk r50) {
        csz.A0q(r50, 0);
        r50.A09(-160350603, 0);
        try {
            AbstractC4252MIb abstractC4252MIbA01 = AbstractC5188MiY.A01(r50, MAR.CARD);
            1Rt r19 = 2H1.A0R(Fv3.A0R(r50), Fv5.A0o());
            long jA07 = ANS.A07();
            6C6 r14 = 8et.A0U;
            1PS r11 = r50.A0D;
            04s r2 = r11.A03.A01;
            XTE xte = r2.A06;
            boolean z = r2.A0O;
            boolean z2 = r2.A0g;
            Integer num = 0Rv.A00;
            8ek r6 = Fv3.A0b(r11);
            String strA0I = 2ZT.A0I(r6, 2132027822);
            Function0 function0 = this.A01;
            csz.A0q(function0, 1);
            C2674Lgk c2674Lgk = new C2674Lgk();
            c2674Lgk.A00 = strA0I;
            c2674Lgk.A01 = function0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A00(c2674Lgk, r6);
            AbstractC5188MiY.A02(r6, abstractC4252MIbA01, C6614NOl.A03(this, 139));
            return new 8er(r14, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r19, (2rI) null, (5pK) null, 9Pv.A0A(r11, xte, AbstractC1601L6u.A03(r11, 1, jA07), z, z2), r6.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
