package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lx5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3685Lx5 extends 579 {
    public final int A00;
    public final long A01;
    public final 4Zh A02;
    public final Integer A03;
    public final Function0 A04;
    public final boolean A05;

    public C3685Lx5(4Zh r1, Integer num, Function0 function0, int i, long j, boolean z) {
        csz.A0f(r1);
        this.A00 = i;
        this.A01 = j;
        this.A02 = r1;
        this.A05 = z;
        this.A03 = num;
        this.A04 = function0;
    }

    public 2L5 A08(2Ks r8) {
        csz.A0q(r8, 0);
        r8.A09(1908776307, 0);
        try {
            2np r6 = C6566NMo.A02(r8, 134);
            r8.A09(1908776308, 0);
            2np r5 = Fv3.A0Q(r8, C1629L7w.A03(this, 29));
            r8.A09(1908776309, 0);
            C6569NMr.A04(r8, r5, this, new Object[]{this.A04}, 50);
            r8.A07();
            long j = this.A01;
            C5936Mxx c5936Mxx = new C5936Mxx();
            c5936Mxx.A00 = j;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1600L6t.A0Q(null, c5936Mxx, AbstractC1602L6v.A0o(r8, AbstractC1602L6v.A0p(C5865Mwo.A00, null, true), L8U.A00(r6, r5, this, r8, 10)));
        } catch (Throwable th) {
            r8.A07();
            throw th;
        }
    }
}
