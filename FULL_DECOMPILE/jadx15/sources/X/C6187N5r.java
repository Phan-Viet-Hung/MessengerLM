package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6187N5r implements InterfaceC7007Nbc {
    public final String A00;
    public final List A01;

    public C6187N5r(String str) {
        csz.A0n(str);
        this.A00 = str;
        this.A01 = QJa.A00;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "foa_markdown";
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
        return this == obj || ((obj instanceof C6187N5r) && this.A00.equals(((C6187N5r) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18k.A0x("FoaMarkdownSectionContent(text=", this.A00);
    }
}
