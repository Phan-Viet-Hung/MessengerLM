package X;

import java.util.HashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mjf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5203Mjf {
    public static final HashMap A01 = 001.A12();
    public static final Object A00 = 001.A0V();

    public static final Integer A00(String str) {
        csz.A0n(str);
        synchronized (A00) {
            HashMap map = A01;
            C2367Laq c2367Laq = (C2367Laq) map.get(str);
            if (c2367Laq == null) {
                return null;
            }
            Integer num = c2367Laq.A01;
            if (num != 0Rv.A00) {
                map.remove(str);
            }
            return num;
        }
    }

    public static final void A01(String str) {
        csz.A0n(str);
        synchronized (A00) {
            HashMap map = A01;
            C2367Laq c2367Laq = (C2367Laq) map.get(str);
            if (c2367Laq != null) {
                Integer num = 0Rv.A01;
                long j = c2367Laq.A00;
                C2367Laq c2367Laq2 = new C2367Laq();
                c2367Laq2.A01 = num;
                c2367Laq2.A00 = j;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(str, c2367Laq2);
            }
        }
    }
}
