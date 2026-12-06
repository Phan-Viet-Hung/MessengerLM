package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N4W implements InterfaceC6680NRa {
    public final String A00;

    public N4W(String str) {
        csz.A0n(str);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N4W) && this.A00.equals(((N4W) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18k.A0x("Error(errorMessage=", this.A00);
    }
}
