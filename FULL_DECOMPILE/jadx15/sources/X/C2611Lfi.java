package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lfi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2611Lfi extends 1NX {
    public Function1 A00;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(-1093763821, 0);
        try {
            2Vu r7 = AbstractC1602L6v.A0X(r20, C6566NMo.A07(52));
            CallerContext callerContextA0A = CallerContext.A0A(4HW.A14(r20));
            5tT r15 = 5tT.A03;
            20X r9 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            1PS r1 = r20.A0D;
            LH0 lh0 = new LH0(r1);
            lh0.A04 = true;
            lh0.A03 = 4HX.A1X(r7);
            lh0.A00 = iIP.A02;
            lh0.A0P(2ZT.A0I(r20, 2132019944));
            LGM lgmA0C = AbstractC5347Mmr.A0C(r1);
            lgmA0C.A0Y(2ZT.A0I(r20, 2132019944));
            lgmA0C.A0X(2ZT.A0I(r20, 2132019943));
            lh0.A01 = lgmA0C;
            lh0.A02 = new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r7, this, 12));
            LH3.A09(callerContextA0A, lh0, arrayListA0z);
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, r15, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
