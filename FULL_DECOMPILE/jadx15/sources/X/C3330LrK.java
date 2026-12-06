package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LrK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3330LrK extends 1NX {
    public static final 20V A04 = 20V.A0B;
    public int A00;
    public 1Rt A01;
    public MigColorScheme A02;
    public String A03;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        int iA01 = 2ZT.A01(r20, 2132410382);
        int iA02 = 2ZT.A01(r20, 2132410368);
        r20.A09(-553439624, 0);
        try {
            7Xs r7 = (7Xs) 2Gp.A00(r20, new NMM(this, iA02, r20, iA01, 6), new Object[]{this.A03, this.A02, Integer.valueOf(iA01), Integer.valueOf(iA02)});
            r20.A07();
            int iA03 = 2ZT.A01(r20, 2132410414);
            20X r6 = 1Rt.A02;
            int i = this.A00;
            1Rt r8 = 2QL.A0F(r6, Fv4.A0d((iA01 / 2) + iA03), i, ((long) iA03) | 9221401712017801216L).A00(this.A01);
            ArrayList arrayListA0z = 001.A0z();
            Fv7.A18(r7, r6, arrayListA0z, true);
            return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
