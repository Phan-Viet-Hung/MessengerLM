package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lim, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2800Lim extends 1NX {
    public 1Rt A00;
    public Function1 A01;
    public Function1 A02;

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        r22.A09(837245322, 0);
        try {
            List listA15 = Fv6.A15(r22, FwJ.A00(r22, 29), new Object[0]);
            long jA08 = AbstractC5346Mmq.A08(r22, MGW.A0C);
            2JS r9 = 2JS.A04;
            2JR r10 = 2JR.A03;
            1Rt r5 = this.A00;
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(AP1.A01(r22, 2H1.A09(1Rt.A02, jA08), new Hio(3, jA08, listA15, this), AbstractC1600L6t.A0D()));
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r9, r10, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
