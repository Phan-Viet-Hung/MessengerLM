package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LrC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3322LrC extends 1NX {
    public final long A00;
    public final 1Rt A01;
    public final G2i A02;
    public final Function0 A03;

    public C3322LrC(1Rt r1, G2i g2i, Function0 function0, long j) {
        csz.A0o(r1);
        csz.A0g(function0);
        this.A00 = j;
        this.A01 = r1;
        this.A02 = g2i;
        this.A03 = function0;
    }

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        1Rt r2 = this.A01;
        G2i g2iA0w = this.A02;
        if (g2iA0w == null) {
            g2iA0w = AbstractC1602L6v.A0w(r5, this.A00);
        }
        1Rt r3 = 20Y.A0d(Fv4.A0M(g2iA0w, r2), true);
        ArrayList arrayListA0z = 001.A0z();
        Object objInvoke = this.A03.invoke();
        if (objInvoke != null) {
            arrayListA0z.add(objInvoke);
        }
        return Fv5.A0d(r3, arrayListA0z, false);
    }
}
