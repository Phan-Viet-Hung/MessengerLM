package X;

/* JADX INFO: renamed from: X.MgV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5073MgV {
    public final 1S9 A00;
    public final Integer A01;

    public C5073MgV(1S9 r1, Integer num) {
        this.A01 = num;
        this.A00 = r1;
    }

    public final void A00(9BM r3, 1PW r4, 2J8 r5) {
        csz.A0f(r4);
        Integer num = this.A01;
        if (num != null) {
            r3.A07(r5, num.intValue());
        }
        1S9 r0 = this.A00;
        if (r0 != null) {
            r3.A08(r5, 2J6.A00(r4, r0.A00));
        }
    }

    public C5073MgV() {
        this(null, null);
    }
}
