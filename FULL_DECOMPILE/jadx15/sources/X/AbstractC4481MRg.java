package X;

/* JADX INFO: renamed from: X.MRg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4481MRg {
    public static final boolean A00(C2453LcK c2453LcK, String str) {
        String str2;
        boolean zA1Q = 18m.A1Q(c2453LcK, str);
        String strA12 = 4HW.A12(str);
        if (strA12.length() == 0 || QJX.A1K(c2453LcK.A06, strA12, zA1Q) || ((str2 = c2453LcK.A01) != null && QJX.A1K(str2, strA12, zA1Q) == zA1Q)) {
            return zA1Q;
        }
        String str3 = c2453LcK.A02;
        if (str3 == null || QJX.A1K(str3, strA12, zA1Q) != zA1Q) {
            return false;
        }
        return zA1Q;
    }
}
