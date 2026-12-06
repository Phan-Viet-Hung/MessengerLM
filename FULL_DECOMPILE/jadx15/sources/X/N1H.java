package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1H implements NRB {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N1H) {
                N1H n1h = (N1H) obj;
                if (!csz.areEqual(this.A00, n1h.A00) || !csz.areEqual(this.A01, n1h.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A00) + 002.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", sources=", 001.A0w("ShowSearchLinkSources(sourcesUrl=", this.A00));
    }
}
