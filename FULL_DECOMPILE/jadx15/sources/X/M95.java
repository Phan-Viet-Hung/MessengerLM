package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M95 extends AbstractC6053N0b {
    public InterfaceC6707NSb A00;
    public C4846Mcd A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M95) {
                M95 m95 = (M95) obj;
                if (!this.A00.equals(m95.A00) || !this.A01.equals(m95.A01) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C4846Mcd c4846Mcd = this.A01;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "WriteWithAIArgs(foaUserSession=");
        sbA0t.append(", params=");
        sbA0t.append(c4846Mcd);
        return 18n.A0U((Object) null, ", callback=", sbA0t);
    }
}
