package X;

/* JADX INFO: renamed from: X.NEs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6420NEs implements InterfaceC6721NSp {
    public N5Y A00;

    @Override // X.InterfaceC6721NSp
    public /* synthetic */ boolean E69() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6420NEs) && csz.areEqual(this.A00, ((C6420NEs) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("MetaAIActionGroupViewModel(content=", this.A00);
    }
}
