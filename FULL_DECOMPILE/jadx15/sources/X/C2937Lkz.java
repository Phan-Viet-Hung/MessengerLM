package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lkz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2937Lkz extends 1NX {
    public int A00;
    public CallerContext A01;
    public C2375Lay A02;
    public List A03;
    public Function0 A04;

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        r21.A09(1058321087, 0);
        try {
            2mH r7 = 2mH.A03;
            2mN r1 = 1QY.A05(r7, "silverstone_large_facepile_fade_in");
            float fA01 = Fv6.A01(r1, 2ae.A00);
            AbstractC1601L6u.A1S(r1, 400);
            2mc.A00(r21, r1);
            1Rt r2 = Fv3.A0W(Fv3.A0R(r21), this.A00);
            C2375Lay c2375Lay = this.A02;
            1Rt r0 = Fv4.A0R(r2, c2375Lay.A00);
            1PS r4 = r21.A0D;
            1Rt r9 = 2QR.A07(4bK.A00(r4, r0, r7, "silverstone_large_facepile_fade_in"), L8W.A03(this, 118), fA01, fA01);
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = QJb.A1B(this.A03, c2375Lay.A01).iterator();
            while (it.hasNext()) {
                02y r3 = 18k.A1B(it);
                String str = (String) r3.first;
                C2468Lcc c2468Lcc = (C2468Lcc) r3.second;
                8f2 r5 = 8f0.A05(r4);
                Fv4.A1B(r5, str, (java.util.Map) null);
                r5.A28(this.A01);
                r5.A26(XEL.A01);
                int i = c2468Lcc.A02;
                r5.A18(i);
                r5.A0z(i);
                r5.A0L();
                r5.A1h(2J8.A08, (int) c2468Lcc.A00);
                r5.A1h(2J8.A09, (int) c2468Lcc.A01);
                ANS.A1B(r5, arrayListA0z);
            }
            return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
