package X;

import java.util.Comparator;

/* JADX INFO: renamed from: X.Mek, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4976Mek {
    public static final Comparator A00 = new NCK(6);

    public static boolean A00(Vln vln) {
        char cCharAt;
        int iDAb = vln.DAb();
        try {
            if (iDAb != 56) {
                if (iDAb == 57) {
                    cCharAt = vln.D9y(96, "relative").charAt(0);
                }
            }
            cCharAt = vln.D9y(104, "relative").charAt(0);
            return 'a' == cCharAt;
        } catch (Exception unused) {
        }
    }
}
