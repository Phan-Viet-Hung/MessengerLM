package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MN2 {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MN2) && csz.areEqual(this.A00, ((MN2) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ContextualSourcesDataModel(sources=", this.A00);
    }
}
