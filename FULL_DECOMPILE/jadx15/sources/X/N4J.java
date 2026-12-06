package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N4J implements NRW {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N4J) && csz.areEqual(this.A00, ((N4J) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Inspiration(ideas=", this.A00);
    }
}
