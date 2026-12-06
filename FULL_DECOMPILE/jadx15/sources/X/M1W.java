package X;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M1W extends MIU {
    public long A00;
    public File A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M1W) {
                M1W m1w = (M1W) obj;
                if (!csz.areEqual(this.A01, m1w.A01) || !csz.areEqual(this.A02, m1w.A02) || this.A00 != m1w.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, 002.A05(this.A02, 18k.A07(this.A01)));
    }
}
