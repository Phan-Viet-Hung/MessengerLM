package X;

import android.os.Handler;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: X.Ljz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2875Ljz extends 1NX {
    public 1Rt A00;
    public C4414MOp A01;
    public List A02;
    public boolean A03;

    public 1Jx render(2Gk r23) {
        boolean z;
        csz.A0q(r23, 0);
        C4414MOp c4414MOp = this.A01;
        int iA02 = Fv5.A02(r23, c4414MOp.A01);
        r23.A09(1371109042, 0);
        try {
            List list = this.A02;
            int iA03 = Fv8.A03(r23, C1664L9f.A03(r23, this, 141), new Object[]{c4414MOp, Boolean.valueOf(list.isEmpty())});
            int i = iA03 + iA02;
            int i2 = (iA03 * 2) + iA02;
            r23.A09(1371109043, 0);
            List listA15 = Fv6.A15(r23, L7X.A00(this, i, 33), new Object[]{list, Integer.valueOf(i)});
            r23.A09(1371109044, 0);
            2Vu r4 = Fv5.A0H(r23, C1618L7l.A04(listA15, 10));
            r23.A09(1371109045, 0);
            List listA16 = Fv6.A15(r23, new C1664L9f(r4, listA15, 142), new Object[]{r4.getValue(), listA15});
            r23.A09(1371109046, 0);
            Set set = (Set) C1618L7l.A01(r23, listA15, new Object[]{listA15}, 9);
            r23.A07();
            if (!(listA16 instanceof Collection) || !listA16.isEmpty()) {
                Iterator it = listA16.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (!set.contains(((MO9) it.next()).A01.A01)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            r23.A09(1371109047, 0);
            Handler handler = (Handler) C6567NMp.A06(r23, new Object[0], 41);
            r23.A07();
            r23.A09(1371109048, 0);
            2Vw.A00(r23, new C1664L9f(r4, listA15, 139), new Object[]{listA15});
            r23.A07();
            r23.A09(1371109049, 0);
            2Vw.A00(r23, new C1643L8k(10, set, handler, r4, z), new Object[]{set, Boolean.valueOf(z)});
            r23.A07();
            return list.isEmpty() ? AbstractC1600L6t.A0P() : new 2IM(4HX.A0L(Fv3.A0T(), i2).A00(this.A00), (2JS) null, (2JR) null, new NNV(listA16, this, listA15, i, i2, iA03, 2));
        } catch (Throwable th) {
            r23.A07();
            throw th;
        }
    }
}
