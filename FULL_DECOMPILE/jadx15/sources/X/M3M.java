package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3M extends AbstractC4251MIa {
    public final String A00;

    public M3M(String str) {
        csz.A0n(str);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M3M) && csz.areEqual(this.A00, ((M3M) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18k.A0x("Loading(accessibilityLabel=", this.A00);
    }
}
