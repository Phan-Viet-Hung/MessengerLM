package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mav, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4743Mav {
    public float A00;
    public long A01;

    public C4743Mav(long j, float f) {
        this.A01 = j;
        this.A00 = f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4743Mav) {
                C4743Mav c4743Mav = (C4743Mav) obj;
                if (this.A01 != c4743Mav.A01 || Float.compare(this.A00, c4743Mav.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(7Bt.A04(this.A01), this.A00);
    }

    public String toString() {
        long j = this.A01;
        float f = this.A00;
        StringBuilder sbA0t = 18l.A0t("ChartDataPoint(timestamp=", j);
        sbA0t.append(", value=");
        sbA0t.append(f);
        return 002.A0P(sbA0t);
    }
}
