package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4781MbY {
    public Integer A00;
    public String A01;
    public List A02;

    public C4781MbY() {
        QJa qJa = QJa.A00;
        this.A00 = null;
        this.A02 = qJa;
        this.A01 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4781MbY) {
                C4781MbY c4781MbY = (C4781MbY) obj;
                if (this.A00 != c4781MbY.A00 || !csz.areEqual(this.A02, c4781MbY.A02) || !csz.areEqual(this.A01, c4781MbY.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return 002.A05(this.A02, (num == null ? 0 : (-1446246010) + num.intValue()) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        Integer num = this.A00;
        List list = this.A02;
        String str = this.A01;
        StringBuilder sbA0v = 001.A0v("DataSource3pData(provider=");
        sbA0v.append(num != null ? "TRIP_ADVISOR" : "null");
        sbA0v.append(", fields=");
        sbA0v.append(list);
        return 4HX.A0l(", attributionLink=", str, sbA0v);
    }
}
