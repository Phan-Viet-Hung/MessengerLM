package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0I extends 4zs {
    public final int A00;
    public final MigColorScheme A01;
    public final 4zs A02;

    public M0I(MigColorScheme migColorScheme, 4zs r2, int i) {
        this.A02 = r2;
        this.A01 = migColorScheme;
        this.A00 = i;
    }

    public int A02() {
        return 2QH.A07.A00();
    }

    public 1Jx A03(1PS r5, int i, int i2) {
        csz.A0n(r5);
        4zs r1 = this.A02;
        MigColorScheme migColorScheme = this.A01;
        1Jx r2 = r1.A03(r5, migColorScheme.BX7(), i2);
        int i3 = this.A00;
        csz.A0n(r2);
        C2853Ljd c2853Ljd = new C2853Ljd();
        c2853Ljd.A02 = r2;
        c2853Ljd.A03 = migColorScheme;
        c2853Ljd.A00 = i3;
        c2853Ljd.A01 = i2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2853Ljd;
    }

    public String A04() {
        return "PausedHomebaseTitleBarButton";
    }
}
