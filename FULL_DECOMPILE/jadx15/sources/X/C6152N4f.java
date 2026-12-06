package X;

/* JADX INFO: renamed from: X.N4f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6152N4f implements InterfaceC6681NRb {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6152N4f) && csz.areEqual(this.A00, ((C6152N4f) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return 18k.A0x("Completed(response=", this.A00);
    }
}
