package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2H implements NRK {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N2H) && csz.areEqual(this.A00, ((N2H) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return 18k.A0x("EditMediaRendered(requestId=", this.A00);
    }
}
