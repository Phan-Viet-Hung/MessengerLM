package X;

import android.net.Uri;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N03 implements NR2 {
    public Uri A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N03) && csz.areEqual(this.A00, ((N03) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Uri(uri=", this.A00);
    }
}
