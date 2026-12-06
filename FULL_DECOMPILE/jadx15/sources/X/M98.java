package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M98 extends AbstractC6053N0b {
    public InterfaceC6707NSb A00;
    public C4713MaP A01;
    public C4843Mca A02;
    public String A03;
    public C5309Mm7 A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M98) {
                M98 m98 = (M98) obj;
                if (!csz.areEqual(this.A00, m98.A00) || !csz.areEqual(this.A02, m98.A02) || !csz.A11() || !csz.areEqual(this.A01, m98.A01) || !csz.areEqual(this.A04, m98.A04) || !csz.areEqual(this.A03, m98.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((002.A05(this.A02, 18k.A07(this.A00)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A04)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C4843Mca c4843Mca = this.A02;
        C4713MaP c4713MaP = this.A01;
        C5309Mm7 c5309Mm7 = this.A04;
        String str = this.A03;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "MetaAIMapPlaceDetailsArgs(foaUserSession=");
        sbA0t.append(", place=");
        sbA0t.append(c4843Mca);
        sbA0t.append(", preCachedRichDetails=");
        sbA0t.append((Object) null);
        sbA0t.append(", loggingInfo=");
        sbA0t.append(c4713MaP);
        sbA0t.append(", unifiedResponseActionHandlers=");
        sbA0t.append(c5309Mm7);
        return 4HX.A0l(", callerRequestId=", str, sbA0t);
    }
}
