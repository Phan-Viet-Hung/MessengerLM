package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Lk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2878Lk2 extends 1NX {
    public int A00;
    public List A01;
    public java.util.Map A02;
    public fum A03;

    public 1Jx render(2Gk r35) {
        csz.A0q(r35, 0);
        r35.A09(-1618405622, 0);
        try {
            2Vu r10 = C6567NMp.A03(r35, 137);
            List list = this.A01;
            int size = list.size();
            int size2 = this.A00;
            int i = size - size2;
            if (4HX.A1X(r10)) {
                size2 = list.size();
            }
            2JR r21 = 2JR.A06;
            2JS r20 = 2JS.A07;
            5tT r22 = 5tT.A03;
            1S9 r16 = Fv5.A0t();
            20X r15 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            for (int i2 = 0; i2 < size2; i2++) {
                iN5 in5 = (iN5) QJb.A13(list, i2);
                if (in5 != null) {
                    String str = in5.A00;
                    if (str == null) {
                        str = "";
                    }
                    arrayListA0z.add(new C3560Lv3(null, MGY.A0r, in5.A02, in5.A01, this.A02, new NMK(this, str, i2, 8), 002.A0p(str.length()), false, AbstractC5346Mmq.A0P(r35, MGU.A0T), true));
                }
            }
            if (i > 0 && !4HX.A1X(r10)) {
                arrayListA0z.add(new C3560Lv3(null, MGY.A0r, 2ZT.A0J(r35, String.valueOf(i), AbstractC5346Mmq.A0P(r35, MGU.A0U) ? 2132029697 : 2132029696), null, 4NS.A0N(), C1618L7l.A04(r10, 119), true, true, false, true));
            }
            return new 2JV(r15, r16, (1S9) null, (1S9) null, (2JS) null, r20, r21, r22, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
