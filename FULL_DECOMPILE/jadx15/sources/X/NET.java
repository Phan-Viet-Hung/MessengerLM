package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NET implements InterfaceC6704NRy {
    public MN2 A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof NET) && csz.areEqual(this.A00, ((NET) obj).A00));
    }

    public int hashCode() {
        MN2 mn2 = this.A00;
        if (mn2 == null) {
            return 0;
        }
        return mn2.hashCode();
    }

    public String toString() {
        return 18n.A0V("ContextualMenuContent(sources=", this.A00);
    }
}
