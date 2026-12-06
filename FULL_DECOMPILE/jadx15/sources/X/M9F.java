package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M9F extends AbstractC6053N0b {
    public final InterfaceC6707NSb A00;
    public final C4416MOr A01;
    public final NT8 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M9F(InterfaceC6707NSb interfaceC6707NSb, C4416MOr c4416MOr, NT8 nt8) {
        super(interfaceC6707NSb, 0Rv.A00, 16);
        csz.A0n(interfaceC6707NSb);
        csz.A0o(c4416MOr);
        this.A00 = interfaceC6707NSb;
        this.A01 = c4416MOr;
        this.A02 = nt8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M9F) {
                M9F m9f = (M9F) obj;
                if (!this.A00.equals(m9f.A00) || !this.A01.equals(m9f.A01) || !csz.areEqual(this.A02, m9f.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A07(this.A00)) + 002.A04(this.A02);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C4416MOr c4416MOr = this.A01;
        NT8 nt8 = this.A02;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "MetaAIArtifactArgs(foaUserSession=");
        sbA0t.append(", params=");
        sbA0t.append(c4416MOr);
        return 18n.A0U(nt8, ", callback=", sbA0t);
    }
}
