package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N4L implements NRW {
    public int A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N4L) {
                N4L n4l = (N4L) obj;
                if (!csz.areEqual(this.A01, n4l.A01) || this.A00 != n4l.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }

    public String toString() {
        List list = this.A01;
        return AbstractC1604L6x.A0j(", rateLimitedUntil=", 001.A0t(list, "RateLimited(ideas="), this.A00);
    }
}
