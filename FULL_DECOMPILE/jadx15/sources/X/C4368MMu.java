package X;

import java.util.List;

/* JADX INFO: renamed from: X.MMu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4368MMu {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4368MMu) && csz.areEqual(this.A00, ((C4368MMu) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("SpotlightUnit(spotlightItems=", this.A00);
    }
}
