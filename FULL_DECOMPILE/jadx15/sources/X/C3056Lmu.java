package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lmu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3056Lmu extends 1NX {
    public L9P A00;
    public C5098Mgy A01;
    public C5317MmK A02;
    public Function1 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    public 1Jx render(2Gk r26) {
        csz.A0q(r26, 0);
        r26.A09(723321066, 0);
        try {
            String strA15 = AbstractC1602L6v.A15(r26, C6558NMg.A02(r26, 16), new Object[0]);
            r26.A09(723321067, 0);
            2nS.A00(r26, NIE.A04(this, null, 66), new Object[]{this.A01});
            r26.A07();
            r26.A09(723321068, 0);
            2nS.A00(r26, NIE.A04(this, null, 67), new Object[]{Boolean.valueOf(this.A06)});
            Function1 function1 = this.A04;
            L9P l9p = this.A00;
            long jA07 = ANS.A07();
            boolean z = this.A02.A0D;
            boolean z2 = this.A05;
            return new C3484Lto(AbstractC5346Mmq.A0H(r26, Fv3.A0T(), MGY.A1t, null), l9p, MGT.A08, "", strA15, null, C6558NMg.A02(this, 14), C6558NMg.A02(this, 15), null, null, null, function1, 0, jA07, z, z2, true);
        } finally {
            r26.A07();
        }
    }
}
