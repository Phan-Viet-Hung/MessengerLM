package X;

import android.text.Layout;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lfy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2627Lfy extends 1NX {
    public Function0 A00;

    public 1Jx render(2Gk r43) {
        2JS r36 = Fv3.A0r(r43, 0);
        2JR r37 = 2JR.A06;
        20X r1 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        long jA0Y = 2J6.A0Y();
        1Rt r25 = Fv4.A0P(2H1.A0n(r1, 1S9.A06(jA0Y), 1S9.A05(120.0f), Fv6.A0p()), 250.0f);
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num = 0Rv.A01;
        String strA0I = 2ZT.A0I(r43, 2132027208);
        Integer num2 = 0Rv.A00;
        C5078Mgb c5078MgbA00 = C5078Mgb.A00(strA0I, null, num2);
        arrayListA0z2.add(new LHX(Layout.Alignment.ALIGN_CENTER, null, null, null, null, C5072MgU.A00(r43, 2132038417), c5078MgbA00, null, MBF.ON_SURFACE, null, null, null, num, num2, true, false));
        arrayListA0z.add(new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        2JR r15 = 2JR.A03;
        1Rt r9 = Fv6.A0M(r1, jA0Y);
        ArrayList arrayListA0z3 = 001.A0z();
        arrayListA0z3.add(new FDSButton(null, null, num2, num, num, 2ZT.A0I(r43, 2132027207), C6611NOi.A03(this, 90), false, true, false));
        arrayListA0z.add(new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r15, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r1, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
    }
}
