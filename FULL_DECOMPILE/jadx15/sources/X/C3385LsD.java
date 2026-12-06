package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.LsD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3385LsD extends 1NX {
    public static final long A06 = 2J6.A07();
    public float A00;
    public 1Rt A01;
    public C6403NEb A02;
    public List A03;
    public boolean A04;
    public boolean A05;

    public 1Jx render(2Gk r6) {
        C5152Mhr c5152Mhr;
        csz.A0q(r6, 0);
        boolean zA03 = AbstractC5253Mkf.A03(r6);
        List<N6F> list = this.A03;
        ArrayList arrayListA0z = 001.A0z();
        for (N6F n6f : list) {
            if (!zA03 || (c5152Mhr = n6f.A04) == null) {
                c5152Mhr = n6f.A06;
            }
            AbstractC1603L6w.A1P(C5152Mhr.A00(c5152Mhr), arrayListA0z);
        }
        if (arrayListA0z.isEmpty()) {
            return null;
        }
        L81 l81A0K = L81.A0K(arrayListA0z, this, 49);
        boolean z = this.A04;
        1Rt r3 = this.A01;
        return z ? AP1.A02(r6, r3, C6615NOm.A04(l81A0K, r6, 48), AbstractC1600L6t.A0D()) : (1Jx) l81A0K.invoke(r6, r3);
    }
}
