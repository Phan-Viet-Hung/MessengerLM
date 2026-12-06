package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mcu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4863Mcu {
    public static final 2IP A00(CallerContext callerContext, 1PS r12) {
        EnumC4154MDx enumC4154MDx = EnumC4154MDx.A02;
        EnumC4133MDc enumC4133MDc = EnumC4133MDc.SIZE_40;
        int iMax = Math.max(1, 1);
        int iMax2 = Math.max(1, 20);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListA0z = 001.A0z();
        for (int i = 0; i < iMax2; i++) {
            LGU lgu = new LGU(r12);
            lgu.A01 = EnumC4090MBk.LEVEL_3;
            lgu.A02 = ANb.A00(i);
            if (iMax <= 0) {
                ((AbstractC5347Mmr) lgu).A00 = true;
            }
            lgu.A00 = iMax;
            LGZ lgz = new LGZ(r12);
            lgz.A03 = EnumC4154MDx.A03;
            lgz.A00 = EnumC4133MDc.SIZE_24.sizeDip;
            lgz.A02 = C4967Meb.A00;
            lgz.A01 = ANb.A00(i);
            lgz.A03 = enumC4154MDx;
            lgz.A00 = enumC4133MDc.sizeDip;
            lgu.A03 = lgz;
            arrayListA0z.add(lgu.A0D(callerContext));
        }
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator itA0p = Fv4.A0p(arrayListA0z);
        while (itA0p.hasNext()) {
            Fv7.A1Y(arrayListA0z2, itA0p);
        }
        return Fv5.A0d(r3, arrayListA0z2, false);
    }

    public static final boolean A01(String str) {
        if (str != null) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean z2 = str.charAt(i2) <= ' ';
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (str.subSequence(i, length + 1).toString().length() != 0) {
                return false;
            }
        }
        return true;
    }
}
