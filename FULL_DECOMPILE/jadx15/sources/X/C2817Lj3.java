package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Lj3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2817Lj3 extends 1NX {
    public int A00;
    public List A01;
    public fum A02;

    public 1Jx render(2Gk r36) {
        csz.A0q(r36, 0);
        r36.A09(-231307605, 0);
        try {
            2Vu r10 = C6564NMm.A01(r36, 167);
            List list = this.A01;
            int size = list.size();
            int size2 = this.A00;
            int i = size - size2;
            if (4HX.A1X(r10)) {
                size2 = list.size();
            }
            2JR r22 = 2JR.A06;
            2JS r21 = 2JS.A07;
            5tT r23 = 5tT.A03;
            long jA09 = 2J6.A09();
            1Rt r16 = 2H1.A0a(1Rt.A02, AbstractC5346Mmq.A0K(r36, MGX.A0S), AbstractC5346Mmq.A0K(r36, MGX.A0R));
            1S9 r17 = 1S9.A06(jA09);
            ArrayList arrayListA0z = 001.A0z();
            for (int i2 = 0; i2 < size2; i2++) {
                C4443MPs c4443MPs = (C4443MPs) QJb.A13(list, i2);
                if (c4443MPs != null) {
                    String str = c4443MPs.A03;
                    String str2 = c4443MPs.A01;
                    java.util.Map map = c4443MPs.A05;
                    String str3 = c4443MPs.A04;
                    if (str3 == null) {
                        str3 = "";
                    }
                    arrayListA0z.add(new C3560Lv3(null, MGY.A0r, str, str2, map, new NMI(i2, 24, c4443MPs, this), 002.A0p(str3.length()), false, AbstractC5346Mmq.A0P(r36, MGU.A0T), c4443MPs.A06));
                }
            }
            if (i > 0 && !4HX.A1X(r10)) {
                arrayListA0z.add(new C3560Lv3(null, MGY.A0r, 2ZT.A0J(r36, String.valueOf(i), AbstractC5346Mmq.A0P(r36, MGU.A0U) ? 2132029697 : 2132029696), null, 4NS.A0N(), C6562NMk.A04(r10, 5), true, true, false, true));
            }
            return new 2JV(r16, r17, (1S9) null, (1S9) null, (2JS) null, r21, r22, r23, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r36.A07();
            throw th;
        }
    }
}
