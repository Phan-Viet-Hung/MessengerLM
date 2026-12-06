package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3524LuT extends 1NX {
    public final 1Rt A00;
    public final 1QN A01;
    public final AbstractC4258MIh A02;
    public final CharSequence A03;
    public final Integer A04;
    public final Integer A05;

    public C3524LuT(1QN r3, CharSequence charSequence, Integer num, Integer num2) {
        csz.A0n(charSequence);
        C3893M3c c3893M3c = C3893M3c.A00;
        this.A03 = charSequence;
        this.A05 = num;
        this.A04 = num2;
        this.A01 = r3;
        this.A00 = null;
        this.A02 = c3893M3c;
    }

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        CharSequence charSequence = this.A03;
        Integer num = this.A05;
        Integer num2 = this.A04;
        csz.A0q(num, 0);
        csz.A0o(num2);
        C6044Mzs c6044Mzs = new C6044Mzs();
        c6044Mzs.A01 = num;
        c6044Mzs.A00 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1QN r5 = this.A01;
        AbstractC4258MIh abstractC4258MIh = this.A02;
        20X r4 = this.A00;
        if (r4 == null) {
            r4 = 1Rt.A02;
        }
        return new C3487Ltr(null, null, null, r4, r5, null, 1RT.A03, c6044Mzs, abstractC4258MIh, charSequence, null, null, null, 0, 0, 0, false, false);
    }

    public C3524LuT(1Rt r2, 1QN r3, CharSequence charSequence, Integer num, Integer num2, long j, long j2) {
        csz.A0n(charSequence);
        M3b m3b = new M3b(j, j2);
        this.A03 = charSequence;
        this.A05 = num;
        this.A04 = num2;
        this.A01 = r3;
        this.A00 = r2;
        this.A02 = m3b;
    }
}
