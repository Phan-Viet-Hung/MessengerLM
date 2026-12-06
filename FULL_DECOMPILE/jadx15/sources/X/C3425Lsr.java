package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Lsr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3425Lsr extends 1NX {
    public static final long A08;
    public static final long A09;
    public int A00;
    public long A01;
    public 1Rt A02;
    public C5135MhZ A03;
    public MGY A04;
    public List A05;
    public java.util.Map A06;
    public fum A07;

    static {
        long jA09 = 2J6.A09();
        A08 = jA09;
        A09 = jA09;
    }

    public 1Jx render(2Gk r36) {
        csz.A0q(r36, 0);
        r36.A09(1909417775, 0);
        try {
            2Vu r12 = C6567NMp.A03(r36, 138);
            List list = this.A05;
            int size = list.size();
            int size2 = this.A00;
            int i = size - size2;
            if (4HX.A1X(r12)) {
                size2 = list.size();
            }
            2JR r21 = 2JR.A06;
            2JS r20 = 2JS.A07;
            5tT r22 = 5tT.A03;
            long j = this.A01;
            long j2 = A09;
            1Rt r2 = this.A02;
            1S9 r17 = 1S9.A06(j);
            1S9 r18 = 1S9.A06(j2);
            ArrayList arrayListA0z = 001.A0z();
            for (int i2 = 0; i2 < size2; i2++) {
                C4831McN c4831McN = (C4831McN) QJb.A13(list, i2);
                if (c4831McN != null) {
                    Uri uri = c4831McN.A00;
                    String string = uri != null ? uri.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    String str = c4831McN.A02;
                    if (str == null) {
                        str = "";
                    }
                    C5152Mhr c5152Mhr = c4831McN.A06;
                    arrayListA0z.add(new C3560Lv3(this.A03, this.A04, str, c5152Mhr != null ? c5152Mhr.A05 : null, this.A06, new NMK(this, string, i2, 9), 002.A0p(string.length()), false, AbstractC5346Mmq.A0P(r36, MGU.A0T), true));
                }
            }
            if (i > 0 && !4HX.A1X(r12)) {
                arrayListA0z.add(new C3560Lv3(this.A03, this.A04, 2ZT.A0J(r36, String.valueOf(i), AbstractC5346Mmq.A0P(r36, MGU.A0U) ? 2132029697 : 2132029696), null, 4NS.A0N(), C1618L7l.A04(r12, 123), true, true, false, true));
            }
            return new 2JV(r2, (1S9) null, r17, r18, (2JS) null, r20, r21, r22, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r36.A07();
            throw th;
        }
    }
}
