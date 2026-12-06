package X;

/* JADX INFO: renamed from: X.N5f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6175N5f implements InterfaceC7007Nbc {
    public int A00;
    public N6B A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "truncated_markdown";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A02;
    }

    @Override // X.InterfaceC6732NTa
    public boolean Duv() {
        return this.A03;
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
    public boolean E65() {
        return this.A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6175N5f) {
                C6175N5f c6175N5f = (C6175N5f) obj;
                if (!csz.areEqual(this.A01, c6175N5f.A01) || this.A00 != c6175N5f.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }

    public String toString() {
        N6B n6b = this.A01;
        return AbstractC1604L6x.A0j(", maxChars=", 001.A0t(n6b, "TruncatedGenAiMarkdownSectionContent(genAiMarkdownSectionContent="), this.A00);
    }
}
