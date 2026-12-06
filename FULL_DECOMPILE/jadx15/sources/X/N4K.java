package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N4K implements NRW {
    public C4368MMu A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N4K) {
                N4K n4k = (N4K) obj;
                if (!csz.areEqual(this.A01, n4k.A01) || !csz.areEqual(this.A00, n4k.A00)) {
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
        return 18n.A0U(this.A00, ", spotlightUnit=", 001.A0t(this.A01, "Icebreakers(icebreakers="));
    }
}
