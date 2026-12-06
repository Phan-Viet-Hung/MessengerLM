package X;

import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Mki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5256Mki {
    public static final C4713MaP A00(65P r1) {
        csz.A0n(r1);
        return (C4713MaP) r1.BMg().A0L(C4713MaP.class);
    }

    @NeverInline
    public static final void A01(65P r0, AoM aoM) {
        aoM.A05(r0 != null ? A00(r0) : null);
    }

    public static void A02(AoM aoM, Object obj) {
        A01((65P) obj, aoM);
    }

    @NeverInline
    public static void A03(AoM aoM, Object obj) {
        A01((2Gk) obj, aoM);
        aoM.A03();
    }
}
