package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M9C extends AbstractC6053N0b {
    public InterfaceC6707NSb A00;
    public C4713MaP A01;
    public MGZ A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public C5309Mm7 A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M9C) {
                M9C m9c = (M9C) obj;
                if (!csz.areEqual(this.A00, m9c.A00) || !csz.areEqual(this.A03, m9c.A03) || this.A02 != m9c.A02 || !csz.areEqual(this.A04, m9c.A04) || !csz.areEqual(this.A06, m9c.A06) || this.A08 != m9c.A08 || !csz.areEqual(this.A05, m9c.A05) || !csz.areEqual(this.A07, m9c.A07) || !csz.areEqual(this.A01, m9c.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A05, 2n6.A03(this.A08, (002.A06(this.A04, 002.A05(this.A02, 002.A06(this.A03, 18k.A07(this.A00)))) + 18o.A03(this.A06)) * 31)) + 002.A04(this.A07)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        String str = this.A03;
        MGZ mgz = this.A02;
        String str2 = this.A04;
        String str3 = this.A06;
        boolean z = this.A08;
        String str4 = this.A05;
        C5309Mm7 c5309Mm7 = this.A07;
        C4713MaP c4713MaP = this.A01;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "SocialEntityProfileArgs(foaUserSession=");
        sbA0t.append(", entityId=");
        sbA0t.append(str);
        sbA0t.append(", entityType=");
        sbA0t.append(mgz);
        AbstractC1604L6x.A19(", entityName=", str2, str3, sbA0t);
        sbA0t.append(", isVerified=");
        sbA0t.append(z);
        sbA0t.append(", entityUrl=");
        sbA0t.append(str4);
        sbA0t.append(", unifiedResponseActionHandlers=");
        sbA0t.append(c5309Mm7);
        return 18n.A0U(c4713MaP, ", loggingInfo=", sbA0t);
    }
}
