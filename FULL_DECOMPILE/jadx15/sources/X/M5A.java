package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M5A extends AbstractC4269MIs {
    public int A00;
    public int A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M5A) {
                M5A m5a = (M5A) obj;
                if (!csz.areEqual(this.A02, m5a.A02) || this.A00 != m5a.A00 || this.A01 != m5a.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A07(this.A02) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        List list = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        StringBuilder sbA0t = 001.A0t(list, "RateLimited(listItems=");
        sbA0t.append(", firstVScrollIndex=");
        sbA0t.append(i);
        return AbstractC1604L6x.A0j(", rateLimitUntilTime=", sbA0t, i2);
    }
}
