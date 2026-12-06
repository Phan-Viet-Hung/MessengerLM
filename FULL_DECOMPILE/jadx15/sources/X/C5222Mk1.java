package X;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: X.Mk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5222Mk1 {
    public static final 0Jy A02 = 18v.A00(49255);
    public final 0Jy A00 = 18v.A00(65600);
    public final 0Jy A01 = ANR.A0P();

    public static 1Dh A00(String str) {
        0V3 r0;
        4NZ r1 = new 4NZ();
        if (Objects.equals(str, "wifi_banner")) {
            r0 = r1.A09;
        } else {
            if (!Objects.equals(str, "autoflex_paid_mode_banner")) {
                return null;
            }
            r0 = r1.A01;
        }
        return 18m.A0L(r0);
    }

    public boolean A01(String str) {
        1Dh r1 = A00(str);
        if (r1 == null) {
            return false;
        }
        this.A00.get();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jA06 = 18m.A06(18k.A0d(this.A01), r1);
        TimeUnit timeUnit = TimeUnit.DAYS;
        long j = 30;
        if (!Objects.equals(str, "wifi_banner") && !Objects.equals(str, "autoflex_paid_mode_banner")) {
            j = 0;
        }
        return jA06 + timeUnit.toMillis(j) > jCurrentTimeMillis;
    }
}
