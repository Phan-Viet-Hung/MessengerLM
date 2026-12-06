package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N4S implements NRY {
    public C4368MMu A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N4S) {
                N4S n4s = (N4S) obj;
                if (!csz.areEqual(this.A01, n4s.A01) || !csz.areEqual(this.A00, n4s.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A07(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", spotlightUnit=", 001.A0t(this.A01, "Success(suggestions="));
    }
}
