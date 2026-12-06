package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ljn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2863Ljn extends 1NX {
    public 1Jx A00;
    public 1Jx A01;
    public MLA A02;
    public Function1 A03;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        r29.A09(-547456942, 0);
        try {
            MMF mmf = (MMF) 2Gp.A00(r29, C6559NMh.A02(r29, 57), new Object[0]);
            20X r4 = Fv3.A0R(r29);
            1Rt r1 = 2QL.A06(r4);
            long jA07 = ANS.A07();
            1Rt r6 = 20Y.A0W(2QL.A0E(r1, 1S9.A06(jA07)), C6616NOn.A02(mmf, this, 151));
            1Rt r18 = 20Y.A0c(r4, true);
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A00;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            long jA0E = 2J6.A0E();
            MLA mla = this.A02;
            NPZ npz = mla == null ? new NPZ(mmf, 4) : null;
            L7H l7hA02 = L7H.A02(mmf, 44);
            if (mla != null) {
                r6 = 3FT.A01(r6, new f2Q(mmf, this), 001.A1Z(mla.A02, mla.A00));
            }
            arrayListA0z.add(AbstractC5327MmX.A07(r29, r6, C6611NOi.A03(this, 19), l7hA02, npz, jA07, jA0E, false, true, false, false));
            return new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
