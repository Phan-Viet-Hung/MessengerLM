package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N4M implements NRW {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N4M) {
                N4M n4m = (N4M) obj;
                if (!csz.areEqual(this.A01, n4m.A01) || !csz.areEqual(this.A00, n4m.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + 18o.A03(this.A00);
    }

    public String toString() {
        return 4HX.A0l(", region=", this.A00, 001.A0t(this.A01, "Suggestions(suggestions="));
    }
}
