package X;

/* JADX INFO: renamed from: X.NEt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6421NEt implements InterfaceC6721NSp {
    public N5W A00;

    @Override // X.InterfaceC6721NSp
    public /* bridge */ boolean E69() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6421NEt) && csz.areEqual(this.A00, ((C6421NEt) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("UnifiedResponseQuizViewModel(content=", this.A00);
    }
}
