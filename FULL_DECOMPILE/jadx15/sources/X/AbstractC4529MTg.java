package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MTg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4529MTg {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C4377MNe A00(C5165Mi4 c5165Mi4) throws 0Up {
        Integer num;
        String str;
        StringBuilder sbA0v;
        csz.A0q(c5165Mi4, 0);
        int iIntValue = c5165Mi4.A01.intValue();
        if (iIntValue != 0 && iIntValue != 1) {
            if (iIntValue == 3) {
                num = 0Rv.A0C;
            } else {
                if (iIntValue != 2) {
                    throw 18k.A1A();
                }
                num = 0Rv.A01;
            }
            String str2 = c5165Mi4.A05;
            if (iIntValue != 3) {
                long j = c5165Mi4.A00;
                sbA0v = 001.A0w("contextual:", str2);
                sbA0v.append(":");
                sbA0v.append(j);
            } else {
                str = c5165Mi4.A07;
                if (str == null) {
                    str = "";
                }
                sbA0v = 001.A0w("event:", str2);
                sbA0v.append(":");
            }
            String string = sbA0v.toString();
            C4377MNe c4377MNe = new C4377MNe();
            c4377MNe.A01 = string;
            c4377MNe.A00 = num;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c4377MNe;
        }
        num = 0Rv.A00;
        str = c5165Mi4.A03;
        sbA0v = 001.A0v("birthday:");
        sbA0v.append(str);
        String string2 = sbA0v.toString();
        C4377MNe c4377MNe2 = new C4377MNe();
        c4377MNe2.A01 = string2;
        c4377MNe2.A00 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4377MNe2;
    }
}
