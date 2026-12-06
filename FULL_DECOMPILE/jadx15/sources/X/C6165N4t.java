package X;

import java.util.List;

/* JADX INFO: renamed from: X.N4t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6165N4t implements InterfaceC6684NRe {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6165N4t) && csz.areEqual(this.A00, ((C6165N4t) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("OpenRelatedMessages(messageIds=", this.A00);
    }
}
