package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N71 implements InterfaceC6694NRo {
    public C4401MOc A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N71) && csz.areEqual(this.A00, ((N71) obj).A00));
    }

    public int hashCode() {
        C4401MOc c4401MOc = this.A00;
        if (c4401MOc == null) {
            return 0;
        }
        return c4401MOc.hashCode();
    }

    public String toString() {
        return 18n.A0V("Loading(cachedData=", this.A00);
    }
}
