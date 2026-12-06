package X;

import java.util.List;

/* JADX INFO: renamed from: X.N3y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6150N3y implements NRR {
    public final List A00;

    public C6150N3y(List list) {
        csz.A0n(list);
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6150N3y) && this.A00.equals(((C6150N3y) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("PhotoPreview(profilePhotos=", this.A00);
    }

    public C6150N3y() {
        this(QJa.A00);
    }
}
