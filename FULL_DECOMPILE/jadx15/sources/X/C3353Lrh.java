package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lrh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3353Lrh extends 1NX {
    public final Function0 A00;
    public final long A01;
    public final 1Rt A02;
    public final String A03;
    public final Function0 A04;

    public C3353Lrh(1Rt r1, String str, Function0 function0, Function0 function1, long j) {
        csz.A0o(r1);
        this.A01 = j;
        this.A02 = r1;
        this.A00 = function0;
        this.A03 = str;
        this.A04 = function1;
    }

    public 1Jx render(2Gk r12) {
        C3322LrC c3322LrC = new C3322LrC(this.A02, null, this.A04, this.A01);
        if (this.A00 == null) {
            return c3322LrC;
        }
        1Rt r4 = Fv3.A0U(1Rt.A02);
        String str = this.A03;
        if (str != null) {
            r4 = 2Jv.A07(r4, str);
        }
        return AbstractC1600L6t.A0c(c3322LrC, r4, new Y8J(0Rv.A01, 0Rv.A00, 0Rv.A0C), new Fvp(this, 128), null);
    }
}
