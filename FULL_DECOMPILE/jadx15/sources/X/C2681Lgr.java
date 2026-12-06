package X;

import com.facebook.fds.FDSButton;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lgr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2681Lgr extends 1NX {
    public Function0 A00;
    public Function0 A01;

    public 1Jx render(2Gk r46) {
        csz.A0q(r46, 0);
        r46.A09(-603266608, 0);
        try {
            69D r1 = 69D.A0u;
            1PS r6 = r46.A0D;
            long jA0B = AbstractC5343Mmn.A0B(r1, r6, r46);
            r46.A09(-603266607, 0);
            long jA0B2 = AbstractC5343Mmn.A0B(69D.A19, r6, r46);
            r46.A09(-603266606, 0);
            long jA0B3 = AbstractC5343Mmn.A0B(69D.A0X, r6, r46);
            20X r5 = 1Rt.A02;
            1Rt r35 = Fv8.A0W(r5, jA0B, jA0B2);
            ArrayList arrayListA0z = 001.A0z();
            String strA0I = 2ZT.A0I(r46, 2132038499);
            arrayListA0z.add(new FDSText(1js.A18, null, 5Hc.A0P, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), strA0I));
            2JR r23 = 2JR.A03;
            1S9 r18 = 1S9.A06(jA0B3);
            1Rt r17 = Fv6.A0R(r5, jA0B3);
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I2 = 2ZT.A0I(r46, 2132038503);
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A0C;
            C6611NOi c6611NOiA03 = C6611NOi.A03(this, 27);
            Integer num3 = 0Rv.A00;
            arrayListA0z2.add(new FDSButton(null, null, num, num2, num3, strA0I2, c6611NOiA03, false, true, false));
            arrayListA0z2.add(new FDSButton(null, null, 0Rv.A0Y, num2, num3, 2ZT.A0I(r46, 2132038500), C6611NOi.A03(this, 28), false, true, false));
            arrayListA0z.add(new 2JV(r17, r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r23, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r46.A07();
            throw th;
        }
    }
}
