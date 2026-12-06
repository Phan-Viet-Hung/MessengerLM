package X;

/* JADX INFO: renamed from: X.N7h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6229N7h implements InterfaceC6719NSn {
    public String A00;

    @Override // X.InterfaceC6719NSn
    public String DFP() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6229N7h) && csz.areEqual(this.A00, ((C6229N7h) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18k.A0x("UserDefinedPrompt(text=", this.A00);
    }
}
