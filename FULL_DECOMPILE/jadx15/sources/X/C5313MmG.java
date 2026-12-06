package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.MmG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5313MmG {
    public FbUserSession A00;
    public 0V3 A01;

    public static final long A00(String str) {
        Long lA0A;
        if (str == null || (lA0A = 39F.A0A(str)) == null) {
            return 0L;
        }
        return lA0A.longValue();
    }

    public static final long A01(String str) {
        Long lA0A;
        if (str == null || (lA0A = 39F.A0A(str)) == null) {
            return 0L;
        }
        return lA0A.longValue();
    }

    public static final 7HZ A02(String str) {
        if (str == null) {
            return null;
        }
        7HZ[] r5 = 7HZ.values();
        ArrayList arrayListA0z = 001.A0z();
        for (7HZ r1 : r5) {
            if (QJX.A1F(str, 4HW.A15(r1.toString()))) {
                arrayListA0z.add(r1);
            }
        }
        return (7HZ) QJb.A0z(arrayListA0z);
    }

    public static final String A03(boolean z, boolean z2, boolean z3) {
        String str;
        ArrayList arrayListA0z = 001.A0z();
        if (z) {
            str = z2 ? "video" : "voice";
        } else {
            str = "text";
        }
        arrayListA0z.add(str);
        if (z3) {
            arrayListA0z.add(7Bq.A00(568));
        }
        return 39B.A01(",", arrayListA0z);
    }

    public static final void A04(7HZ r3, C5313MmG c5313MmG, Long l, Long l2, String str, String str2, String str3, String str4, java.util.Map map, int i) {
        8kF.A00(new 2Or(1Nf.A00(c5313MmG.A00).A5Z(18j.A00(2171)), 116), new C6595NNs(r3, c5313MmG, l, l2, str, str2, str3, str4, map, i));
    }

    public static final void A05(7HZ r10, C5313MmG c5313MmG, Long l, String str, String str2, String str3, java.util.Map map) {
        A04(r10, c5313MmG, l, null, str, null, str2, str3, map, 0);
    }
}
