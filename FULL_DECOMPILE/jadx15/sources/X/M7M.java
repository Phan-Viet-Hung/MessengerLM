package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7M extends MJ7 {
    public MCR A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M7M) && this.A00 == ((M7M) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("StaticAsset(asset=", this.A00);
    }
}
