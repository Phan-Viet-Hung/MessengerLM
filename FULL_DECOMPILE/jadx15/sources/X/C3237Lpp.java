package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lpp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3237Lpp extends 1NX {
    public final Function1 A00;
    public final 1f1 A01;

    public C3237Lpp(1f1 r1, Function1 function1) {
        this.A01 = r1;
        this.A00 = function1;
    }

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        return AbstractC1601L6u.A0Z((1Jx) this.A00.invoke(r5), 02y.A01(NS1.class, new C2526LeA(this.A01, false)));
    }
}
