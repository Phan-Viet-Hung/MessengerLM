package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Lif, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2793Lif extends 1NX {
    public InterfaceC6707NSb A00;
    public C3246Lpy A01;
    public List A02;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        List list = this.A02;
        if (list == null || list.isEmpty()) {
            return null;
        }
        20X r13 = 1Rt.A02;
        1Rt r2 = 2H1.A0W(r13, Fv5.A0o());
        ArrayList arrayListA0z = 001.A0z();
        C3246Lpy c3246Lpy = this.A01;
        if (c3246Lpy != null) {
            arrayListA0z.add(c3246Lpy);
        }
        C1612L7f c1612L7fA03 = C1612L7f.A03(this, 115);
        long jA07 = ANS.A07();
        arrayListA0z.add(AbstractC5327MmX.A03(r20, r13, c1612L7fA03, jA07, jA07));
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
