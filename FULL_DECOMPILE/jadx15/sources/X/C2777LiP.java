package X;

import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2777LiP extends 1NX {
    public MBK A00;
    public Object A01;
    public List A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r10) throws 0Up {
        Object next;
        MAZ maz;
        csz.A0q(r10, 0);
        List list = this.A02;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C4674MYw c4674MYw = (C4674MYw) next;
            if (c4674MYw.A01 == 0Rv.A00 && c4674MYw.A04.equals(this.A01)) {
                break;
            }
        }
        C4674MYw c4674MYw2 = (C4674MYw) next;
        Object obj = c4674MYw2 != null ? c4674MYw2.A04 : null;
        r10.A09(1507007193, 0);
        try {
            MBK mbk = this.A00;
            List listA15 = Fv6.A15(r10, C1664L9f.A03(obj, this, 51), new Object[]{list, obj, mbk});
            int iA07 = 7Br.A07(mbk, 0);
            if (iA07 == 0) {
                maz = MAZ.CENTER;
            } else {
                if (iA07 != 1 && iA07 != 2) {
                    throw 18k.A1A();
                }
                maz = MAZ.NONE;
            }
            csz.A0q(listA15, 0);
            C2775LiN c2775LiN = new C2775LiN();
            c2775LiN.A02 = listA15;
            c2775LiN.A01 = obj;
            c2775LiN.A00 = maz;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2775LiN;
        } catch (Throwable th) {
            r10.A07();
            throw th;
        }
    }
}
