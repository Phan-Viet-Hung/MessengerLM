package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6188N5s implements InterfaceC7007Nbc {
    public final N5H A00;
    public final List A01 = QJa.A00;

    public C6188N5s(N5H n5h) {
        this.A00 = n5h;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "map";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return true;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6188N5s) && this.A00.equals(((C6188N5s) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("MapSectionContent(mapParams=", this.A00);
    }
}
