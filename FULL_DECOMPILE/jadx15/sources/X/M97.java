package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M97 extends AbstractC6053N0b {
    public InterfaceC6707NSb A00;
    public C6170N5a A01;
    public String A02;
    public Function0 A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M97) {
                M97 m97 = (M97) obj;
                if (!csz.areEqual(this.A00, m97.A00) || !csz.areEqual(this.A01, m97.A01) || !csz.areEqual(this.A02, m97.A02) || !csz.areEqual(this.A03, m97.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A06(this.A02, 002.A05(this.A01, 18k.A07(this.A00))));
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C6170N5a c6170N5a = this.A01;
        String str = this.A02;
        Function0 function0 = this.A03;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "MetaAIP13nTransparencyArgs(foaUserSession=");
        sbA0t.append(", content=");
        sbA0t.append(c6170N5a);
        AbstractC1604L6x.A1S(sbA0t, str);
        return 18n.A0U(function0, ", onEditMemoryClicked=", sbA0t);
    }
}
