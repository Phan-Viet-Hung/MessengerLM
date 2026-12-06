package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lrq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3362Lrq extends 1NX {
    public static final long A05 = 2J6.A0d(96);
    public int A00;
    public 1Rt A01;
    public C4430MPf A02;
    public Function1 A03;
    public fum A04;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        r29.A09(-1975891892, 0);
        try {
            C4430MPf c4430MPf = this.A02;
            Fqo fqoA0U = AbstractC1602L6v.A0U(r29, C6558NMg.A02(this, 100), new Object[]{c4430MPf.A03});
            r29.A09(-1975891891, 0);
            8f6 r18 = (8f6) 2Gp.A00(r29, C6558NMg.A02(r29, 101), new Object[0]);
            r29.A07();
            r29.A09(-1975891890, 0);
            int[] iArr = (int[]) C6564NMm.A04(r29, new Object[0], 39);
            r29.A07();
            2JS r9 = 2JS.A04;
            1Rt r5 = 2H1.A02(this.A01);
            ArrayList arrayListA0z = 001.A0z();
            long jA0G = 2J6.A0G();
            arrayListA0z.add(new C3353Lrh(2QR.A04(2QL.A05(Fv3.A0T()), C6613NOk.A04(this, 145)), c4430MPf.A00, C6558NMg.A02(this, 99), new C6554NMc(25, fqoA0U, r18, this, iArr, r29), jA0G));
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r9, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
