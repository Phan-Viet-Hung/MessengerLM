package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N78 implements InterfaceC6717NSl {
    public C4816Mc8 A00;

    @Override // X.InterfaceC6717NSl
    public C4816Mc8 DEL() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N78) && csz.areEqual(this.A00, ((N78) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("CreatedTask(task=", this.A00);
    }
}
