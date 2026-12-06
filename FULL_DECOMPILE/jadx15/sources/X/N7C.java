package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N7C implements InterfaceC6718NSm {
    public int A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N7C) && this.A00 == ((N7C) obj).A00);
    }

    @Override // X.InterfaceC6718NSm
    public int getIndex() {
        return this.A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return 0SF.A0j("PastTaskManagementHeader(index=", ")", this.A00);
    }
}
