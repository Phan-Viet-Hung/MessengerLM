package X;

/* JADX INFO: renamed from: X.Mbh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4790Mbh {
    public final InterfaceC6707NSb A00;
    public final C4791Mbi A01;
    public final fum A02;
    public final boolean A03;

    public C4790Mbh(InterfaceC6707NSb interfaceC6707NSb, C4791Mbi c4791Mbi, fum fumVar, boolean z) {
        csz.A0n(interfaceC6707NSb);
        this.A00 = interfaceC6707NSb;
        this.A01 = c4791Mbi;
        this.A03 = z;
        this.A02 = fumVar;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4790Mbh) {
                C4790Mbh c4790Mbh = (C4790Mbh) obj;
                if (!this.A00.equals(c4790Mbh.A00) || !this.A01.equals(c4790Mbh.A01) || this.A03 != c4790Mbh.A03 || !csz.areEqual(this.A02, c4790Mbh.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A03, 002.A05(this.A01, 18k.A07(this.A00))) + 002.A04(this.A02);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C4791Mbi c4791Mbi = this.A01;
        boolean z = this.A03;
        fum fumVar = this.A02;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "WidgetFullViewArgs(foaUserSession=");
        sbA0t.append(7Bq.A00(41));
        sbA0t.append(c4791Mbi);
        sbA0t.append(", isFullScreen=");
        sbA0t.append(z);
        return 18n.A0U(fumVar, ", onPlaceClick=", sbA0t);
    }
}
