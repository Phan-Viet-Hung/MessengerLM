package X;

import android.os.Bundle;

/* JADX INFO: renamed from: X.Mlq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5296Mlq {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final int A00(MEJ mej, MGY mgy) throws 0Up {
        csz.A0q(mej, 2);
        6wt r2 = AbstractC1600L6t.A0r();
        int iOrdinal = mej.ordinal();
        boolean zA00 = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zA00 = false;
            } else {
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                zA00 = 1bu.A00();
            }
        }
        return r2.AYS(mgy, zA00);
    }

    public static final void A01(Bundle bundle, AbstractC3907M3x abstractC3907M3x) {
        08j r2 = new 08j(18l.A0E(abstractC3907M3x));
        r2.A0R(08j.A00(bundle, r2, C3902M3s.class), (String) null, 2131430311);
        r2.A0G = true;
        r2.A0X(C3902M3s.class.getSimpleName());
        r2.A06();
    }

    public static final void A02(Bundle bundle, AbstractC3907M3x abstractC3907M3x, Class cls, boolean z) {
        csz.A0n(abstractC3907M3x);
        08j r2 = new 08j(18l.A0E(abstractC3907M3x));
        r2.A0S(08j.A00(bundle, r2, cls), (String) null, 2131430311);
        r2.A0G = true;
        if (z) {
            r2.A0X(cls.getSimpleName());
        }
        r2.A06();
    }

    public static final void A03(AbstractC3907M3x abstractC3907M3x, Class cls) {
        csz.A0n(abstractC3907M3x);
        abstractC3907M3x.getChildFragmentManager().A1S(cls.getSimpleName(), 1);
    }

    public static final void A04(AbstractC3907M3x abstractC3907M3x, Class cls) {
        A02(null, abstractC3907M3x, cls, true);
    }
}
