package X;

import com.meta.arenafoa.market.models.ArenaMarket;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2789Lib extends 1NX {
    public 1Rt A00;
    public ML8 A01;
    public ArenaMarket A02;

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    public 1Jx render(2Gk r30) {
        boolean z;
        csz.A0q(r30, 0);
        ArenaMarket arenaMarket = this.A02;
        String str = arenaMarket.A0N;
        if (str != null) {
            z = QJX.A19(str);
        }
        boolean z2 = !z;
        r30.A09(-431097950, 0);
        try {
            int iA00 = AbstractC5293Mln.A00(r30, MCS.SURFACE_PAGE);
            ML8 ml8 = this.A01;
            int i = ml8.A01;
            20X r3 = 1Rt.A02;
            1Rt r19 = 20Y.A0G(r3, iA00);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r1 = Fv6.A0K(this.A00, z ? 64 : 168);
            if (!z) {
                iA00 = ml8.A00;
            }
            arrayListA0z.add(new 2IM(20Y.A0G(r1, iA00), (2JS) null, (2JR) null, new NNA(this, i, 1, z2)));
            1Rt r9 = 2H1.A0S(r3, Fv5.A0m());
            ArrayList arrayListA0z2 = 001.A0z();
            String str2 = arenaMarket.A0H;
            if (str2 == null) {
                str2 = "";
            }
            Float fValueOf = Float.valueOf(32.0f);
            Float fA0i = ANR.A0i();
            C3384LsC c3384LsC = new C3384LsC();
            c3384LsC.A00 = arenaMarket;
            c3384LsC.A03 = str2;
            c3384LsC.A05 = true;
            c3384LsC.A02 = fValueOf;
            c3384LsC.A01 = fA0i;
            c3384LsC.A04 = true;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3384LsC);
            arrayListA0z.add(new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r30.A07();
            throw th;
        }
    }
}
