package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6189N5t implements InterfaceC7007Nbc {
    public final String A00;
    public final List A01 = QJa.A00;

    public C6189N5t(String str) {
        this.A00 = str;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "meta_data_text";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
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
        return this == obj || ((obj instanceof C6189N5t) && this.A00.equals(((C6189N5t) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18k.A0x("MetaDataTextSectionContent(text=", this.A00);
    }
}
