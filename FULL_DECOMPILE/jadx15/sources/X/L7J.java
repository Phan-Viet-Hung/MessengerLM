package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7J extends 579 {
    public final 1PX A00;
    public final 1PX A01;
    public final Function0 A02;
    public final boolean A03;
    public final boolean A04;

    public L7J(1PX r1, 1PX r2, Function0 function0, boolean z, boolean z2) {
        csz.A0n(r1);
        csz.A0o(r2);
        this.A01 = r1;
        this.A00 = r2;
        this.A03 = z;
        this.A04 = z2;
        this.A02 = function0;
    }

    public 2L5 A08(2Ks r9) {
        boolean z;
        1Rt r6;
        csz.A0q(r9, 0);
        if (!this.A04 || this.A02 == null) {
            z = false;
            r6 = 1Rt.A02;
        } else {
            z = true;
            r6 = Fv4.A0V(Fv3.A0U(1Rt.A02), r9, 2132020276);
        }
        long jA0d = 2J6.A0d(52);
        return AbstractC1600L6t.A0Q(r6, new 1RZ(jA0d, jA0d), AbstractC1602L6v.A0o(r9, AbstractC1602L6v.A0p(new L7K(r9, this), null, false), new L7L(6, this, r9, z)));
    }
}
