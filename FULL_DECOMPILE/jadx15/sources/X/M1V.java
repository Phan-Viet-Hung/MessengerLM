package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M1V extends MIU {
    public long A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M1V) {
                M1V m1v = (M1V) obj;
                if (!csz.areEqual(this.A01, m1v.A01) || this.A00 != m1v.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, 18k.A07(this.A01));
    }
}
