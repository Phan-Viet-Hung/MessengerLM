package X;

import java.util.concurrent.atomic.AtomicReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mf6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4997Mf6 {
    public static final AtomicReference A00 = new AtomicReference(null);

    public static final C4449MPz A00(C2438Lbz c2438Lbz) {
        Integer num;
        if (c2438Lbz == null) {
            return null;
        }
        MEZ mez = c2438Lbz.A00;
        if (mez == null) {
            num = null;
        } else {
            String string = mez.toString();
            if (string != null) {
                Integer[] numArrA00 = 0Rv.A00(4);
                int length = numArrA00.length;
                for (int i = 0; i < length; i++) {
                    num = numArrA00[i];
                    if (!MUY.A00(num).equalsIgnoreCase(string)) {
                    }
                }
                num = 0Rv.A00;
            } else {
                num = 0Rv.A00;
            }
        }
        String str = c2438Lbz.A02;
        String str2 = c2438Lbz.A03;
        String str3 = c2438Lbz.A05;
        String str4 = c2438Lbz.A06;
        String str5 = c2438Lbz.A07;
        String str6 = c2438Lbz.A01;
        String str7 = c2438Lbz.A04;
        C4449MPz c4449MPz = new C4449MPz();
        c4449MPz.A00 = num;
        c4449MPz.A02 = str;
        c4449MPz.A03 = str2;
        c4449MPz.A05 = str3;
        c4449MPz.A06 = str4;
        c4449MPz.A07 = str5;
        c4449MPz.A01 = str6;
        c4449MPz.A04 = str7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4449MPz;
    }
}
