package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mg6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5053Mg6 {
    public static final C5053Mg6 A00 = new C5053Mg6();

    public final 4Zh A00(MigColorScheme migColorScheme) {
        boolean zA1V;
        if (migColorScheme != null) {
            1cf r1 = new 1cf();
            r1.A01 = false;
            r1.A00 = 001.A0M();
            Object objFZH = migColorScheme.FZH(r1.A00());
            csz.A0a(objFZH);
            zA1V = 001.A1V(objFZH);
        } else {
            zA1V = false;
        }
        int[] iArr = new int[3];
        iArr[0] = -12676104;
        if (zA1V) {
            iArr[1] = -5384705;
            iArr[2] = -12676104;
        } else {
            iArr[1] = -16226561;
            iArr[2] = -16774734;
        }
        4Zh r2 = new 4Zh();
        r2.A05 = iArr;
        r2.A00 = 0.0f;
        r2.A04 = 2000L;
        r2.A01 = 0.3f;
        r2.A03 = 1;
        r2.A02 = -1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r2;
    }
}
