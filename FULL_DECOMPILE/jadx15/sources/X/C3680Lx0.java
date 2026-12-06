package X;

import java.util.Arrays;

/* JADX INFO: renamed from: X.Lx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3680Lx0 extends 579 {
    public final boolean A00 = true;
    public final int[] A01;
    public final int A02;
    public final 1Rt A03;

    public C3680Lx0(1Rt r2, int[] iArr, int i) {
        this.A02 = i;
        this.A01 = iArr;
        this.A03 = r2;
    }

    public 2L5 A08(2Ks r6) {
        csz.A0q(r6, 0);
        int[] iArr = this.A01;
        Integer numValueOf = iArr != null ? Integer.valueOf(Arrays.hashCode(iArr)) : null;
        int i = this.A02;
        return AbstractC1600L6t.A0Q(this.A03, new 1RZ(i, i), AbstractC1602L6v.A0o(r6, AbstractC1603L6w.A0a(f2L.A00, false), new ctk(numValueOf, this, 24)));
    }
}
