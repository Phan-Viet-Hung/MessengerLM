package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* JADX INFO: renamed from: X.LlC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2950LlC extends 1NX {
    public int A00;
    public MigColorScheme A01;
    public List A02;
    public boolean A03;
    public boolean A04;

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        r14.A09(1733048979, 0);
        try {
            List listA15 = Fv6.A15(r14, L7G.A03(this, 59), new Object[0]);
            r14.A09(1733048980, 0);
            2Vu r2 = L7B.A02(r14, 161);
            1Rt r6 = 20Y.A0T(2QL.A04(1Rt.A02), L82.A01(59));
            long jA08 = 2ZT.A08(r14);
            return 8eo.A03(r14, r6, L89.A00(r2, this, listA15, 63), this.A01.BEe(), jA08, 2ZT.A08(r14));
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
