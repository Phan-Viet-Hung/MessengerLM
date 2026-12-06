package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N33 implements NRM {
    public final List A00;
    public final java.util.Map A01;

    public N33(List list, java.util.Map map) {
        this.A00 = list;
        this.A01 = map;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N33) {
                N33 n33 = (N33) obj;
                if (!csz.areEqual(this.A00, n33.A00) || !this.A01.equals(n33.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", selectedSuggestions=", 001.A0t(this.A00, "MediaSelected(selectedMedia="));
    }
}
