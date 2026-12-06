package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M9G extends AbstractC6053N0b {
    public final InterfaceC6707NSb A00;
    public final NT8 A01;
    public final C5175MiF A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M9G(InterfaceC6707NSb interfaceC6707NSb, NT8 nt8, C5175MiF c5175MiF) {
        super(interfaceC6707NSb, 0Rv.A00, 16);
        csz.A0n(interfaceC6707NSb);
        csz.A0o(c5175MiF);
        this.A00 = interfaceC6707NSb;
        this.A02 = c5175MiF;
        this.A01 = nt8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M9G) {
                M9G m9g = (M9G) obj;
                if (!this.A00.equals(m9g.A00) || !this.A02.equals(m9g.A02) || !csz.areEqual(this.A01, m9g.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, 18k.A07(this.A00)) + 002.A04(this.A01);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C5175MiF c5175MiF = this.A02;
        NT8 nt8 = this.A01;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "MetaAITaskArgs(foaUserSession=");
        sbA0t.append(", params=");
        sbA0t.append(c5175MiF);
        return 18n.A0U(nt8, ", callback=", sbA0t);
    }
}
