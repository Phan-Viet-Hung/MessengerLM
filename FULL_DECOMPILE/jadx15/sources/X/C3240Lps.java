package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lps, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3240Lps extends 1NX {
    public final 3IL A00;
    public final Integer A01;

    public C3240Lps(3IL r1, Integer num) {
        this.A00 = r1;
        this.A01 = num;
    }

    public 1Jx render(2Gk r4) {
        C6034Mzi c6034Mzi = new C6034Mzi(this.A00, this.A01);
        20X r0 = 1Rt.A02;
        C2698Lh8 c2698Lh8 = new C2698Lh8();
        c2698Lh8.A01 = c6034Mzi;
        c2698Lh8.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2698Lh8;
    }
}
