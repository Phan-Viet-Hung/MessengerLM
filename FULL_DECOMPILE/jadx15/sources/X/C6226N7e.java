package X;

/* JADX INFO: renamed from: X.N7e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6226N7e implements InterfaceC6701NRv {
    public C5114MhE A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6226N7e) && csz.areEqual(this.A00, ((C6226N7e) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ShowErrorPopUp(errorInfo=", this.A00);
    }
}
